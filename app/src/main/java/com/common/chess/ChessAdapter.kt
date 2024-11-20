package com.common.chess

import android.annotation.SuppressLint
import android.graphics.Rect
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.Utils.getChessBlocBackground
import com.common.chess.databinding.LayoutChessBlocBinding

@SuppressLint("NotifyDataSetChanged")
class ChessAdapter(
    private val activity: ChessBoarActivity,
    private val chessBlocs: List<ChessBloc> = emptyList()
) :
    RecyclerView.Adapter<ChessAdapter.ChessBlockViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChessBlockViewHolder {
        val binding =
            LayoutChessBlocBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChessBlockViewHolder(binding, activity, this)
    }

    override fun getItemCount(): Int {
        return chessBlocs.size
    }

    override fun onBindViewHolder(holder: ChessBlockViewHolder, position: Int) {
        holder.bind(chessBlocs[position])
    }

    class ChessBlockViewHolder(
        private val binding: LayoutChessBlocBinding,
        private val activity: ChessBoarActivity,
        private val chessAdapter: ChessAdapter
    ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(chessBloc: ChessBloc) {

            binding.chessBloc.setBackgroundResource(getChessBlocBackground(chessBloc))
            binding.ivCheckPiece.setImageResource(Utils.getChessPieceImageResourceId(chessBloc.piece))
            binding.ivCircle.visibility = if (chessBloc.isPossibleMove) View.VISIBLE else View.GONE

            binding.chessBloc.setSafeOnClickListener {
                handleChessBlocClick(chessBloc)
            }
        }

        private fun handleChessBlocClick(chessBloc: ChessBloc) {

            val prevSelectedChessBloc = chessAdapter.chessBlocs.find { it.isSelected }

            // Check for checkmate condition
            if (activity.isWhiteCheckMate) {
                activity.showError("Cannot make a move, your opponent check!")
                return
            }

            // Check for checkmate condition
            if (activity.isBlackCheckMate) {
                activity.showError("Cannot make a move, you are in checkmate!")
                return
            }

//            if (activity.isCheck && chessBloc.piece !is King) {
//                activity.showError("Cannot make a move, your opponent checkmate!")
//                return
//            }

            if (activity.isBlackCheck && chessBloc.piece !is King) {
                activity.showError("Cannot make a move, you are in check!")
                return
            }

            // Check if the king is in check
//            if (activity.isCheck && chessBloc.piece !is King) {
//                // Optionally inform the player that they're in check
//                // Unable to move king or make a move at this point
//
//                activity.showError("You are in check! You must make a valid move to get out of check.")
//                return
//            }

            if (prevSelectedChessBloc == null) {
                // Select a piece
                if (chessBloc.piece != null && activity.isWhiteTurn == chessBloc.piece?.isWhite) {
                    chessBloc.isSelected = !chessBloc.isSelected
                    showPossibleMoves(chessBloc)
                    chessAdapter.notifyDataSetChanged()
                }
                return
            }

            if (prevSelectedChessBloc.piece != null) {
                if (prevSelectedChessBloc.position != chessBloc.position) {

                    if (prevSelectedChessBloc.piece?.isWhite == chessBloc.piece?.isWhite){

                        prevSelectedChessBloc.isSelected = false
                        chessBloc.isSelected = true

                    } else {
                        processMove(prevSelectedChessBloc, chessBloc)
                        clearPossibleMoves()
                    }

                } else {
                    // Deselect if the same bloc is clicked
                    chessBloc.isSelected = !chessBloc.isSelected
                    clearPossibleMoves()
                    handleChessBlocClick(chessBloc)
                }
                chessAdapter.notifyDataSetChanged()
            }
        }


        private fun showPossibleMoves(selectedBloc: ChessBloc) {
            clearPossibleMoves()
            val possibleMoves =
                selectedBloc.piece?.getPossibleMoves(chessAdapter.chessBlocs) ?: return
            possibleMoves.forEach { it.isPossibleMove = true }

            // if possible moves contains isWhite = false , show red circle
        }

        private fun clearPossibleMoves() {
            chessAdapter.chessBlocs.forEach { it.isPossibleMove = false }
        }

        private fun processMove(prevSelectedChessBloc: ChessBloc, targetChessBloc: ChessBloc) {
            val possibleBlocMoves =
                prevSelectedChessBloc.piece?.getPossibleMoves(chessAdapter.chessBlocs)
            if (possibleBlocMoves?.isNotEmpty() == true) {
                val canMove = prevSelectedChessBloc.piece?.canMove(
                    possibleBlocMoves,
                    targetChessBloc.position
                ) ?: false

                if (!canMove) {
                    if (targetChessBloc.piece?.isWhite == prevSelectedChessBloc.piece?.isWhite) {
                        // problem
                        prevSelectedChessBloc.isSelected = !prevSelectedChessBloc.isSelected
                        targetChessBloc.isSelected = true
                        clearPossibleMoves()
                        handleChessBlocClick(targetChessBloc)
                        return

                        activity.showError("Invalid move: You cannot move to that position. It is your own piece")
//                        else if (isKingInCheck(chessAdapter.chessBlocs, findKing(chessAdapter.chessBlocs, activity.isWhiteTurn))) {
//                            activity.showError("Invalid move: You cannot move there as it puts you in check.")
//                        }
                    } else {
                        if (prevSelectedChessBloc.piece is King) {
                            activity.showError("Invalid move: You cannot move there as it puts you in check.")
                        }
                        activity.showError("Invalid move: You cannot move to that position.")
                    }
                    prevSelectedChessBloc.isSelected = false
                    targetChessBloc.isSelected = false
                } else {
                    val prevSelectedChessBlocChessPiece = prevSelectedChessBloc.piece
                    val targetChessBlocChessPiece = targetChessBloc.piece

                    // Move the piece
                    targetChessBloc.updateChessPiece(prevSelectedChessBlocChessPiece)
                    prevSelectedChessBloc.updateChessPiece(null)

                    // Find the King of the current player
                    val whitePlayerKing = findKing(chessAdapter.chessBlocs, true)
                    val blackPlayerKing = findKing(chessAdapter.chessBlocs, false)

                    val currentKing = if (activity.isWhiteTurn){whitePlayerKing}else {blackPlayerKing}

                    if (currentKing != null) {
                        // Check if the current player's King is in check after the move
                        if (isKingInCheck(chessAdapter.chessBlocs, currentKing)) {
                            // Undo the move
                            prevSelectedChessBloc.updateChessPiece(
                                prevSelectedChessBlocChessPiece
                            )
                            targetChessBloc.updateChessPiece(targetChessBlocChessPiece)
                            activity.showError("Invalid move: You cannot move there as it puts you in check.")
                            return
                        }
                    }

                    // Find the opponent's King
                    if (blackPlayerKing != null) {
                        // Check if the opponent's King is in check after the move
                        if (isKingInCheck(chessAdapter.chessBlocs, blackPlayerKing)) {
                            // Check if the opponent's King is in checkmate
                            if (isCheckmate(chessAdapter.chessBlocs, blackPlayerKing)) {
                                activity.showError("Checkmate! You win!")
                                // Handle game over logic here (e.g., reset the game or show a win dialog)
                            } else {
                                activity.showError("The opponent's King is in check!")
                            }
                        }
                    }

                    // Update the check and checkmate flags for both players
                    updateCheckAndCheckmateFlags(whitePlayerKing!!, false)
                    updateCheckAndCheckmateFlags(blackPlayerKing!!, true)

                    // Switch turns only if the move is valid
                    activity.isWhiteTurn = !activity.isWhiteTurn
                }
            } else {
                prevSelectedChessBloc.isSelected = false
                targetChessBloc.isSelected = false
                activity.showError("Invalid move: You cannot move to that position.")
            }
        }

        private fun updateCheckAndCheckmateFlags(king: King, isOpponent: Boolean) {
            if (!isOpponent) {
                activity.isWhiteCheck = isKingInCheck(chessAdapter.chessBlocs, king)
                activity.isWhiteCheckMate = isCheckmate(chessAdapter.chessBlocs, king)

                // Optionally inform the player if the King is in check or checkmate
                if (activity.isWhiteCheck) {
                    activity.showError("King is in check!")
                }
                if (activity.isWhiteCheckMate) {
                    activity.showError("Checkmate! Game over.")
                    // Handle game over logic here
                }
            } else {
                activity.isBlackCheck = isKingInCheck(chessAdapter.chessBlocs, king)
                activity.isBlackCheckMate = isCheckmate(chessAdapter.chessBlocs, king)

                // Optionally inform the player if the King is in check or checkmate
                if (activity.isBlackCheck) {
                    activity.showError("King is in check!")
                }
                if (activity.isBlackCheckMate) {
                    activity.showError("Checkmate! Game over.")
                    // Handle game over logic here
                }
            }
        }

        private fun isKingInCheck(chessBoard: List<ChessBloc>, king: King): Boolean {
            for (bloc in chessBoard) {
                val piece = bloc.piece ?: continue
                if (piece.isWhite != king.isWhite) { // Check only opponent pieces
                    val possibleMoves = piece.getPossibleMoves(chessBoard)
                    if (possibleMoves?.any { it.position == king.position } == true) {
                        return true // The king is in check
                    }
                }
            }
            return false // The king is not in check
        }

        private fun isCheckmate(chessBoard: List<ChessBloc>, king: King): Boolean {
            if (!isKingInCheck(
                    chessBoard,
                    king
                )
            ) return false // Not in check, so cannot be checkmate

            // Check all possible moves for the King to see if there's a valid escape
            val possibleKingMoves = king.getPossibleMoves(chessBoard)
            for (move in possibleKingMoves) {
                // Temporarily move the king
                val originalPosition = king.position
                king.position = move.position

                // Check if moving to that position puts the king in check
                if (!isKingInCheck(chessBoard, king)) {
                    king.position = originalPosition // Restore original position
                    return false // King has a legal move, not checkmate
                }

                // Restore original position after checking
                king.position = originalPosition
            }

            // No legal moves available, so it's checkmate
            return true
        }

        private fun findKing(chessBoard: List<ChessBloc>, isWhite: Boolean): King? {
            for (bloc in chessBoard) {
                val piece = bloc.piece ?: continue // Skip empty blocks
                if (piece is King && piece.isWhite == isWhite) {
                    return piece // Return the King piece if it matches the color
                }
            }
            return null // Return null if no King was found
        }


    }

}

class EqualHeightItemDecoration(private val rows: Int) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val itemHeight = parent.height / rows
        view.layoutParams.height = itemHeight
    }
}