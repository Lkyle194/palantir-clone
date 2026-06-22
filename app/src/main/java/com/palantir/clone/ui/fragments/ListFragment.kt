package com.palantir.clone.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.palantir.clone.GroupedCameraAdapter
import com.palantir.clone.R
import com.palantir.clone.StreamPlayerActivity
import com.palantir.clone.data.CameraRepository
import com.palantir.clone.data.model.CameraStream
import com.palantir.clone.databinding.FragmentListBinding

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: GroupedCameraAdapter
    private var selectedCountry: String? = null
    private var selectedCity: String? = null
    private var currentSearchQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup RecyclerView
        adapter = GroupedCameraAdapter { camera ->
            navigateToStream(camera)
        }
        binding.cameraList.layoutManager = LinearLayoutManager(requireContext())
        binding.cameraList.adapter = adapter

        // Setup country chips
        setupCountryChips()

        // Live search with TextWatcher (debounced via postDelayed)
        binding.searchEdit.addTextChangedListener(object : TextWatcher {
            private var pendingRunnable: Runnable? = null

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                // Remove pending debounce
                pendingRunnable?.let { binding.searchEdit.removeCallbacks(it) }
                val runnable = Runnable {
                    currentSearchQuery = s?.toString() ?: ""
                    updateList()
                }
                pendingRunnable = runnable
                binding.searchEdit.postDelayed(runnable, 300)
            }
        })

        // Also handle IME action
        binding.searchEdit.setOnEditorActionListener { _, _, _ ->
            currentSearchQuery = binding.searchEdit.text.toString()
            updateList()
            true
        }

        // Show empty state setup
        binding.emptyState.visibility = View.GONE

        // Initial data load — grouped by country
        updateList()
    }

    /**
     * Build the grouped list from current filters and search query.
     * Cameras are grouped by country with section headers.
     */
    private fun updateList() {
        // Start with all cameras or filter by country
        val baseList: List<CameraStream> = when {
            selectedCity != null -> {
                CameraRepository.getCamerasByCountry(selectedCountry!!)
                    .filter { it.city == selectedCity }
            }
            selectedCountry != null -> {
                CameraRepository.getCamerasByCountry(selectedCountry!!)
            }
            else -> CameraRepository.cameras
        }

        // Apply text search
        val filtered = if (currentSearchQuery.isNotBlank()) {
            val q = currentSearchQuery.lowercase()
            baseList.filter {
                it.name.lowercase().contains(q) ||
                it.city.lowercase().contains(q) ||
                it.country.lowercase().contains(q) ||
                it.category.lowercase().contains(q) ||
                it.description.lowercase().contains(q)
            }
        } else {
            baseList
        }

        // Group by country and build adapter items
        val items = buildGroupedItems(filtered)

        // Show/hide empty state
        if (items.isEmpty()) {
            binding.emptyState.visibility = View.VISIBLE
            binding.cameraList.visibility = View.GONE
        } else {
            binding.emptyState.visibility = View.GONE
            binding.cameraList.visibility = View.VISIBLE
        }

        adapter.submitList(items)
    }

    /**
     * Build a list of Header + CameraItem entries grouped by country.
     */
    private fun buildGroupedItems(cameras: List<CameraStream>): List<GroupedCameraAdapter.ListItem> {
        val items = mutableListOf<GroupedCameraAdapter.ListItem>()
        val grouped = cameras.groupBy { it.country }
            .toSortedMap() // alphabetical by country

        for ((country, cams) in grouped) {
            items.add(GroupedCameraAdapter.ListItem.Header(country, cams.size))
            for (cam in cams.sortedBy { it.city }) {
                items.add(GroupedCameraAdapter.ListItem.CameraItem(cam))
            }
        }
        return items
    }

    private fun setupCountryChips() {
        // "All" chip first
        val allChip = Chip(requireContext()).apply {
            text = "All"
            isCheckable = true
            isChecked = true
            setChipBackgroundColorResource(android.R.color.transparent)
            setTextColor(android.content.res.ColorStateList.valueOf(
                R.color.accent_cyan
            ))
            setChipStrokeColor(
                android.content.res.ColorStateList.valueOf(
                    R.color.accent_cyan
                )
            )
            setChipStrokeWidth(2f)
            setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    selectedCountry = null
                    selectedCity = null
                    binding.cityScroll.visibility = View.GONE
                    updateList()
                }
            }
        }
        binding.countryChips.addView(allChip)

        // Country chips
        for (country in CameraRepository.countries) {
            val chip = Chip(requireContext()).apply {
                text = country
                isCheckable = true
                isChecked = false
                setChipBackgroundColorResource(android.R.color.transparent)
                setTextColor(android.content.res.ColorStateList.valueOf(
                    R.color.text_primary
                ))
                setChipStrokeColor(
                    android.content.res.ColorStateList.valueOf(
                        R.color.accent_cyan
                    )
                )
                setChipStrokeWidth(2f)
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) {
                        selectedCountry = country
                        selectedCity = null
                        showCityChips(country)
                        updateList()
                    }
                }
            }
            binding.countryChips.addView(chip)
        }
    }

    private fun showCityChips(country: String) {
        val cities = CameraRepository.citiesByCountry[country] ?: emptyList()
        if (cities.isEmpty()) {
            binding.cityScroll.visibility = View.GONE
            return
        }

        binding.cityScroll.visibility = View.VISIBLE
        binding.cityChips.removeAllViews()

        // "All cities" chip
        val allChip = Chip(requireContext()).apply {
            text = "All cities"
            isCheckable = true
            isChecked = true
            setChipBackgroundColorResource(android.R.color.transparent)
            setTextColor(android.content.res.ColorStateList.valueOf(
                R.color.text_primary
            ))
            setChipStrokeColor(
                android.content.res.ColorStateList.valueOf(
                    R.color.accent_cyan
                )
            )
            setChipStrokeWidth(2f)
            setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    selectedCity = null
                    updateList()
                }
            }
        }
        binding.cityChips.addView(allChip)

        for (city in cities) {
            val chip = Chip(requireContext()).apply {
                text = city
                isCheckable = true
                isChecked = false
                setChipBackgroundColorResource(android.R.color.transparent)
                setTextColor(android.content.res.ColorStateList.valueOf(
                    R.color.text_primary
                ))
                setChipStrokeColor(
                    android.content.res.ColorStateList.valueOf(
                        R.color.accent_cyan
                    )
                )
                setChipStrokeWidth(2f)
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) {
                        selectedCity = city
                        updateList()
                    }
                }
            }
            binding.cityChips.addView(chip)
        }
    }

    private fun navigateToStream(camera: CameraStream) {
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
