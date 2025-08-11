package com.common.chess.modules.vehicleSetup.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.databinding.FilterItemBinding
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class BrandAdapter(
    private val brands: List<Pair<Int, String>>,
    private val viewModel: AddVehicleViewModel
) : RecyclerView.Adapter<BrandAdapter.BrandViewHolder>() {

    inner class BrandViewHolder(val binding: FilterItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandViewHolder {
        val binding = FilterItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BrandViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BrandViewHolder, position: Int) {
        val brand = brands[position]
        val selectedSet = viewModel.selectedBrands.value ?: mutableSetOf()

        holder.binding.apply {
            tvBrandName.text = brand.second
            checkbox.isChecked = selectedSet.contains(position)

            root.setOnClickListener {
                viewModel.toggleBrandSelection(position)
                notifyItemChanged(position)
            }

            checkbox.setOnClickListener {
                viewModel.toggleBrandSelection(position)
                notifyItemChanged(position)
            }
        }
    }

    override fun getItemCount(): Int = brands.size
}

