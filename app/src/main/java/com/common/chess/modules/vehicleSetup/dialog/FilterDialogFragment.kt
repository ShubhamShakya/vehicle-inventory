package com.common.chess.modules.vehicleSetup.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.common.chess.R
import com.common.chess.databinding.DialogFilterBinding
import com.common.chess.modules.vehicleSetup.adapter.BrandAdapter
import com.common.chess.modules.vehicleSetup.adapter.FuelAdapter
import com.common.chess.modules.vehicleSetup.models.Vehicle
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class FilterDialogFragment : DialogFragment() {

    private lateinit var binding: DialogFilterBinding
    private lateinit var brandAdapter: BrandAdapter
    private lateinit var fuelAdapter: FuelAdapter
    private val viewModel: AddVehicleViewModel by activityViewModels() // shared with activity

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.SlideUpDialog)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = DialogFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            WindowInsetsCompat.CONSUMED
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireActivity())
        brandAdapter = BrandAdapter(Vehicle.brands, viewModel)
        fuelAdapter = FuelAdapter(Vehicle.fuelTypeList, viewModel)
        setupTabs()
        setupButtons()
    }

    private fun setupTabs() {

        binding.btnBrand.setOnClickListener {
            highlightSelectedTab(binding.btnBrand)
            showBrandList()
        }

        binding.btnFuel.setOnClickListener {
            highlightSelectedTab(binding.btnFuel)
            showFuelList()
        }
        // Default select Brand
        binding.btnBrand.performClick()
    }

    private fun highlightSelectedTab(selected: View) {
        binding.btnBrand.isSelected = selected == binding.btnBrand
        binding.btnFuel.isSelected = selected == binding.btnFuel

        if(binding.btnBrand.isSelected)
            binding.btnBrand.setTextColor(ContextCompat.getColor(requireContext(),R.color.fab_color))
        else
            binding.btnBrand.setTextColor(ContextCompat.getColor(requireContext(),R.color.black))

        if(binding.btnFuel.isSelected)
            binding.btnFuel.setTextColor(ContextCompat.getColor(requireContext(),R.color.fab_color))
        else
            binding.btnFuel.setTextColor(ContextCompat.getColor(requireContext(),R.color.black))

    }

    private fun showBrandList() {
        binding.recyclerView.adapter = brandAdapter
    }

    private fun showFuelList() {
        binding.recyclerView.adapter = fuelAdapter
    }

    private fun setupButtons() {
        binding.btnClear.setOnClickListener {
            viewModel.clearFilters()
            viewModel.fetchFilteredVehicles()
            dismiss()
            brandAdapter.notifyDataSetChanged()
            fuelAdapter.notifyDataSetChanged()

        }
        binding.btnClose.setOnClickListener {
            dismiss()
        }
        binding.btnApply.setOnClickListener {
            viewModel.fetchFilteredVehicles()
            dismiss()
        }
    }
}
