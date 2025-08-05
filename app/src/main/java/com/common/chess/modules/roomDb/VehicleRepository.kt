package com.common.chess.modules.roomDb

import android.icu.util.VersionInfo
import androidx.lifecycle.LiveData
import com.common.chess.ChessBoard
import com.common.chess.modules.roomDb.models.VehicleModel

class VehicleRepository(private val chessDao: VehicleDao) {

    fun getAllVehicles() = chessDao.getAllVehicles()

    suspend fun getLatestVehicleModel() = chessDao.getLatestVehicleModel()

    suspend fun getVehiclesCount(): Int {
        return chessDao.getVehiclesCount()
    }

    fun getVehicleModelById(boardId: Int): VehicleModel {
        return chessDao.getVehicleModelById(boardId)
    }

    suspend fun update(vehicleModel: VehicleModel) {
        chessDao.update(vehicleModel)
    }

    suspend fun getVehicleCountByFuelType(status: VehicleFuelType): Int {
        return chessDao.getVehicleCountByStatus(status)
    }

    suspend fun getVehiclesByFuelType(status: VehicleFuelType): List<VehicleModel> {
        return chessDao.getVehicleByFuelType(status)
    }

    fun getVehiclesByStatusLiveData(status: VehicleFuelType): LiveData<List<VehicleModel>> {
        return chessDao.getVehiclesByStatusLiveData(status)
    }

    suspend fun deleteAllVehicles() {
        chessDao.deleteAllVehicles()
    }

    suspend fun deleteVehicle(vehicle: VehicleModel) {
        chessDao.delete(vehicle)
    }

    suspend fun deleteVehicleById(boardId: Int) {
        chessDao.deleteVehicleById(boardId)
    }
}