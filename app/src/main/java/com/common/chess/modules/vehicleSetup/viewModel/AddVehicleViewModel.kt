package com.common.chess.modules.vehicleSetup.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.common.chess.modules.roomDb.VehicleRepository
import com.common.chess.modules.roomDb.models.VehicleModel
import com.common.chess.modules.vehicleSetup.utils.Resource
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

    fun getAllVehicles() = repository.getAllVehicles()
    fun getAllVehiclesCount() = repository.getAllVehiclesCount()
    fun getAllEVVehiclesCount(id: Int) = repository.getAllEVVehiclesCount(id)

    // Store multiple selected brands and fuel types as sets of IDs
    val selectedBrands = MutableLiveData<MutableSet<Int>>(mutableSetOf())
    val selectedFuelTypes = MutableLiveData<MutableSet<Int>>(mutableSetOf())

    fun toggleBrandSelection(id: Int) {
        val current = selectedBrands.value ?: mutableSetOf()
        if (current.contains(id)) current.remove(id) else current.add(id)
        selectedBrands.value = current
    }

    fun toggleFuelSelection(id: Int) {
        val current = selectedFuelTypes.value ?: mutableSetOf()
        if (current.contains(id)) current.remove(id) else current.add(id)
        selectedFuelTypes.value = current
    }

    /** ✅ Clears all selected filters */
    fun clearFilters() {
        selectedBrands.value = mutableSetOf()
        selectedFuelTypes.value = mutableSetOf()
    }

    private val _filteredVehicles = MutableLiveData<Resource<List<VehicleModel>>>()
    val filteredVehicles: LiveData<Resource<List<VehicleModel>>> = _filteredVehicles

    /** ✅ Fetch vehicles based on currently selected filters */
//    fun fetchFilteredVehicles() {
//        viewModelScope.launch {
//            val brands = selectedBrands.value ?: emptySet()
//            val fuels = selectedFuelTypes.value ?: emptySet()
//            val vehicles = repository.getFilteredVehicles(brands, fuels)
//            _filteredVehicles.postValue(vehicles)
//        }
//    }


    // Track if filter is active
    private var isFilterActive = false

    /** ✅ Fetch vehicles based on currently selected filters */
    fun fetchFilteredVehicles() {
        _filteredVehicles.value = Resource.Loading() // Optional: Add loading state

        viewModelScope.launch {
            _filteredVehicles.value = Resource.Loading()

            try {
                val brands = selectedBrands.value ?: emptySet()
                val fuels = selectedFuelTypes.value ?: emptySet()
                val vehicles = repository.getFilteredVehicles(brands, fuels)

                _filteredVehicles.value = when {
                    vehicles.isEmpty() && (brands.isNotEmpty() || fuels.isNotEmpty()) ->
                        Resource.Empty("No vehicles match your filters")
                    vehicles.isEmpty() ->
                        Resource.Empty()
                    else ->
                        Resource.Success(vehicles)
                }
            } catch (e: Exception) {
                _filteredVehicles.value = Resource.Error(e)
            }
        }
    }
}
