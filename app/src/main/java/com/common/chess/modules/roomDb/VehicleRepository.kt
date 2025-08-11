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


    suspend fun getLatestVehicleModel() = vehicleDao.getLatestVehicleModel()

    suspend fun getVehiclesCount(): Int {
        return vehicleDao.getVehiclesCount()
    }

    fun getVehicleModelById(boardId: Int): VehicleModel {
        return vehicleDao.getVehicleModelById(boardId)
    }

    suspend fun update(vehicleModel: VehicleModel) {
        vehicleDao.update(vehicleModel)
    }

    suspend fun getVehicleCountByFuelType(status: VehicleFuelType): Int {
        return vehicleDao.getVehicleCountByStatus(status)
    }

    suspend fun getVehiclesByFuelType(status: VehicleFuelType): List<VehicleModel> {
        return vehicleDao.getVehicleByFuelType(status)
    }

    fun getVehiclesByStatusLiveData(status: VehicleFuelType): LiveData<List<VehicleModel>> {
        return vehicleDao.getVehiclesByStatusLiveData(status)
    }

    suspend fun deleteAllVehicles() {
        vehicleDao.deleteAllVehicles()
    }

    suspend fun deleteVehicle(vehicle: VehicleModel) {
        vehicleDao.delete(vehicle)
    }

    suspend fun deleteVehicleById(boardId: Int) {
        vehicleDao.deleteVehicleById(boardId)
    }

    suspend fun insert(vehicleModel: VehicleModel) {
        withContext(Dispatchers.IO) {
            vehicleDao.insert(vehicleModel)
        }
    }
}