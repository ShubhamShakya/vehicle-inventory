package com.common.chess.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import com.common.chess.ChessBoard
import com.common.chess.databinding.ActivityDialogBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import com.common.chess.settingsModule.SettingsAdapter

class DialogActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityDialogBinding

    private val chessBoardViewModel: ChessBoardViewModel by viewModels {
        val application = application
        val taskDao = ChessDatabase.getDatabase(application).chessDao()
        val repository = ChessRepository(taskDao)
        ChessViewModelFactory(application, repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDialogBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.ivCross.setOnClickListener {
            finish()
        }


        binding.tvNewGame.setOnClickListener {
            chessBoardViewModel.addChessBoard(ChessBoard())
            val intent = Intent(this, ChessBoarActivity::class.java)
            startActivity(intent)
            Log.d("DialogActivity", "New Game button clicked")
        }

        binding.tvPlayer1.text = "White"
        binding.tvPlayer2.text = "Black"
        binding.tvWinner.text = "White Wins!"
    }
}
