package com.palantir.clone.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.palantir.clone.R
import com.palantir.clone.StreamPlayerActivity
import com.palantir.clone.data.CameraRepository
import com.palantir.clone.data.model.CameraStream
import com.palantir.clone.databinding.FragmentGlobeBinding
import com.palantir.clone.view.GlobeView

class GlobeFragment : Fragment() {

    private var _binding: FragmentGlobeBinding? = null
    private val binding get() = _binding!!

    private lateinit var globeView: GlobeView
    private var currentCameras = CameraRepository.cameras
    private var selectedCamera: CameraStream? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGlobeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        globeView = binding.globeView

        // Search
        binding.searchEdit.setOnEditorActionListener { _, _, _ ->
            val query = binding.searchEdit.text.toString()
            filterCameras(query)
            true
        }

        // Filter button (opens country/city filter)
        binding.filterBtn.setOnClickListener {
            showCountryFilter()
        }

        // Zoom controls
        binding.zoomIn.setOnClickListener {
            globeView.setZoom(globeView.getZoom() + 0.3f)
        }
        binding.zoomOut.setOnClickListener {
            globeView.setZoom(globeView.getZoom() - 0.3f)
        }

        // Reset view
        val resetBtn = view.findViewById<FloatingActionButton>(R.id.reset_view)
        resetBtn.setOnClickListener {
            globeView.setTargetRotX(0f)
            globeView.setTargetRotY(0f)
            globeView.setZoom(1f)
            globeView.clearSelection()
            currentCameras = CameraRepository.cameras
            selectedCamera = null
            binding.searchEdit.text?.clear()
        }

        // Globe click listener - detect marker taps and open stream
        globeView.setOnCameraClickListener { camera ->
            selectedCamera = camera
            openStreamPlayer(camera)
        }

        // Initial camera list
        globeView.setCameras(currentCameras.toMutableList())
    }

    private fun filterCameras(query: String) {
        currentCameras = if (query.isBlank()) {
            CameraRepository.cameras
        } else {
            CameraRepository.searchCameras(query)
        }
        globeView.setCameras(currentCameras.toMutableList())

        // If exactly one result, rotate globe to it
        if (currentCameras.size == 1) {
            val cam = currentCameras.first()
            globeView.rotateTo(cam.latitude, cam.longitude)
        }
    }

    private fun showCountryFilter() {
        val countries = CameraRepository.countries.toTypedArray()
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Filter by Country")
            .setItems(countries) { _, which ->
                val country = countries[which]
                val filtered = CameraRepository.getCamerasByCountry(country)
                currentCameras = filtered
                globeView.setCameras(filtered)
                // Rotate to first camera of that country
                filtered.firstOrNull()?.let { cam ->
                    globeView.rotateTo(cam.latitude, cam.longitude)
                }
            }
            .setNegativeButton("All Countries") { _, _ ->
                currentCameras = CameraRepository.cameras
                globeView.setCameras(CameraRepository.cameras)
            }
            .show()
    }

    private fun openStreamPlayer(camera: CameraStream) {
        val intent = Intent(requireContext(), StreamPlayerActivity::class.java).apply {
            putExtra(StreamPlayerActivity.EXTRA_CAMERA, camera)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
