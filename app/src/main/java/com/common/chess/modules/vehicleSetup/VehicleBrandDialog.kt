package com.common.chess.modules.vehicleSetup

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.R
import com.common.chess.databinding.DialogVehicleBrandSelectorBinding
import com.common.chess.databinding.ItemVehicleBinding
import com.common.chess.databinding.ItemVehicleBrandBinding
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class VehicleBrandDialog(
    private val brands: List<Pair<Int, String>>,
    private val onBrandSelected: (String) -> Unit
) : BottomSheetDialogFragment() {

    private lateinit var binding: DialogVehicleBrandSelectorBinding

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = BottomSheetDialog(requireContext(), R.style.FullScreenBottomSheetDialog)
        dialog.behavior.state = BottomSheetBehavior.STATE_EXPANDED
        dialog.behavior.skipCollapsed = true
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogVehicleBrandSelectorBinding.inflate(inflater, container, false)

        binding.rvBrands.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBrands.adapter = VehicleBrandAdapter(brands) { brand ->
            onBrandSelected(brand)
            dismiss()
        }

        return binding.root
    }

    class VehicleBrandAdapter(
        private val items: List<Pair<Int, String>>,
        private val onClick: (String) -> Unit
    ) : RecyclerView.Adapter<VehicleBrandAdapter.BrandViewHolder>() {

        private var selectedPosition = -1

        inner class BrandViewHolder(val binding: ItemVehicleBrandBinding) :
            RecyclerView.ViewHolder(binding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandViewHolder {
            val binding = ItemVehicleBrandBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return BrandViewHolder(binding)
        }

        override fun onBindViewHolder(holder: BrandViewHolder, position: Int) {
            val (iconRes, brandName) = items[position]
            val binding = holder.binding

            if (iconRes != 0) binding.ivBrand.setImageResource(iconRes)
            else binding.ivBrand.setImageDrawable(null)

            binding.tvBrand.text = brandName
            binding.rbSelect.isChecked = position == selectedPosition

            // Row background based on selection
            val context = binding.root.context
            binding.brandContainer.background = ContextCompat.getDrawable(
                context,
                if (position == selectedPosition) R.drawable.selected_brand_bg
                else R.drawable.unselected_brand_bg
            )

            binding.brandContainer.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(previousPosition)
                notifyItemChanged(position)
                onClick(brandName)
            }
        }

        override fun getItemCount() = items.size
    }

}
