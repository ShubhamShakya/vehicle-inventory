package com.common.chess.modules.vehicleSetup.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.databinding.FilterItemBinding
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class FuelAdapter(
    private val fuels: List<String>,
    private val viewModel: AddVehicleViewModel
) : RecyclerView.Adapter<FuelAdapter.FuelViewHolder>() {

    inner class FuelViewHolder(val binding: FilterItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FuelViewHolder {
        val binding = FilterItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FuelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FuelViewHolder, position: Int) {
        val fuel = fuels[position]
        val selectedSet = viewModel.selectedFuelTypes.value ?: mutableSetOf()

        holder.binding.apply {
            tvBrandName.text = fuel
            checkbox.isChecked = selectedSet.contains(position)

            root.setOnClickListener {
                viewModel.toggleFuelSelection(position)
                notifyItemChanged(position)
            }

            checkbox.setOnClickListener {
                viewModel.toggleFuelSelection(position)
                notifyItemChanged(position)
            }
        }
    }

    override fun getItemCount(): Int = fuels.size
}


