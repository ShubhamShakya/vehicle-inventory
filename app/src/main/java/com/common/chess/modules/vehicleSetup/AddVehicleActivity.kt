package com.common.chess.modules.vehicleSetup

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.common.chess.databinding.ActivityAddVehicleNewBinding
import com.common.chess.databinding.ActivityVehicleDetailsBinding
import com.common.chess.modules.roomDb.models.VehicleModel
import com.common.chess.modules.vehicleSetup.adapter.VehicleAdapter
import com.common.chess.modules.vehicleSetup.models.Vehicle

class AddVehicleActivity : AppCompatActivity() {

    lateinit var binding: ActivityAddVehicleNewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddVehicleNewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tilBrand.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                VehicleBrandDialog(Vehicle.brands) { selectedBrand ->
                    Toast.makeText(this@AddVehicleActivity, "Selected: $selectedBrand", Toast.LENGTH_SHORT).show()
                }.show(supportFragmentManager, "VehicleBrandDialog")
            }
        })

        binding.etBrand.setOnClickListener(object: View.OnClickListener{
            override fun onClick(v: View?) {
                VehicleBrandDialog(Vehicle.brands) { selectedBrand ->
                    Toast.makeText(this@AddVehicleActivity, "Selected: $selectedBrand", Toast.LENGTH_SHORT).show()
                }.show(supportFragmentManager, "VehicleBrandDialog")
            }
        })

//        binding.tilModel.setOnClickListener(object: View.OnClickListener{
//            override fun onClick(v: View?) {
//                VehicleBrandDialog(Vehicle.brands) { selectedBrand ->
//                    Toast.makeText(this@AddVehicleActivity, "Selected: $selectedBrand", Toast.LENGTH_SHORT).show()
//                }.show(supportFragmentManager, "VehicleBrandDialog")
//            }
//        })
//
//        binding.tilFuel.setOnClickListener(object: View.OnClickListener{
//            override fun onClick(v: View?) {
//                VehicleBrandDialog(Vehicle.brands) { selectedBrand ->
//                    Toast.makeText(this@AddVehicleActivity, "Selected: $selectedBrand", Toast.LENGTH_SHORT).show()
//                }.show(supportFragmentManager, "VehicleBrandDialog")
//            }
//        })

    }
}