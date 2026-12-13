package com.ute.cuuhotulanh.ui.camera

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.ute.cuuhotulanh.ui.fridge.FridgeViewModel
import com.ute.cuuhotulanh.util.toast
import com.google.android.material.chip.Chip
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.databinding.FragmentCameraScanBinding
import com.ute.cuuhotulanh.util.ScanResult

class CameraScanFragment : Fragment(R.layout.fragment_camera_scan) {
    private var _binding: FragmentCameraScanBinding? = null
    private val binding get() = _binding!!
    private var controller: CameraScanController? = null
    private var cameraReady = false
    private val permission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (_binding != null) {
            if (granted) startCamera() else showPermissionDenied()
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCameraScanBinding.bind(view)
        binding.btnBack.setOnClickListener { parentFragmentManager.popBackStack() }
        binding.btnCapture.isEnabled = false
        binding.btnCapture.setOnClickListener {
            if (!cameraReady) {
                startCamera()
                return@setOnClickListener
            }
            binding.progress.visibility = View.VISIBLE
            binding.btnCapture.isEnabled = false
            binding.btnAdd.visibility = View.GONE
            binding.btnAddToFridge.visibility = View.GONE
            binding.tvFallback.visibility = View.GONE
            binding.chipResults.removeAllViews()
            binding.tvMessage.text = getString(R.string.camera_recognizing)
            controller?.capture(::showResults, ::showError)
        }
        binding.btnAdd.setOnClickListener {
            val selected = selectedResults().map { it.nameVi }
            parentFragmentManager.setFragmentResult("scan_result", bundleOf("names" to ArrayList(selected)))
            parentFragmentManager.popBackStack()
        }
        binding.btnAddToFridge.setOnClickListener {
            binding.btnAddToFridge.isEnabled = false
            binding.btnAdd.isEnabled = false
            binding.btnCapture.isEnabled = false
            ViewModelProvider(requireActivity())[FridgeViewModel::class.java].addQuickIngredients(selectedResults(), { count ->
                if (_binding?.root === view) {
                    requireContext().toast(getString(R.string.camera_added, count))
                    parentFragmentManager.popBackStack()
                }
            }, { message ->
                if (_binding?.root === view) {
                    binding.btnAddToFridge.isEnabled = true
                    binding.btnAdd.isEnabled = true
                    binding.btnCapture.isEnabled = true
                    requireContext().toast(message)
                }
            })
        }
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        } else {
            permission.launch(Manifest.permission.CAMERA)
        }
    }

    private fun startCamera() {
        controller?.close()
        cameraReady = false
        binding.btnCapture.visibility = View.VISIBLE
        binding.btnCapture.isEnabled = false
        binding.tvMessage.text = getString(R.string.camera_opening)
        val scanner = CameraScanController(requireContext().applicationContext)
        controller = scanner
        scanner.start(viewLifecycleOwner, binding.previewView, {
            cameraReady = true
            binding.btnCapture.text = getString(R.string.camera_capture)
            binding.tvMessage.text = ""
            binding.btnCapture.isEnabled = true
        }, ::showError)
    }

    private fun showPermissionDenied() {
        binding.tvMessage.text = getString(R.string.camera_permission)
        binding.btnCapture.visibility = View.GONE
    }

    private fun showResults(names: List<ScanResult>, rawLabels: List<String>, usedFallback: Boolean) {
        binding.tvFallback.visibility = if (usedFallback) View.VISIBLE else View.GONE
        binding.progress.visibility = View.GONE
        binding.btnCapture.isEnabled = true
        binding.btnCapture.text = getString(R.string.camera_retry_capture)
        binding.tvMessage.text = when {
            names.isNotEmpty() -> getString(R.string.camera_choose)
            rawLabels.isNotEmpty() -> getString(R.string.camera_raw_labels, rawLabels.take(3).joinToString(", "))
            else -> getString(R.string.camera_empty)
        }
        names.forEach { result ->
            binding.chipResults.addView(Chip(requireContext()).apply {
                text = result.expiry?.let { getString(R.string.camera_expiry, result.nameVi, it) } ?: result.nameVi
                tag = result
                isCheckable = true
            })
        }
        binding.btnAdd.visibility = if (names.isEmpty()) View.GONE else View.VISIBLE
        binding.btnAddToFridge.visibility = binding.btnAdd.visibility
    }

    private fun selectedResults(): List<ScanResult> =
        (0 until binding.chipResults.childCount).mapNotNull { index ->
            (binding.chipResults.getChildAt(index) as? Chip)?.takeIf { it.isChecked }?.tag as? ScanResult
        }

    private fun showError() {
        binding.progress.visibility = View.GONE
        binding.tvMessage.text = getString(R.string.camera_error)
        binding.btnCapture.text = getString(R.string.camera_retry_capture)
        binding.btnCapture.isEnabled = controller != null
    }

    override fun onDestroyView() {
        controller?.close()
        controller = null
        cameraReady = false
        _binding = null
        super.onDestroyView()
    }
}
