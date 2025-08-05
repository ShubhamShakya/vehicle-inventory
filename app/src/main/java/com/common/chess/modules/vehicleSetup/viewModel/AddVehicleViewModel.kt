package com.common.chess.modules.vehicleSetup.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.common.chess.modules.roomDb.VehicleRepository
import com.common.chess.modules.roomDb.models.VehicleModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddVehicleViewModel(private val repository: VehicleRepository) : ViewModel() {

    // Backing field (private)
    private val _selectedBrand = MutableLiveData<Int?>()
    
    // Public immutable LiveData
    val selectedBrand: LiveData<Int?> get() = _selectedBrand

    // Function to update selection
    fun selectBrand(brand: Int) {
        _selectedBrand.value = brand
    }
    // Backing field (private)
    private val _selectedModel = MutableLiveData<Int?>()

    // Public immutable LiveData
    val selectedModel: LiveData<Int?> get() = _selectedModel

    // Function to update selection
    fun selectModel(brand: Int) {
        _selectedModel.value = brand
    }

    // Backing field (private)
    private val _selectedFuel = MutableLiveData<Int?>()

    // Public immutable LiveData
    val selectedFuel: LiveData<Int?> get() = _selectedFuel

    // Function to update selection
    fun selectFuel(brand: Int) {
        _selectedFuel.value = brand
    }

    private val _insertStatus = MutableLiveData<Boolean>()
    val insertStatus: LiveData<Boolean> = _insertStatus

    fun insert(vehicle: VehicleModel) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(vehicle)
            _insertStatus.postValue(true) // Notify success
        }
    }
}
