package com.common.chess.modules.vehicleSetup

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.common.chess.databinding.ActivityVehicleDetailsBinding
import com.common.chess.modules.roomDb.VehicleDatabase
import com.common.chess.modules.roomDb.VehicleRepository
import com.common.chess.modules.roomDb.VehicleViewModelFactory
import com.common.chess.modules.roomDb.models.VehicleModel
import com.common.chess.modules.vehicleSetup.adapter.VehicleAdapter
import com.common.chess.modules.vehicleSetup.dialog.FilterDialogFragment
import com.common.chess.modules.vehicleSetup.utils.Resource
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class VehicleDetailsActivity : BaseCompatActivity() {

    lateinit var binding: ActivityVehicleDetailsBinding
    lateinit var viewModel: AddVehicleViewModel

    private val taskDao by lazy {
        VehicleDatabase.getDatabase(application).vehicleDao()
    }
    val repository by lazy {
        VehicleRepository(taskDao)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerVehicles.layoutManager = LinearLayoutManager(this)
        // Create ViewModel with factory
        val factory = VehicleViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AddVehicleViewModel::class.java]

        val adapter = VehicleAdapter(emptyList())
        binding.recyclerVehicles.adapter = adapter

        viewModel.getAllVehicles().observe(this) {
            adapter.setVehicles(it)
        }
        viewModel.getAllVehiclesCount().observe(this) {
            binding.totalVehicleCount.text = it.toString()
        }
        viewModel.getAllEVVehiclesCount(1).observe(this) {
            binding.totalEVCount.text = it.toString()
        }

        binding.addVehicleBtn.setOnClickListener {
            startActivity(
                Intent(
                    this@VehicleDetailsActivity,
                    AddVehicleActivity::class.java
                )
            )
        }
        binding.layoutFilter.setOnClickListener {
            val dialog = FilterDialogFragment().apply {

            }
            dialog.show(supportFragmentManager, "FilterDialogFragment")
        }

        viewModel.filteredVehicles.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Show loading indicator if needed
//                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
//                    binding.progressBar.visibility = View.GONE
                    adapter.setVehicles(resource.data)
                }
                is Resource.Empty -> {
                    adapter.setVehicles(emptyList())
                    if (resource.message != null) {
                        Toast.makeText(this, resource.message, Toast.LENGTH_SHORT).show()
                    }
                }
                is Resource.Error -> {
                    Toast.makeText(this, "Error: ${resource.exception.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }
}