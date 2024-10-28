package com.ak.chess

data class ChessPiece(val type: ChessPieceType, val isWhite: Boolean, val position: Int)

enum class ChessPieceType(val value: Int) {
    PAWN(1),
    ROOK(2),
    KNIGHT(3),
    BISHOP(4),
    QUEEN(5),
    KING(6)
}
