package com.common.chess.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.common.chess.roomdb.ChessRepository

class ChessViewModelFactory(
    private val application: Application,
    private val repository: ChessRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChessBoardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChessBoardViewModel(application, repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
