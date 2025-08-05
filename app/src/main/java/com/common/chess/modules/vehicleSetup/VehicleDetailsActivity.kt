package com.common.chess.modules.vehicleSetup

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.common.chess.databinding.ActivityVehicleDetailsBinding
import com.common.chess.modules.roomDb.models.VehicleModel
import com.common.chess.modules.vehicleSetup.adapter.VehicleAdapter

class VehicleDetailsActivity : AppCompatActivity() {

    lateinit var binding: ActivityVehicleDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerVehicles.layoutManager = LinearLayoutManager(this)

        val vehicles = listOf(
            VehicleModel(1, "Activa 4G", "Honda", "KA 01 AA 0007", "Petrol", "2018", "Test User"),
            VehicleModel(2, "Nexon XM", "Tata", "KA 10 AM 2323", "Petrol", "2021", "Test User 2"),
            VehicleModel(
                3,
                "Activa 125",
                "Honda",
                "DL 8 CAF 9876",
                "Petrol",
                "2020",
                "Test User 3"
            ),
            VehicleModel(
                4,
                "Activa 125",
                "Honda",
                "DL 8 CAF 9876",
                "Petrol",
                "2020",
                "Test User 4"
            ),
            VehicleModel(5, "City VX", "Honda", "TN 22 CZ 3344", "Petrol", "2022", "Test User 5")
        )
        binding.recyclerVehicles.adapter = VehicleAdapter(vehicles)

        binding.addVehicleBtn.setOnClickListener {
            startActivity(
                Intent(
                    this@VehicleDetailsActivity,
                    AddVehicleActivity::class.java
                )
            )
        }
    }
}