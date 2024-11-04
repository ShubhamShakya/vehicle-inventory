package com.common.chess

data class ChessBloc(val position: Int, val isWhite: Boolean, var piece: ChessPiece? = null, var isSelected: Boolean = false, var isPossibleMove : Boolean = false) {
    fun updateChessPiece(tempPiece: ChessPiece?) {
        tempPiece?.position = position
        piece = tempPiece
        isSelected = false
    }

}
