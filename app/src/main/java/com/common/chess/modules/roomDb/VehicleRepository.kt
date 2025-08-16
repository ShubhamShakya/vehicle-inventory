package com.common.chess.modules.roomDb

import androidx.lifecycle.LiveData
import com.common.chess.modules.roomDb.models.VehicleModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class VehicleRepository(private val vehicleDao: VehicleDao) {

    fun getAllVehicles() = vehicleDao.getAllVehicles()
    fun getAllVehiclesCount() = vehicleDao.getVehicleCount()
    fun getAllEVVehiclesCount(id: Int) = vehicleDao.getVehicleCountByFuelType(id)

    suspend fun getFilteredVehicles(
        brands: Set<Int>,   // nullable
        fuels: Set<Int>
    ): List<VehicleModel> {
        val brandList = brands.orEmpty()
        val fuelList = fuels.orEmpty()

        return when {
            brandList.isEmpty() && fuelList.isEmpty() -> vehicleDao.getAll()
            brandList.isEmpty() -> vehicleDao.getByFuels(fuelList.toList())
            fuelList.isEmpty() -> vehicleDao.getByBrands(brandList.toList())
            else -> vehicleDao.getByBrandsAndFuels(brandList.toList(), fuelList.toList())
        }
    }

    suspend fun insert(vehicleModel: VehicleModel) {
        withContext(Dispatchers.IO) {
            vehicleDao.insert(vehicleModel)
        }
    }
}