package com.ute.cuuhotulanh.ui.camera

import android.content.Context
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
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.mapLabelsToIngredients

class CameraScanController(private val context: Context) {
    private var provider: ProcessCameraProvider? = null
    private var capture: ImageCapture? = null
    private var closed = false

    fun start(owner: LifecycleOwner, previewView: PreviewView, onReady: () -> Unit, onError: () -> Unit) {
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

    fun capture(onResult: (List<String>, List<String>) -> Unit, onError: () -> Unit) {
        val imageCapture = capture ?: return onError()
        imageCapture.takePicture(ContextCompat.getMainExecutor(context), object : ImageCapture.OnImageCapturedCallback() {
            override fun onCaptureSuccess(image: ImageProxy) {
                if (closed) {
                    image.close()
                    return
                }
                process(image, onResult, onError)
            }

            override fun onError(exception: ImageCaptureException) {
                if (!closed) onError()
            }
        })
    }

    @androidx.annotation.OptIn(androidx.camera.core.ExperimentalGetImage::class)
    private fun process(image: ImageProxy, onResult: (List<String>, List<String>) -> Unit, onError: () -> Unit) {
        var labeler: com.google.mlkit.vision.label.ImageLabeler? = null
        try {
            val mediaImage = image.image ?: throw IllegalStateException("Image unavailable")
            val input = InputImage.fromMediaImage(mediaImage, image.imageInfo.rotationDegrees)
            val options = ImageLabelerOptions.Builder().setConfidenceThreshold(0.3f).build()
            val client = ImageLabeling.getClient(options)
            labeler = client
            client.process(input).addOnSuccessListener { labels ->
                if (!closed) {
                    if (BuildConfig.DEBUG) {
                        Log.d("ScanLabels", labels.joinToString(", ") { "${it.text}:${it.confidence}" })
                    }
                    val translator = IngredientDictionaryProvider.get(context)
                    onResult(
                        mapLabelsToIngredients(labels.map { it.text to it.confidence }, toVietnamese = translator::toVietnamese),
                        labels.map { it.text }
                    )
                }
            }.addOnFailureListener {
                if (!closed) onError()
            }.addOnCompleteListener {
                image.close()
                client.close()
            }
        } catch (e: Exception) {
            image.close()
            labeler?.close()
            if (!closed) onError()
        }
    }

    fun close() {
        closed = true
        provider?.unbindAll()
        provider = null
        capture = null
    }
}
