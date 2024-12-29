package com.common.chess.roomdb

import androidx.lifecycle.LiveData
import com.common.chess.ChessBoard

class ChessRepository(private val chessDao: ChessDao) {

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

    suspend fun insert(chessBoard: ChessBoard) {
        chessDao.insert(chessBoard)

    }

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