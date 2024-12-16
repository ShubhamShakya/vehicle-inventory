package com.common.chess.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.common.chess.roomdb.ChessData
import com.common.chess.roomdb.ChessRepository
import kotlinx.coroutines.launch

class ChessBoardViewModel(application: Application, private val repository: ChessRepository) : AndroidViewModel(application) {

    val notesList: LiveData<List<ChessData>> = repository.getAllNotes()

    suspend fun getNotesCount(): Int {
        return repository.getPieceCount()
    }

    fun addNote(chessData: ChessData) {
        viewModelScope.launch {
            repository.addNote(chessData)
        }
        Log.d("NotesViewModel", "Note added: $chessData")
    }

    fun removeNote(chessData: ChessData) {
        viewModelScope.launch {
            repository.removeNote(chessData)
        }
        Log.d("NotesViewModel", "Note removed: $chessData")
    }

    fun updateNote(chessData: ChessData) {
        viewModelScope.launch {
            repository.update(chessData)
        }
        Log.d("NotesViewModel", "Note updated: $chessData")
    }

    fun removeAllNotes() {
        viewModelScope.launch {
            repository.removeAllNotes()
        }
        Log.d("NotesViewModel", "All notes removed")
    }

    // This method should return LiveData<chessData>
    fun getNoteById(noteId: Int): LiveData<ChessData> {
        return repository.getPieceById(noteId)
    }
}
