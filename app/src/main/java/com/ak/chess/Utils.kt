package com.ak.chess

import android.content.Context
import android.view.View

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
        whitePawnPositions.forEach {
            chessPieces.add(
                ChessPiece(
                    ChessPieceType.PAWN,
                    isWhite = true,
                    position = it
                )
            )
        }
        blackPawnPositions.forEach {
            chessPieces.add(
                ChessPiece(
                    ChessPieceType.PAWN,
                    isWhite = false,
                    position = it
                )
            )
        }

        // Add back row pieces
        val backRowTypes = listOf(
            ChessPieceType.ROOK,
            ChessPieceType.KNIGHT,
            ChessPieceType.BISHOP,
            ChessPieceType.QUEEN,
            ChessPieceType.KING,
            ChessPieceType.BISHOP,
            ChessPieceType.KNIGHT,
            ChessPieceType.ROOK
        )
        whiteBackRow.forEachIndexed { index, pos ->
            chessPieces.add(ChessPiece(type = backRowTypes[index], isWhite = true, position = pos))
        }
        blackBackRow.forEachIndexed { index, pos ->
            chessPieces.add(ChessPiece(type = backRowTypes[index], isWhite = false, position = pos))
        }

        return chessPieces
    }

    fun getChessPieceImageResourceId(piece: ChessPiece?): Int {
        if (piece == null) {
            return 0
        }

        val colorPrefix = if (piece.isWhite) "white_" else "black_"
        val pieceName = when (piece.type) {
            ChessPieceType.PAWN -> "pawn"
            ChessPieceType.ROOK -> "rook"
            ChessPieceType.KNIGHT -> "knight"
            ChessPieceType.BISHOP -> "bishop"
            ChessPieceType.QUEEN -> "queen"
            ChessPieceType.KING -> "king"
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
}


fun View.setSafeOnClickListener(defaultInterval: Int = 1000, onSafeClick: (View) -> Unit) {
    val safeClickListener = SafeClickListener(defaultInterval = defaultInterval) {
        onSafeClick(it)
    }
    setOnClickListener(safeClickListener)
}
