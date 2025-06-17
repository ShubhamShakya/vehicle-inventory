package com.common.chess

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.common.chess.roomdb.ChessBoardStatus
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Calendar

data class ChessBloc(
    val position: Int,
    val isWhite: Boolean,
    var piece: ChessPiece? = null,
    var isSelected: Boolean = false,
    var isPossibleMove: Boolean = false
) {
    fun updateChessPiece(tempPiece: ChessPiece?) {
        tempPiece?.position = position
        piece = tempPiece
        isSelected = false
    }

}

//@Entity(tableName = "chess_board")
//data class ChessBoard(val chessBlocs: List<ChessBloc> = getInitialChessBoard()) {
//    @PrimaryKey(autoGenerate = true)
//    private val id: Int = 0
//    private val status: ChessBoardStatus = ChessBoardStatus.NEW
//    private val timestamp: Long = Calendar.getInstance().timeInMillis
//}

@Entity(tableName = "chess_board")
data class ChessBoard(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val status: ChessBoardStatus = ChessBoardStatus.NEW,
    val timestamp: Long = Calendar.getInstance().timeInMillis,
    val boardStateJson: String
) {
    companion object {
        fun fromChessBlocs(chessBlocs: List<ChessBloc>): ChessBoard {
            val gson = Gson()
            return ChessBoard(
                boardStateJson = gson.toJson(chessBlocs)
            )
        }

        fun toChessBlocs(json: String): List<ChessBloc> {
            val gson = Gson()
            val type = object : TypeToken<List<ChessBloc>>() {}.type
            return gson.fromJson(json, type)
        }
    }
}