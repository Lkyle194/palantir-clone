package com.palantir.clone.ui.fragments

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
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
            hideInfoCard()
            binding.searchEdit.text?.clear()
        }

        // Globe marker info listener — show info card instead of opening stream directly
        globeView.setOnMarkerInfoListener { camera, screenX, screenY ->
            if (camera != null) {
                selectedCamera = camera
                showInfoCard(camera)
            } else {
                hideInfoCard()
                selectedCamera = null
            }
        }

        // Info card buttons
        binding.infoWatchBtn.setOnClickListener {
            selectedCamera?.let { openStreamPlayer(it) }
        }
        binding.infoDismissBtn.setOnClickListener {
            hideInfoCard()
            globeView.selectCamera(null)
            selectedCamera = null
        }

        // Initial camera list
        globeView.setCameras(currentCameras.toMutableList())
    }

    private fun showInfoCard(camera: CameraStream) {
        binding.infoCameraName.text = camera.name
        binding.infoCameraLocation.text = camera.getDisplayLocation()
        binding.infoCameraCategory.text = camera.category
        binding.infoCameraDescription.text = if (camera.description.isNotBlank()) camera.description else "Live camera stream"

        // Cancel any running animation to prevent race conditions
        val card = binding.cameraInfoCard
        card.animate().cancel()

        // Animate card in
        if (card.visibility != View.VISIBLE) {
            card.visibility = View.VISIBLE
            card.translationY = 100f
            card.alpha = 0f
        }
        // Always animate to final position (handles case where card is visible but mid-hide)
        card.translationY = 100f
        card.alpha = 0f
        card.animate()
            .translationY(0f)
            .alpha(1f)
            .setDuration(250)
            .setListener(null)
            .start()
    }

    private fun hideInfoCard() {
        val card = binding.cameraInfoCard
        // Cancel any running animation to prevent race conditions
        card.animate().cancel()
        if (card.visibility == View.VISIBLE) {
            card.animate()
                .translationY(100f)
                .alpha(0f)
                .setDuration(200)
                .setListener(object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        card.visibility = View.GONE
                        card.translationY = 0f
                        card.alpha = 1f
                    }
                })
                .start()
        }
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
