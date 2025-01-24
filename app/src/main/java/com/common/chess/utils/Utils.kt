package com.common.chess.utils

import android.content.Context
import android.os.VibrationEffect
import android.view.View
import com.common.chess.Bishop
import com.common.chess.ChessBloc
import com.common.chess.ChessPiece
import android.os.Build
import com.common.chess.King
import com.common.chess.Knight
import com.common.chess.Pawn
import android.os.Vibrator
import com.common.chess.Queen
import com.common.chess.R
import com.common.chess.Rook

object Utils {

    fun getInitialChessBoard(): List<ChessBloc> {
        val chessBlocs = getChessBlocs() // Get the blocks first
        val chessPieces = getChessPieces() // Get the pieces

        // Place pieces on the chess blocks
        chessPieces.forEach { piece ->
            // Place the piece in the corresponding block
            chessBlocs[piece.position].piece = piece
        }

        return chessBlocs
    }

    fun getChessBlocs(): List<ChessBloc> {
        val chessBlocs = mutableListOf<ChessBloc>()
        for (i in 0 until 64) {
            val row = i / 8
            val column = i % 8
            val color = (row + column) % 2 == 0
            chessBlocs.add(ChessBloc(position = i, isWhite = color))
        }
        return chessBlocs
    }

    fun getChessPieces(): List<ChessPiece> {
        val chessPieces = mutableListOf<ChessPiece>()

        // Define positions for white and black pieces
        val whitePawnPositions = (48..55).toList()
        val blackPawnPositions = (8..15).toList()
        val whiteBackRow = listOf(56, 57, 58, 59, 60, 61, 62, 63)
        val blackBackRow = listOf(0, 1, 2, 3, 4, 5, 6, 7)

        // Add pawns
        whitePawnPositions.forEach { chessPieces.add(Pawn(isWhite = true, position = it)) }
        blackPawnPositions.forEach { chessPieces.add(Pawn(isWhite = false, position = it)) }

        // Add back row pieces
        val backRowFactories = listOf<(Boolean, Int) -> ChessPiece>(
            { isWhite, position -> Rook(isWhite, position) },
            { isWhite, position -> Knight(isWhite, position) },
            { isWhite, position -> Bishop(isWhite, position) },
            { isWhite, position -> Queen(isWhite, position) },
            { isWhite, position -> King(isWhite, position) },
            { isWhite, position -> Bishop(isWhite, position) },
            { isWhite, position -> Knight(isWhite, position) },
            { isWhite, position -> Rook(isWhite, position) }
        )

        whiteBackRow.forEachIndexed { index, pos ->
            chessPieces.add(backRowFactories[index](true, pos))
        }
        blackBackRow.forEachIndexed { index, pos ->
            chessPieces.add(backRowFactories[index](false, pos))
        }

        return chessPieces
    }

    fun getChessPieceImageResourceId(piece: ChessPiece?): Int {
        if (piece == null) {
            return 0
        }

        val colorPrefix = if (piece.isWhite) "white_" else "black_"

        val pieceName = when (piece) {
            is Rook -> "rook"
            is Knight -> "knight"
            is Bishop -> "bishop"
            is Queen -> "queen"
            is King -> "king"
            else -> "pawn"
        }
        // Construct the full resource name
        val resourceName = colorPrefix + pieceName

        // Get the resource ID from the generated name
        return getResourceId(resourceName)
    }

    // Helper method to fetch the resource ID
    private fun getResourceId(resourceName: String): Int {
        return try {
            val resourceId = R.drawable::class.java.getField(resourceName).getInt(null)
            resourceId
        } catch (e: Exception) {
            // Handle case where resource is not found
            e.printStackTrace()
            0 // Return 0 if the resource is not found
        }
    }

    fun getChessBlocBackground(piece: ChessBloc?): Int {
        if (piece == null) {
            return R.drawable.ic_chess_bloc_cream
        }

        return if (piece.isSelected) {
            if (piece.isWhite) {
                R.drawable.ic_chess_bloc_cream_selected
            } else {
                R.drawable.ic_chess_bloc_brown_selected
            }
        } else {
            if (piece.isWhite) {
                R.drawable.ic_chess_bloc_cream
            } else {
                R.drawable.ic_chess_bloc_brown
            }
        }

    }

    // Helper method to vibrate the device
    fun vibrateDevice(context: Context, duration: Long) {
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // For Android Oreo and above
            val vibrationEffect =
                VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE)
            vibrator.vibrate(vibrationEffect)
        } else {
            // For Android Nougat and below
            vibrator.vibrate(duration)
        }
    }

    fun vibrateDeviceLowFrequency(context: Context, duration: Long, amplitude: Int) {
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Define a vibration pattern with lower amplitude
            val vibrationEffect = VibrationEffect.createWaveform(
                longArrayOf(0, duration, duration), // Pattern: delay, vibrate, delay
                intArrayOf(0, amplitude, 0),       // Amplitude: 0 (off), amplitude, 0 (off)
                -1 // Repeat -1 means no repetition
            )
            vibrator.vibrate(vibrationEffect)
        } else {
            // For Android Nougat and below, low-frequency vibration is not supported
            vibrator.vibrate(duration)
        }
    }

}


fun View.setSafeOnClickListener(defaultInterval: Int = 1000, onSafeClick: (View) -> Unit) {
    val safeClickListener = SafeClickListener(defaultInterval = defaultInterval) {
        onSafeClick(it)
    }
    setOnClickListener(safeClickListener)
}
