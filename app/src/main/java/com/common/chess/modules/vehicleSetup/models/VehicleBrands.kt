package com.common.chess.modules.vehicleSetup.models

import com.common.chess.R

object Vehicle {
    val brands = listOf(
        R.drawable.ic_tata to "Tata",
        R.drawable.ic_honda to "Honda",
        R.drawable.ic_hero to "Hero",
        R.drawable.ic_bajaj to "Bajaj",
        R.drawable.ic_yamaha to "Yamaha",
        0 to "Other"
    )

    fun getBrandTitleByIndex(index: Int): String {
        return if (index in brands.indices) {
            brands[index].second
        } else {
            "Unknown"
        }
    }

    val modelList = listOf(
        "Activa 4G",
        "Activa 5G",
        "Activa 6G",
        "Activa 125",
        "Activa 125 BS6",
        "Activa H-Smart"
    )

    fun getModelTitleByIndex(index: Int): String {
        return if (index in modelList.indices) {
            modelList[index]
        } else {
            "Unknown Model"
        }
    }

    val fuelTypeList = listOf(
        "Petrol",
        "Electric",
        "Diesel",
        "CNG"
    )

    fun getFuelTypeTitleByIndex(index: Int): String {
        return if (index in fuelTypeList.indices) {
            fuelTypeList[index]
        } else {
            "Unknown Fuel Type"
        }
    }
}
