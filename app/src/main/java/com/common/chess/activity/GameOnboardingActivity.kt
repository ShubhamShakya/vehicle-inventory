package com.common.chess.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import com.common.chess.ChessBoard
import com.common.chess.databinding.ActivityGameOnboardingBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.Controller
import com.common.chess.utils.Utils
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory

class GameOnboardingActivity : BaseCompatActivity() {
    private lateinit var binding: ActivityGameOnboardingBinding
    private lateinit var controller: Controller

    private val chessBoardViewModel: ChessBoardViewModel by viewModels {
        val application = application
        val taskDao = ChessDatabase.getDatabase(application).chessDao()
        val repository = ChessRepository(taskDao)
        ChessViewModelFactory(application, repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        controller = Controller()

        binding.tvNewGame.setOnClickListener {
            val chessBoard = ChessBoard.fromChessBlocs(Utils.getInitialChessBoard())

            // Save to database
            chessBoardViewModel.addChessBoard(chessBoard)
            val intent = Intent(this, ChessBoarActivity::class.java)
            startActivity(intent)
            Log.d("GameOnboardingActivity", "New Game button clicked")
        }

        binding.tvSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            Log.d("GameOnboardingActivity", "Settings button clicked")
        }

//        binding.tvResumeGame.setOnClickListener {
//            Log.d("GameOnboardingActivity", "Resume Game button clicked")
//        }
    }
}