package com.common.chess.roomdb

import androidx.lifecycle.LiveData

class ChessRepository(private val chessDao: ChessDao) {

    suspend fun addNote(chessData: ChessData) {
        chessDao.insert(chessData)
    }

    suspend fun removeNote(chessData: ChessData) {
        chessDao.delete(chessData)
    }

    suspend fun removeNoteById(noteId: Int) {
        chessDao.deleteNoteById(noteId)
    }

    suspend fun update(note: ChessData) {
        chessDao.update(note)
    }

    suspend fun removeAllNotes() {
        chessDao.removeAllNotes()
    }

    fun getAllNotes(): LiveData<List<ChessData>> {
        return chessDao.getAllNotes()
    }

    fun getPieceById(noteId: Int): LiveData<ChessData> {
        return chessDao.getNoteById(noteId)
    }

    // Function to get notes count as an Int
    suspend fun getPieceCount(): Int {
        return chessDao.getNotesCount()
    }
}
