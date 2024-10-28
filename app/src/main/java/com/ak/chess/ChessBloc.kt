package com.ak.chess

data class ChessBloc(val position: Int, val isWhite: Boolean, var piece: ChessPiece? = null, var isSelected: Boolean = false) {

}
