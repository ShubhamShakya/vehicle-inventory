package com.common.chess.settingsModule

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.databinding.ListItemSettingsBinding

class SettingsAdapter(
    val settingsList: List<SettingsItem>,
    private val itemClickListener: OnItemClickListener
) : RecyclerView.Adapter<SettingsAdapter.SettingsViewHolder>() {

    override fun getItemCount(): Int = settingsList.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SettingsViewHolder {
        val binding =
            ListItemSettingsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SettingsViewHolder(binding, itemClickListener)
    }

    override fun onBindViewHolder(holder: SettingsViewHolder, position: Int) {
        val settingsItem = settingsList[position]
        holder.bind(settingsItem)
    }

    inner class SettingsViewHolder(
        private val binding: ListItemSettingsBinding,
        private val itemClickListener: OnItemClickListener
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                itemClickListener.onItemClick(adapterPosition)
            }
        }

        fun bind(settingsItem: SettingsItem) {
            binding.ivIcon.setImageResource(settingsItem.iconResId)
            binding.tvTitle.text = settingsItem.title

            // Show or hide description based on its presence
            if (settingsItem.description != null) {
                binding.tvDescription.visibility = View.VISIBLE
                binding.tvDescription.text = settingsItem.description
            } else {
                binding.tvDescription.visibility = View.GONE
            }

            // Handle Dark Mode toggle
            if (settingsItem.title == "Dark Mode") {
                binding.toggleSwitch.visibility = View.VISIBLE
                binding.toggleSwitch.isChecked = settingsItem.isChecked ?: false

                // Listen for switch toggle changes
                binding.toggleSwitch.setOnCheckedChangeListener { _, isChecked ->
                    settingsItem.isChecked = isChecked
                    itemClickListener.onItemClick(adapterPosition)
                }
            } else {
                binding.toggleSwitch.visibility = View.GONE
            }
        }
    }

    interface OnItemClickListener {
        fun onItemClick(position: Int)
    }
}