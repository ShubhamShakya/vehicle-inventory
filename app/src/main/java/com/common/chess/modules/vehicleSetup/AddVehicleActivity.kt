package com.common.chess.modules.vehicleSetup

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.common.chess.databinding.ActivityAddVehicleNewBinding
import com.common.chess.modules.vehicleSetup.models.Vehicle
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class AddVehicleActivity : AppCompatActivity() {

    lateinit var binding: ActivityAddVehicleNewBinding
    private lateinit var viewModel: AddVehicleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddVehicleNewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize ViewModel
        viewModel = ViewModelProvider(this)[AddVehicleViewModel::class.java]

        // Observe changes in selected brand
        viewModel.selectedBrand.observe(this) { brand ->
            binding.tilBrand.editText?.setText(Vehicle.getBrandTitleByIndex(brand!!) ?: "")
        }
        // Observe changes in selected model
        viewModel.selectedModel.observe(this) { model ->
            binding.tilModel.editText?.setText(Vehicle.getModelTitleByIndex(model!!) ?: "")
        }
        // Observe changes in selected fuel type
        viewModel.selectedFuel.observe(this) { fuelType ->
            binding.tilFuel.editText?.setText(Vehicle.getFuelTypeTitleByIndex(fuelType!!) ?: "")
        }

        binding.tilBrand.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                selectVehicleBrand()
            }
        })

        binding.etBrand.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                selectVehicleBrand()
            }
        })

        binding.tilModel.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                selectVehicleModel()
            }
        })

        binding.etModel.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                selectVehicleModel()
            }
        })

        binding.tilFuel.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
               selectVehicleFuel()
            }
        })

        binding.etFuel.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
               selectVehicleFuel()
            }
        })

    }

    private fun selectVehicleBrand() {
        VehicleBrandDialog(Vehicle.brands).show(supportFragmentManager, "VehicleBrandDialog")
    }

    private fun selectVehicleModel() {
        VehicleModelDialog(Vehicle.modelList).show(supportFragmentManager, "VehicleModelDialog")
    }

    private fun selectVehicleFuel() {
        VehicleFuelDialog(Vehicle.fuelTypeList).show(supportFragmentManager, "VehicleFuelDialog")
    }


}