package com.common.chess.roomdb

import android.util.Log
import androidx.lifecycle.LiveData
import com.common.chess.ChessBoard
import com.common.chess.ChessPiece
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ChessRepository(private val chessDao: ChessDao) {

    fun getAllChessBoards() = chessDao.getAllChessBoards()

    suspend fun getLatestChessBoard() = chessDao.getLatestChessBoard()

    suspend fun getBoardCount(): Int {
        return chessDao.getBoardCount()
    }

    fun getChessBoardById(boardId: Int): ChessBoard {
        return chessDao.getChessBoardById(boardId)
    }

    suspend fun update(chessBoard: ChessBoard) {
        chessDao.update(chessBoard)
    }

    suspend fun getBoardCountByStatus(status: ChessBoardStatus): Int {
        return chessDao.getBoardCountByStatus(status)
    }

    suspend fun getBoardsByStatus(status: ChessBoardStatus): List<ChessBoard> {
        return chessDao.getBoardsByStatus(status)
    }

    fun getBoardsByStatusLiveData(status: ChessBoardStatus): LiveData<List<ChessBoard>> {
        return chessDao.getBoardsByStatusLiveData(status)
    }

//    suspend fun insert(chessBoard: ChessBoard) {
//        chessDao.insert(chessBoard)
//    }

    suspend fun insert(chessBoard: ChessBoard) {
        val json = Gson().toJson(chessBoard) // Convert chess board to JSON
        val chessGame = ChessBoard(status = ChessBoardStatus.NEW, boardStateJson = json)
        withContext(Dispatchers.IO) {
            chessDao.insert(chessGame)
        }
        Log.d("ChessRepository", "ChessBoard added: $chessBoard")
    }

//    suspend fun getSavedGame(): List<List<ChessPiece>>? {
//        return withContext(Dispatchers.IO) {
//            chessDao.getLatestGame()?.let {
//                Gson().fromJson(it.gameStateJson, Array<Array<ChessPiece>>::class.java).map { it.toList() }
//            }
//        }
//    }

    suspend fun deleteAllChessBoards() {
        chessDao.deleteAllChessBoards()
    }

    suspend fun deleteChessBoard(chessBoard: ChessBoard) {
        chessDao.delete(chessBoard)
    }

    suspend fun deleteChessBoardById(boardId: Int) {
        chessDao.deleteChessBoardById(boardId)
    }

//    suspend fun addNote(chessData: ChessData) {
//        chessDao.insert(chessData)
//    }
//
//    suspend fun removeNote(chessData: ChessData) {
//        chessDao.delete(chessData)
//    }
//
//    suspend fun removeNoteById(noteId: Int) {
//        chessDao.deleteNoteById(noteId)
//    }
//
//    suspend fun update(note: ChessData) {
//        chessDao.update(note)
//    }
//
//    suspend fun removeAllNotes() {
//        chessDao.removeAllNotes()
//    }
//
//    fun getAllNotes(): LiveData<List<ChessData>> {
//        return chessDao.getAllNotes()
//    }
//
//    fun getPieceById(noteId: Int): LiveData<ChessData> {
//        return chessDao.getNoteById(noteId)
//    }
//
//    // Function to get notes count as an Int
//    suspend fun getPieceCount(): Int {
//        return chessDao.getNotesCount()
//    }
}