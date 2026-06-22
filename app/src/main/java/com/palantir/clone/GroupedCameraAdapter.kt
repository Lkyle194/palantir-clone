package com.palantir.clone

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.palantir.clone.data.model.CameraStream

class GroupedCameraAdapter(
    private val onItemClick: (CameraStream) -> Unit
) : ListAdapter<GroupedCameraAdapter.ListItem, RecyclerView.ViewHolder>(DIFF_CALLBACK) {

    sealed class ListItem {
        data class Header(val country: String, val cameraCount: Int) : ListItem()
        data class CameraItem(val camera: CameraStream) : ListItem()
    }

    companion object {
        private const val VIEW_TYPE_HEADER = 0
        private const val VIEW_TYPE_CAMERA = 1

        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ListItem>() {
            override fun areItemsTheSame(old: ListItem, new: ListItem): Boolean {
                return when {
                    old is ListItem.Header && new is ListItem.Header -> old.country == new.country
                    old is ListItem.CameraItem && new is ListItem.CameraItem -> old.camera.id == new.camera.id
                    else -> false
                }
            }
            override fun areContentsTheSame(old: ListItem, new: ListItem): Boolean = old == new
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is ListItem.Header -> VIEW_TYPE_HEADER
            is ListItem.CameraItem -> VIEW_TYPE_CAMERA
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_HEADER -> {
                val view = inflater.inflate(R.layout.item_country_header, parent, false)
                HeaderViewHolder(view)
            }
            VIEW_TYPE_CAMERA -> {
                val view = inflater.inflate(R.layout.item_camera, parent, false)
                CameraViewHolder(view)
            }
            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is ListItem.Header -> {
                holder as HeaderViewHolder
                holder.countryName.text = item.country
                holder.cameraCount.text = "${item.cameraCount} camera${if (item.cameraCount != 1) "s" else ""}"
            }
            is ListItem.CameraItem -> {
                holder as CameraViewHolder
                bindCamera(holder, item.camera)
            }
        }
    }

    private fun bindCamera(holder: CameraViewHolder, camera: CameraStream) {
        holder.name.text = camera.name
        holder.location.text = camera.getDisplayLocation()
        holder.category.text = camera.category
        holder.desc.text = camera.description

        // Thumbnail color by category
        val thumbColor = when (camera.category) {
            "Landmark" -> 0xFF448aff.toInt()
            "City" -> 0xFF00e5ff.toInt()
            "Nature" -> 0xFF00e676.toInt()
            "Beach" -> 0xFFFFab40.toInt()
            else -> 0xFF7c4dff.toInt()
        }
        holder.thumb.background = GradientDrawable().apply {
            setColor(thumbColor)
            cornerRadius = 12f
        }

        holder.card.setOnClickListener { onItemClick(camera) }
    }

    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val countryName: TextView = view.findViewById(R.id.header_country_name)
        val cameraCount: TextView = view.findViewById(R.id.header_camera_count)
    }

    class CameraViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val card: View = view.findViewById(R.id.camera_card)
        val thumb: ImageView = view.findViewById(R.id.camera_thumb)
        val name: TextView = view.findViewById(R.id.camera_name)
        val location: TextView = view.findViewById(R.id.camera_location)
        val category: TextView = view.findViewById(R.id.camera_category)
        val desc: TextView = view.findViewById(R.id.camera_desc)
    }
}
