package com.common.chess

import kotlin.math.abs

abstract class ChessPiece(val isWhite: Boolean, var position: Int) {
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

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // Define directions for Rook movement: vertical and horizontal
        val directions = listOf(-8, 8, -1, 1) // Up, down, left, right

        for (direction in directions) {
            var currentPosition = position

            while (true) {
                currentPosition += direction

                // Check if the new position is within board boundaries and in the correct direction
                if (currentPosition !in 0..63 || !isMoveInSameDirection(
                        position,
                        currentPosition,
                        direction
                    )
                ) {
                    break
                }

                val targetBloc = chessBoard.getOrNull(currentPosition) ?: break

                // If there's a piece in the target bloc
                if (targetBloc.piece != null) {
                    if (targetBloc.piece?.isWhite != isWhite) {
                        possibleMoves.add(targetBloc) // Capture opponent piece
                    }
                    break // Stop moving further in this direction
                }

                // Add empty bloc to possible moves
                possibleMoves.add(targetBloc)
            }
        }
        return possibleMoves
    }

    // Helper function to validate moves in the same row or column
    private fun isMoveInSameDirection(fromPosition: Int, toPosition: Int, direction: Int): Boolean {
        val fromRow = fromPosition / 8
        val fromCol = fromPosition % 8
        val toRow = toPosition / 8
        val toCol = toPosition % 8

        return when (direction) {
            -8, 8 -> fromCol == toCol // Vertical move (same column)
            -1, 1 -> fromRow == toRow // Horizontal move (same row)
            else -> false
        }
    }
}

class Knight(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {

    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {
        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // Define all eight possible L-shaped moves
        val moves = listOf(-17, -15, -10, -6, 6, 10, 15, 17)

        for (move in moves) {
            val newPosition = position + move

            // Check if the new position is within bounds and maintains the "L" shape
            if (newPosition in 0..63 && isLMoveValid(position, newPosition)) {
                val targetBloc = chessBoard.getOrNull(newPosition) ?: continue

                // Check if the target position is either empty or occupied by an opponent piece
                if (targetBloc.piece == null || targetBloc.piece?.isWhite != isWhite) {
                    possibleMoves.add(targetBloc)
                }
            }
        }
        return possibleMoves
    }

    // Helper function to validate L-shape moves (to prevent wrapping across rows)
    private fun isLMoveValid(fromPosition: Int, toPosition: Int): Boolean {
        val fromRow = fromPosition / 8
        val fromCol = fromPosition % 8
        val toRow = toPosition / 8
        val toCol = toPosition % 8

        // Validates that the move is an "L" shape (two squares in one direction and one in the other)
        val rowDiff = abs(toRow - fromRow)
        val colDiff = abs(toCol - fromCol)
        return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2)
    }
}

class Bishop(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // Define all diagonal directions for the Bishop
        val directions = listOf(-9, -7, 7, 9) // Top-left, top-right, bottom-left, bottom-right

        for (direction in directions) {
            var currentPosition = position

            while (true) {
                currentPosition += direction

                // Check if the new position is within board boundaries and maintains diagonal movement
                if (currentPosition !in 0..63 || !isMoveInSameDirection(position, currentPosition, direction)) {
                    break
                }

                val targetBloc = chessBoard.getOrNull(currentPosition) ?: break

                // Stop if there's a piece in the target bloc
                if (targetBloc.piece != null) {
                    if (targetBloc.piece?.isWhite != isWhite) {
                        possibleMoves.add(targetBloc) // Capture opponent piece
                    }
                    break // Stop moving further in this direction
                }

                // Add empty bloc to possible moves
                possibleMoves.add(targetBloc)
            }
        }
        return possibleMoves
    }

    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {
        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    // Helper function to validate diagonal moves in the same direction without wrapping
    private fun isMoveInSameDirection(fromPosition: Int, toPosition: Int, direction: Int): Boolean {
        val fromRow = fromPosition / 8
        val fromCol = fromPosition % 8
        val toRow = toPosition / 8
        val toCol = toPosition % 8

        // Checks for diagonal movement: row and column differences must be equal
        return when (direction) {
            -9, 9 -> Math.abs(toRow - fromRow) == Math.abs(toCol - fromCol) // Left diagonal
            -7, 7 -> Math.abs(toRow - fromRow) == Math.abs(toCol - fromCol) // Right diagonal
            else -> false
        }
    }

}

class Queen(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {

    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {
        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // Define all possible directions for the Queen (combining Rook and Bishop directions)
        val directions = listOf(-8, 8, -1, 1, -9, -7, 7, 9)

        for (direction in directions) {
            var currentPosition = position

            while (true) {
                currentPosition += direction

                // Check if the new position is within board boundaries
                if (currentPosition !in 0..63 || !isMoveInSameDirection(
                        position,
                        currentPosition,
                        direction
                    )
                ) {
                    break
                }

                val targetBloc = chessBoard.getOrNull(currentPosition) ?: break

                // If there's a piece in the target bloc
                if (targetBloc.piece != null) {
                    if (targetBloc.piece?.isWhite != isWhite) {
                        possibleMoves.add(targetBloc) // Capture opponent piece
                    }
                    break // Stop moving further in this direction
                }

                // Add empty bloc to possible moves
                possibleMoves.add(targetBloc)
            }
        }
        return possibleMoves
    }

    // Helper function to check if the move stays in the correct direction
    private fun isMoveInSameDirection(fromPosition: Int, toPosition: Int, direction: Int): Boolean {
        val fromRow = fromPosition / 8
        val fromCol = fromPosition % 8
        val toRow = toPosition / 8
        val toCol = toPosition % 8

        return when (direction) {
            -8, 8 -> fromCol == toCol // Vertical moves
            -1, 1 -> fromRow == toRow // Horizontal moves
            -9, 9 -> abs(toRow - fromRow) == abs(toCol - fromCol) // Left diagonal
            -7, 7 -> abs(toRow - fromRow) == abs(toCol - fromCol) // Right diagonal
            else -> false
        }
    }
}

class King(isWhite: Boolean, position: Int) : ChessPiece(isWhite, position) {

    override fun canMove(possibleBlocMoves: List<ChessBloc>, toMoveLocation: Int): Boolean {
        return possibleBlocMoves.any { it.position == toMoveLocation }
    }

    override fun getPossibleMoves(chessBoard: List<ChessBloc>): List<ChessBloc> {
        val possibleMoves = mutableListOf<ChessBloc>()

        // Define all one-square moves in every direction
        val moves = listOf(-8, 8, -1, 1, -9, -7, 7, 9)

        for (move in moves) {
            val newPosition = position + move

            // Check if the new position is within board boundaries and in the correct direction
            if (newPosition in 0..63 && isMoveInSameDirection(position, newPosition, move)) {
                val targetBloc = chessBoard.getOrNull(newPosition) ?: continue

                // Add move if the target square is empty or occupied by an opponent piece
                if (targetBloc.piece == null || targetBloc.piece?.isWhite != isWhite) {
                    possibleMoves.add(targetBloc)
                }
            }
        }
        return possibleMoves
    }

    // Helper function to validate that move stays in correct direction and doesn't wrap
    private fun isMoveInSameDirection(fromPosition: Int, toPosition: Int, direction: Int): Boolean {
        val fromRow = fromPosition / 8
        val fromCol = fromPosition % 8
        val toRow = toPosition / 8
        val toCol = toPosition % 8

        return when (direction) {
            -8, 8 -> fromCol == toCol // Vertical move
            -1, 1 -> fromRow == toRow // Horizontal move
            -9, 9 -> abs(toRow - fromRow) == abs(toCol - fromCol) // Left diagonal
            -7, 7 -> abs(toRow - fromRow) == abs(toCol - fromCol) // Right diagonal
            else -> false
        }
    }
}
