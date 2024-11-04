package com.common.chess

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.common.chess.Utils.getInitialChessBoard
import com.common.chess.databinding.ActivityMainBinding

class ChessBoarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var chessAdapter: ChessAdapter
    public var isWhiteTurn = true
    public var isCheck = false
    public var isCheckMate = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        chessAdapter = ChessAdapter(this, getInitialChessBoard())
        binding.rvChessBoard.apply {
            layoutManager = GridLayoutManager(this@ChessBoarActivity, 8)
            addItemDecoration(EqualHeightItemDecoration(8))
            adapter = chessAdapter
            overScrollMode = View.OVER_SCROLL_NEVER
        }

    }

    fun showError(errorMessage: String) {
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    }

}