package com.common.chess.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.common.chess.ChessBoard
import com.common.chess.roomdb.ChessBoardStatus
import com.common.chess.roomdb.ChessRepository
import kotlinx.coroutines.launch

class ChessBoardViewModel(application: Application, private val repository: ChessRepository) :
    AndroidViewModel(application) {

//    val notesList: LiveData<List<ChessData>> = repository.getAllNotes()

    suspend fun getBoardCount(): Int {
        return repository.getBoardCount()
    }

    fun loadChessBoard(boardId: Int): ChessBoard {
        return repository.getChessBoardById(boardId)
    }

    fun getBoardsByStatus(status: ChessBoardStatus): LiveData<List<ChessBoard>> {
        return repository.getBoardsByStatusLiveData(status)
    }

    suspend fun getBoardCountByStatus(status: ChessBoardStatus): Int {
        return repository.getBoardCountByStatus(status)
    }

    fun updateChessBoard(chessBoard: ChessBoard) {
        viewModelScope.launch {
            repository.update(chessBoard)
        }
        Log.d("ChessBoardViewModel", "ChessBoard updated: $chessBoard")
    }

    fun addChessBoard(chessBoard: ChessBoard) {
        viewModelScope.launch {
            repository.insert(chessBoard)
        }
        Log.d("ChessBoardViewModel", "ChessBoard added: $chessBoard")
    }

    fun removeChessBoard(chessBoard: ChessBoard) {
        viewModelScope.launch {
            repository.deleteChessBoard(chessBoard)
        }
        Log.d("ChessBoardViewModel", "chessboard removed: $chessBoard")
    }


    fun deleteAllChessBoards() {
        viewModelScope.launch {
            repository.deleteAllChessBoards()
        }
        Log.d("ChessBoardViewModel", "All chessboards removed")
    }

    fun removeChessBoardByID(id: Int) {
        viewModelScope.launch {
            repository.deleteChessBoardById(id)
        }
        Log.d("ChessBoardViewModel", "ChessBoard id : $id removed")
    }

    fun getAllChessBoards() = repository.getAllChessBoards()

    suspend fun getLatestChessBoard() = repository.getLatestChessBoard()

//    suspend fun getNotesCount(): Int {
//        return repository.getPieceCount()
//    }
//
//    fun addNote(chessData: ChessData) {
//        viewModelScope.launch {
//            repository.addNote(chessData)
//        }
//        Log.d("NotesViewModel", "Note added: $chessData")
//    }
//
//    fun updateNote(chessData: ChessData) {
//        viewModelScope.launch {
//            repository.update(chessData)
//        }
//        Log.d("NotesViewModel", "Note updated: $chessData")
//    }
//
//
//    // This method should return LiveData<chessData>
//    fun getNoteById(noteId: Int): LiveData<ChessData> {
//        return repository.getPieceById(noteId)
//    }
}
