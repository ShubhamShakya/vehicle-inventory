package com.common.chess

import android.graphics.Rect
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.common.chess.Utils.getChessBlocBackground
import com.common.chess.databinding.LayoutChessBlocBinding

class ChessAdapter(
    val activity: ChessBoarActivity,
    private val chessBlocs: List<ChessBloc> = emptyList()
) :
    RecyclerView.Adapter<ChessAdapter.ChessBlockViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChessBlockViewHolder {
        val binding =
            LayoutChessBlocBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChessBlockViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return chessBlocs.size
    }

    override fun onBindViewHolder(holder: ChessBlockViewHolder, position: Int) {
        holder.bind(chessBlocs[position], this, activity)
    }

    class ChessBlockViewHolder(val binding: LayoutChessBlocBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(chessBloc: ChessBloc, chessAdapter: ChessAdapter, activity: ChessBoarActivity) {

            binding.chessBloc.setBackgroundResource(getChessBlocBackground(chessBloc))
            binding.ivCheckPiece.setImageResource(Utils.getChessPieceImageResourceId(chessBloc.piece))

            binding.chessBloc.setSafeOnClickListener {
                val prevSlctdChessBloc = chessAdapter.chessBlocs.find { it.isSelected }
                if (prevSlctdChessBloc == null) {

                    if (chessBloc.piece != null) {
                        if (activity.isWhiteTurn == chessBloc.piece?.isWhite) {
                            chessBloc.isSelected = !chessBloc.isSelected
//                        chessAdapter.notifyItemChanged(chessBloc.position)
                            chessAdapter.notifyDataSetChanged()
                        }
                    }
                    return@setSafeOnClickListener
                }

                if (prevSlctdChessBloc.piece != null) {
                    if (prevSlctdChessBloc.position != chessBloc.position) {

                        val possibleBlocMoves =
                            prevSlctdChessBloc.piece?.getPossibleMoves(chessAdapter.chessBlocs)
                        if (possibleBlocMoves?.isNotEmpty() == true) {
                            val canMove = prevSlctdChessBloc.piece?.canMove(
                                possibleBlocMoves,
                                chessBloc.position
                            ) ?: false

                            if (!canMove) {
                                activity.showError("move not possible")
                                prevSlctdChessBloc.isSelected = false
                                chessBloc.isSelected = false
                            } else {
                                activity.isWhiteTurn = !activity.isWhiteTurn
                                chessBloc.updateChessPiece(prevSlctdChessBloc.piece)
                                prevSlctdChessBloc.updateChessPiece(null)
                            }
                        } else {
                            prevSlctdChessBloc.isSelected = false
                            chessBloc.isSelected = false
                            activity.showError("move not possible")
                        }
                    } else {
                        chessBloc.isSelected = !chessBloc.isSelected
                    }
                    chessAdapter.notifyDataSetChanged()
                }
            }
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