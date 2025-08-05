package com.common.chess.modules.roomDb.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Calendar
import java.time.LocalDate
import java.time.Period

@Entity(tableName = "vehicle_details")
data class VehicleModel(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val model: String,
    val brand: String,
    val numberPlate: String,
    val fuelType: String,
    val YOP: String, // Year of Purchase
    val ownerName: String,
    val timestamp: Long = Calendar.getInstance().timeInMillis
) {
    fun getYearMonthDiff(manufacturingMonth: Int = 1): String {
        val manufacturingDate = LocalDate.of(YOP.toInt(), manufacturingMonth, 1)
        val currentDate = LocalDate.now()
        val period = Period.between(manufacturingDate, currentDate)

        val years = period.years
        val months = period.months

        return "${years} years ${months} months"
    }

}