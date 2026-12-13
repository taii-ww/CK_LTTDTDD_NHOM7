package com.ute.cuuhotulanh.ui.camera

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.util.Base64
import android.util.Log
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.google.gson.JsonParser
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiClient
import com.ute.cuuhotulanh.data.remote.gemini.GeminiConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiContent
import com.ute.cuuhotulanh.data.remote.gemini.GeminiPart
import com.ute.cuuhotulanh.data.remote.gemini.GeminiRequest
import com.ute.cuuhotulanh.data.remote.gemini.InlineData
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.ScanResult
import com.ute.cuuhotulanh.util.mapLabelsToIngredients
import com.ute.cuuhotulanh.util.parseScanResponse
import com.ute.cuuhotulanh.util.toScanResults
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream

class CameraScanController(private val context: Context) {
    private var provider: ProcessCameraProvider? = null
    private var capture: ImageCapture? = null
    private var owner: LifecycleOwner? = null
    private var closed = false

    fun start(owner: LifecycleOwner, previewView: PreviewView, onReady: () -> Unit, onError: () -> Unit) {
        this.owner = owner
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            if (!closed) {
                try {
                    val cameraProvider = future.get()
                    provider = cameraProvider
                    val preview = Preview.Builder().build().also { it.setSurfaceProvider(previewView.surfaceProvider) }
                    val imageCapture = ImageCapture.Builder().build()
                    cameraProvider.bindToLifecycle(owner, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageCapture)
                    capture = imageCapture
                    onReady()
                } catch (e: Exception) {
                    onError()
                }
            }
        }, ContextCompat.getMainExecutor(context))
    }

    fun capture(onResult: (List<ScanResult>, List<String>, Boolean) -> Unit, onError: () -> Unit) {
        val imageCapture = capture ?: return onError()
        val lifecycleOwner = owner ?: return onError()
        imageCapture.takePicture(ContextCompat.getMainExecutor(context), object : ImageCapture.OnImageCapturedCallback() {
            override fun onCaptureSuccess(image: ImageProxy) {
                if (closed) {
                    image.close()
                    return
                }
                val bitmap = try {
                    val bytes = ByteArray(image.planes[0].buffer.remaining())
                    image.planes[0].buffer.get(bytes)
                    val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: error("Invalid image")
                    val matrix = Matrix().apply { postRotate(image.imageInfo.rotationDegrees.toFloat()) }
                    val rotated = Bitmap.createBitmap(decoded, 0, 0, decoded.width, decoded.height, matrix, true)
                    val scale = minOf(1f, 1024f / maxOf(rotated.width, rotated.height))
                    if (scale < 1f) Bitmap.createScaledBitmap(rotated, (rotated.width * scale).toInt().coerceAtLeast(1), (rotated.height * scale).toInt().coerceAtLeast(1), true) else rotated
                } catch (e: Exception) {
                    if (!closed) onError()
                    return
                } finally {
                    image.close()
                }
                lifecycleOwner.lifecycleScope.launch {
                    try {
                        val results = try {
                            recognizeGemini(bitmap)
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            if (BuildConfig.DEBUG) Log.d("ScanGemini", "Nhận diện thất bại: ${e.javaClass.simpleName}")
                            val fallback = recognizeFallback(bitmap)
                            if (!closed) onResult(fallback.first, fallback.second, true)
                            return@launch
                        }
                        if (!closed) onResult(results, emptyList(), false)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        if (!closed) onError()
                    }
                }
            }

            override fun onError(exception: ImageCaptureException) {
                if (!closed) onError()
            }
        })
    }

    private suspend fun recognizeGemini(bitmap: Bitmap): List<ScanResult> {
        val encoded = withContext(Dispatchers.Default) {
            val output = ByteArrayOutputStream()
            check(bitmap.compress(Bitmap.CompressFormat.JPEG, 80, output))
            Base64.encodeToString(output.toByteArray(), Base64.NO_WRAP)
        }
        val request = GeminiRequest(listOf(GeminiContent(listOf(
            GeminiPart(text = GeminiConfig.PROMPT),
            GeminiPart(inlineData = InlineData("image/jpeg", encoded))
        ))))
        val response = GeminiClient.api.generate(GeminiConfig.MODEL, request)
        val text = response.candidates.orEmpty().firstNotNullOfOrNull { candidate ->
            candidate.content?.parts.orEmpty().firstNotNullOfOrNull { it.text?.takeIf(String::isNotBlank) }
        } ?: error("Empty response")
        if (BuildConfig.DEBUG) Log.d("ScanGemini", text)
        val json = text.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
        val root = JsonParser.parseString(json).asJsonObject
        check(root.get("items")?.isJsonArray == true)
        val items = parseScanResponse(text)
        check(root.getAsJsonArray("items").size() == 0 || items.isNotEmpty())
        val translator = IngredientDictionaryProvider.get(context)
        return toScanResults(items, translator::toVietnamese)
    }

    private suspend fun recognizeFallback(bitmap: Bitmap): Pair<List<ScanResult>, List<String>> {
        val labeler = ImageLabeling.getClient(ImageLabelerOptions.Builder().setConfidenceThreshold(0.3f).build())
        val task = try {
            labeler.process(InputImage.fromBitmap(bitmap, 0)).addOnCompleteListener { labeler.close() }
        } catch (e: Exception) {
            labeler.close()
            throw e
        }
        val labels = task.await()
        if (BuildConfig.DEBUG) Log.d("ScanLabels", labels.joinToString(", ") { "${it.text}:${it.confidence}" })
        val translator = IngredientDictionaryProvider.get(context)
        val names = mapLabelsToIngredients(labels.map { it.text to it.confidence }, toVietnamese = translator::toVietnamese)
        return names.map { ScanResult(it, null, translator.translate(it).orEmpty()) } to labels.map { it.text }
    }

    fun close() {
        closed = true
        provider?.unbindAll()
        provider = null
        capture = null
        owner = null
    }
}
