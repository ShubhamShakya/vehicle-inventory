package com.common.chess.modules.vehicleSetup.utils

sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Loading<out T>(val data: T? = null) : Resource<T>()
    data class Empty(val message: String? = null) : Resource<Nothing>()
    data class Error(val exception: Throwable) : Resource<Nothing>()
}