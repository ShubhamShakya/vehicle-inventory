package com.common.chess.modules.roomDb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.common.chess.ChessBoard
import com.common.chess.modules.roomDb.models.VehicleModel

@Dao
interface VehicleDao {

    @Query("SELECT * FROM vehicle_details WHERE id = :boardId")
    fun getVehicleModelById(boardId: Int): VehicleModel

    @Query("SELECT * FROM vehicle_details WHERE id = :boardId")
    fun getVehicleModelByIdLiveData(boardId: Int): LiveData<VehicleModel>

    @Update
    suspend fun update(vehicleModel: VehicleModel)

    @Query("SELECT * FROM vehicle_details ORDER BY timestamp DESC")
    fun getAllVehicles(): LiveData<List<VehicleModel>>

    @Query("SELECT * FROM vehicle_details ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestVehicleModel(): VehicleModel?

    @Query("SELECT COUNT(*) FROM vehicle_details")
    suspend fun getVehiclesCount(): Int

    @Query("SELECT * FROM vehicle_details WHERE fuelType = :vehicleFuelType")
    suspend fun getVehicleByFuelType(vehicleFuelType: VehicleFuelType): List<VehicleModel>

    @Query("SELECT COUNT(*) FROM vehicle_details WHERE fuelType = :vehicleFuelType")
    suspend fun getVehicleCountByStatus(vehicleFuelType: VehicleFuelType): Int

    @Query("SELECT * FROM vehicle_details WHERE fuelType = :vehicleFuelType")
    fun getVehiclesByStatusLiveData(vehicleFuelType: VehicleFuelType): LiveData<List<VehicleModel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(vehicleModel: VehicleModel)

    @Delete
    suspend fun delete(vehicleModel: VehicleModel)

    @Query("DELETE FROM vehicle_details")
    suspend fun deleteAllVehicles()

    @Query("DELETE FROM vehicle_details WHERE id = :vehicleId")
    suspend fun deleteVehicleById(vehicleId: Int)

    @Query("SELECT * FROM vehicle_details")
    suspend fun getAll(): List<VehicleModel>

    @Query("SELECT * FROM vehicle_details WHERE brand IN (:brands)")
    suspend fun getByBrands(brands: List<Int>): List<VehicleModel>

    @Query("SELECT * FROM vehicle_details WHERE fuelType IN (:fuels)")
    suspend fun getByFuels(fuels: List<Int>): List<VehicleModel>

    @Query("SELECT * FROM vehicle_details WHERE brand IN (:brands) AND fuelType IN (:fuels)")
    suspend fun getByBrandsAndFuels(brands: List<Int>, fuels: List<Int>): List<VehicleModel>

    @Query("SELECT COUNT(*) FROM vehicle_details WHERE fuelType = :fuelTypeId")
    fun getVehicleCountByFuelType(fuelTypeId: Int): LiveData<Int>

    @Query("SELECT COUNT(*) FROM vehicle_details")
    fun getVehicleCount(): LiveData<Int>

}

enum class VehicleFuelType {
    PETROL,
    ELECTRIC,
    CNG,
    DIESEL
}
