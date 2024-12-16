package com.common.chess.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ChessDao {

    @Query("SELECT COUNT(*) FROM notes")
    suspend fun getNotesCount(): Int

    @Query("SELECT * FROM notes")
    fun getAllNotes(): LiveData<List<ChessData>>

    @Query("SELECT * FROM notes WHERE id = :noteId")
    fun getNoteById(noteId: Int): LiveData<ChessData>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(chessData: ChessData)

    @Update
    suspend fun update(chessData: ChessData)

    @Delete
    suspend fun delete(chessData: ChessData)

    @Query("DELETE FROM notes")
    suspend fun removeAllNotes()

    @Query("DELETE FROM notes WHERE id = :noteId")
    suspend fun deleteNoteById(noteId: Int)
}