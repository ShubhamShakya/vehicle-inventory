package com.common.chess

abstract class ChessPiece(val isWhite: Boolean, val position: Int) {
    abstract fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean
    abstract fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>?
}

class Pawn(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // White moves up (decreases position), Black moves down (increases position)
        val direction = if (isWhite) -8 else 8

        // Move one square forward
        val oneStepPosition = position + direction
        chessBoard.getOrNull(oneStepPosition)?.let { bloc ->
            if (bloc.piece == null) { // Check if the bloc is empty
                possibleMoves.add(bloc)
            }
        }

        // Move two squares forward if in starting position
        val startingRow = if (isWhite) 6 else 1
        if (position / 8 == startingRow) {
            val twoStepPosition = position + 2 * direction
            chessBoard.getOrNull(oneStepPosition)?.let { oneStepBloc ->
                chessBoard.getOrNull(twoStepPosition)?.let { twoStepBloc ->
                    if (oneStepBloc.piece == null && twoStepBloc.piece == null) {
                        possibleMoves.add(twoStepBloc)
                    }
                }
            }
        }

        // Capture moves
        val captureOffsets = listOf(direction - 1, direction + 1) // Diagonal moves
        captureOffsets.forEach { offset ->
            val capturePosition = position + offset
            chessBoard.getOrNull(capturePosition)?.let { captureBloc ->
                if (captureBloc.piece != null && captureBloc.piece?.isWhite != isWhite) { // Enemy piece present
                    possibleMoves.add(captureBloc)
                }
            }
        }

        return possibleMoves
    }
}

class Rook(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>? {
        return chessBoard
    }
}

class Knight(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>? {
        return chessBoard
    }
}

class Bishop(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>? {
        return chessBoard
    }
}

class Queen(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>? {
        return chessBoard
    }
}

class King(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {
    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {

        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc>? {
        return chessBoard
    }
}
