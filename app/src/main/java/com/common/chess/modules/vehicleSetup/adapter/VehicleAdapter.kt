package com.common.chess.modules.vehicleSetup.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.R
import com.common.chess.databinding.ItemHeaderBinding
import com.common.chess.databinding.ItemVehicleBinding
import com.common.chess.modules.roomDb.models.VehicleModel

class VehicleAdapter(private val vehicleList: List<VehicleModel>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val VIEW_TYPE_HEADER = 0
    private val VIEW_TYPE_ITEM = 1

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) VIEW_TYPE_HEADER else VIEW_TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_HEADER) {
            val binding = ItemHeaderBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            HeaderViewHolder(binding)
        } else {
            val binding = ItemVehicleBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            ItemViewHolder(binding)
        }
    }

    override fun getItemCount(): Int = vehicleList.size + 1 // +1 for header

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ItemViewHolder) {
            val vehicle = vehicleList[position - 1] // because position 0 is header
            holder.bind(vehicle)
        }
    }

    // ---------------- ViewHolders ----------------

    inner class HeaderViewHolder(val binding: ItemHeaderBinding) :
        RecyclerView.ViewHolder(binding.root)

    inner class ItemViewHolder(val binding: ItemVehicleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(vehicle: VehicleModel) {
            binding.tvModel.text = vehicle.model
            binding.tvBrand.text = vehicle.brand
            binding.tvNumber.text = vehicle.numberPlate
            binding.tvFuel.text = vehicle.fuelType
            binding.tvYear.text = vehicle.YOP
            binding.tvDuration.text = vehicle.getYearMonthDiff()
        }
    }
}

