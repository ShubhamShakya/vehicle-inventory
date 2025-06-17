package com.common.chess.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.common.chess.ChessBoard
import kotlinx.coroutines.flow.Flow

@Dao
interface ChessDao {

    @Query("SELECT * FROM chess_board WHERE id = :boardId")
    fun getChessBoardById(boardId: Int): ChessBoard

    @Query("SELECT * FROM chess_board WHERE id = :boardId")
    fun getChessBoardByIdLiveData(boardId: Int): LiveData<ChessBoard>

    @Update
    suspend fun update(chessBoard: ChessBoard)

//    @Query("SELECT * FROM chess_board ORDER BY timestamp DESC")
//    fun getAllChessBoards(): Flow<List<ChessBoard>>
//
//    @Query("SELECT * FROM chess_board ORDER BY timestamp DESC LIMIT 1")
//    suspend fun getLatestChessBoard(): ChessBoard?

    /***
     * check if we have new board then load new board on new game instead of creating new game
     */
//    @Query("SELECT COUNT(*) FROM chess_board WHERE status = \"new\"")
//    suspend fun getNewBoardCount(): Int
//
//    @Query("SELECT * FROM chess_board WHERE status = \"new\"")
//    suspend fun getNewBoard(): ChessBoard
//
//    @Query("SELECT * FROM chess_board WHERE status = \"completed\"")
//    suspend fun getCompletedBoards(): LiveData<ChessBoard>
//
//    @Query("SELECT * FROM chess_board WHERE status = \"in-progress\"")
//    suspend fun getInProgressBoards(): LiveData<ChessBoard>
//
//    @Query("SELECT COUNT(*) FROM chess_board WHERE status = \"completed\"")
//    suspend fun getCompletedBoardCount(): Int

//    @Query("SELECT * FROM chess_board WHERE id = :boardId")
//    fun getChessBoardById(boardId: Int): ChessBoard

//    @Query("SELECT * FROM chess_board WHERE id = :boardId")
//    fun getChessBoardByIdLiveData(boardId: Int): LiveData<ChessBoard>

    @Query("SELECT COUNT(*) FROM chess_board")
    suspend fun getBoardCount(): Int

    @Query("SELECT * FROM chess_board WHERE status = :status")
    suspend fun getBoardsByStatus(status: ChessBoardStatus): List<ChessBoard>

    @Query("SELECT COUNT(*) FROM chess_board WHERE status = :status")
    suspend fun getBoardCountByStatus(status: ChessBoardStatus): Int

    @Query("SELECT * FROM chess_board WHERE status = :status")
    fun getBoardsByStatusLiveData(status: ChessBoardStatus): LiveData<List<ChessBoard>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(chessBoard: ChessBoard)

    @Delete
    suspend fun delete(chessBoard: ChessBoard)

    @Query("DELETE FROM chess_board")
    suspend fun deleteAllChessBoards()

    @Query("DELETE FROM chess_board WHERE id = :boardID")
    suspend fun deleteChessBoardById(boardID: Int)

    //    @Query("SELECT COUNT(*) FROM notes")
//    suspend fun getNotesCount(): Int
//
//    @Query("SELECT * FROM notes")
//    fun getAllNotes(): LiveData<List<ChessData>>
//
//    @Query("SELECT * FROM notes WHERE id = :noteId")
//    fun getNoteById(noteId: Int): LiveData<ChessData>
//
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insert(chessData: ChessData)
//
//    @Update
//    suspend fun update(chessData: ChessData)
//
//    @Delete
//    suspend fun delete(chessData: ChessData)
//
//    @Query("DELETE FROM notes")
//    suspend fun removeAllNotes()
//
//    @Query("DELETE FROM notes WHERE id = :noteId")
//    suspend fun deleteNoteById(noteId: Int)
}

enum class ChessBoardStatus {
    NEW,
    IN_PROGRESS,
    COMPLETED
}
