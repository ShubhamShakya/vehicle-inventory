package com.common.chess.modules.roomDb

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.common.chess.modules.vehicleSetup.viewModel.AddVehicleViewModel

class VehicleViewModelFactory(
    private val repository: VehicleRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddVehicleViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddVehicleViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
