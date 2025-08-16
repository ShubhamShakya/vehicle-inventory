package com.common.chess.modules.vehicleSetup.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.R
import com.common.chess.databinding.DialogVehicleBrandSelectorBinding
import com.common.chess.databinding.ItemVehicleBrandBinding
import com.common.chess.modules.vehicleSetup.models.Vehicle
import com.common.chess.modules.vehicleSetup.utils.BaseDialogFragment
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class VehicleFuelDialog() : BaseDialogFragment() {

    private lateinit var binding: DialogVehicleBrandSelectorBinding
    lateinit var viewModel: AddVehicleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.SlideUpDialog)
        viewModel = ViewModelProvider(requireActivity())[AddVehicleViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogVehicleBrandSelectorBinding.inflate(inflater, container, false)

        binding.rvBrands.layoutManager = LinearLayoutManager(requireContext())
        val adapter = VehicleBrandAdapter(Vehicle.fuelTypeList) { selectedFuel ->
            viewModel.selectFuel(selectedFuel) // Update Activity ViewModel
            dismiss() // Close dialog
        }

        binding.rvBrands.adapter = adapter

        // Observe LiveData to update selection
        viewModel.selectedFuel.observe(viewLifecycleOwner) { selected ->
            adapter.setSelectedFuel(selected!!)
        }

        binding.btnClose.setOnClickListener { dismiss() }

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    class VehicleBrandAdapter(
        private val items: List<String>,
        private val onClick: (Int) -> Unit
    ) : RecyclerView.Adapter<VehicleBrandAdapter.BrandViewHolder>() {

        private var selectedPosition = -1

        inner class BrandViewHolder(val binding: ItemVehicleBrandBinding) :
            RecyclerView.ViewHolder(binding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandViewHolder {
            val binding = ItemVehicleBrandBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return BrandViewHolder(binding)
        }

        override fun onBindViewHolder(holder: BrandViewHolder, position: Int) {
            val  brandName = items[position]
            val binding = holder.binding

            val iconRes = 0
            if (iconRes != 0) {
                binding.ivBrand.visibility = View.VISIBLE
                binding.ivBrand.setImageResource(iconRes)
            } else {
                binding.ivBrand.setImageDrawable(null)
                binding.ivBrand.visibility = View.GONE
            }

            binding.tvBrand.text = brandName
            binding.rbSelect.isChecked = position == selectedPosition

            // Row background based on selection
            val context = binding.root.context
            binding.brandContainer.apply {
                background = null // reset MaterialCardView's internal background
                setBackgroundResource(
                    if (position == selectedPosition) {
                        binding.tvBrand.typeface =
                            ResourcesCompat.getFont(context, R.font.satoshi_bold)
                        R.drawable.selected_brand_bg
                    } else {
                        binding.tvBrand.typeface =
                            ResourcesCompat.getFont(context, R.font.satoshi_medium)
                        R.drawable.unselected_brand_bg
                    }
                )
            }

            binding.brandContainer.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(previousPosition)
                notifyItemChanged(position)
                onClick(selectedPosition)
            }
        }

        override fun getItemCount() = items.size

        fun setSelectedFuel(brand: Int) {
            selectedPosition = brand
            notifyDataSetChanged()
        }
    }

}
