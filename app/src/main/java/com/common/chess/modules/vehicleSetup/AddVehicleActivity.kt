package com.common.chess.modules.vehicleSetup

import android.os.Bundle
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.ViewModelProvider
import com.common.chess.R
import com.common.chess.databinding.ActivityAddVehicleNewBinding
import com.common.chess.modules.roomDb.VehicleDatabase
import com.common.chess.modules.roomDb.VehicleRepository
import com.common.chess.modules.roomDb.VehicleViewModelFactory
import com.common.chess.modules.roomDb.models.VehicleModel
import com.common.chess.modules.vehicleSetup.dialog.VehicleBrandDialog
import com.common.chess.modules.vehicleSetup.dialog.VehicleFuelDialog
import com.common.chess.modules.vehicleSetup.dialog.VehicleModelDialog
import com.common.chess.modules.vehicleSetup.models.Vehicle
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class AddVehicleActivity : BaseCompatActivity() {

    lateinit var binding: ActivityAddVehicleNewBinding
    private lateinit var viewModel: AddVehicleViewModel

    private val taskDao by lazy {
        VehicleDatabase.getDatabase(application).vehicleDao()
    }
    val repository by lazy {
        VehicleRepository(taskDao)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddVehicleNewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Create ViewModel with factory
        val factory = VehicleViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AddVehicleViewModel::class.java]

        // Observe changes in selected brand
        viewModel.selectedBrand.observe(this) { brand ->
            binding.tilBrand.editText?.setText(Vehicle.getBrandTitleByIndex(brand!!) ?: "")
            binding.etBrand.apply {
                setTextColor(ContextCompat.getColor(context, R.color.black)) // your new color
                typeface = ResourcesCompat.getFont(context, R.font.satoshi_bold) // apply bold font
                hint = "" // hide placeholder "Select a Brand"
            }
        }
        // Observe changes in selected model
        viewModel.selectedModel.observe(this) { model ->
            binding.tilModel.editText?.setText(Vehicle.getModelTitleByIndex(model!!) ?: "")
            binding.etModel.apply {
                setTextColor(ContextCompat.getColor(context, R.color.black)) // your new color
                typeface = ResourcesCompat.getFont(context, R.font.satoshi_bold) // apply bold font
                hint = "" // hide placeholder "Select a Brand"
            }
        }
        // Observe changes in selected fuel type
        viewModel.selectedFuel.observe(this) { fuelType ->
            binding.tilFuel.editText?.setText(Vehicle.getFuelTypeTitleByIndex(fuelType!!) ?: "")
            binding.etFuel.apply {
                setTextColor(ContextCompat.getColor(context, R.color.black)) // your new color
                typeface = ResourcesCompat.getFont(context, R.font.satoshi_bold) // apply bold font
                hint = "" // hide placeholder "Select a Brand"
            }
        }

        binding.tilBrand.setOnClickListener { selectVehicleBrand() }

        binding.etBrand.setOnClickListener { selectVehicleBrand() }

        binding.tilModel.setOnClickListener { selectVehicleModel() }

        binding.etModel.setOnClickListener { selectVehicleModel() }

        binding.tilFuel.setOnClickListener { selectVehicleFuel() }

        binding.etFuel.setOnClickListener { selectVehicleFuel() }

        binding.btnContinue.setOnClickListener { saveVehicleDetails() }

        binding.recancel.setOnClickListener { finish() }

        viewModel.insertStatus.observe(this) { isSuccess ->
            if (isSuccess) {
                Toast.makeText(this, "Vehicle saved successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        binding.etVehicleNumber.addTextChangedListener {
            binding.etVehicleNumber.typeface = ResourcesCompat.getFont(this, R.font.satoshi_bold)
        }
        binding.etYearOfPurchase.addTextChangedListener {
            binding.etVehicleNumber.typeface = ResourcesCompat.getFont(this, R.font.satoshi_bold)
        }
        binding.etOwnerName.addTextChangedListener {
            binding.etVehicleNumber.typeface = ResourcesCompat.getFont(this, R.font.satoshi_bold)
        }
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

    private fun saveVehicleDetails() {
        if(validateFields()) {
            val brand = viewModel.selectedBrand.value?.toInt()
            val model = viewModel.selectedModel.value.toString()
            val fuelType = viewModel.selectedFuel.value?.toInt()
            val vehicleNumber = binding.tilVehicleNumber.editText?.text?.trim().toString()
            val yop = binding.yearOfPurchase.editText?.text?.trim().toString()
            val ownerFullName = binding.ownerName.editText?.text?.trim().toString()
            val vehicle = VehicleModel(brand = brand?:-1, model = model, fuelType = fuelType?:-1, YOP = yop, numberPlate = vehicleNumber, ownerName = ownerFullName)
            viewModel.insert(vehicle)
        }
    }

    private fun validateFields(): Boolean {
        return when {
            viewModel.selectedBrand.value == null -> {
                Toast.makeText(this, "Please select a brand", Toast.LENGTH_SHORT).show()
                false
            }
            viewModel.selectedModel.value == null -> {
                Toast.makeText(this, "Please select a model", Toast.LENGTH_SHORT).show()
                false
            }
            viewModel.selectedFuel.value == null -> {
                Toast.makeText(this, "Please select a fuel type", Toast.LENGTH_SHORT).show()
                false
            }
            binding.tilVehicleNumber.editText?.text.isNullOrBlank() -> {
                Toast.makeText(this, "Please enter vehicle number", Toast.LENGTH_SHORT).show()
                false
            }
            binding.yearOfPurchase.editText?.text.isNullOrBlank() -> {
                Toast.makeText(this, "Please enter year of purchase", Toast.LENGTH_SHORT).show()
                false
            }
            binding.ownerName.editText?.text.isNullOrBlank() -> {
                Toast.makeText(this, "Please enter owner's full name", Toast.LENGTH_SHORT).show()
                false
            }
            else -> true
        }
    }



}