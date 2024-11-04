package com.common.chess

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.common.chess.Utils.getInitialChessBoard
import com.common.chess.databinding.ActivityMainBinding

class ChessBoarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var chessAdapter: ChessAdapter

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
        }

    }

    fun showError(errorMessage: String) {
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    }

}