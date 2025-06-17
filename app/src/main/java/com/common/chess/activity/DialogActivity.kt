package com.common.chess.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import com.common.chess.ChessBoard
import com.common.chess.databinding.ActivityDialogBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.Controller
import com.common.chess.utils.Utils
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory

class DialogActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityDialogBinding
    private lateinit var controller: Controller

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

        controller = Controller()

        // Retrieve player names from Intent
        val playerWhite = intent.getStringExtra("PLAYER_WHITE") ?: "White"
        val playerBlack = intent.getStringExtra("PLAYER_BLACK") ?: "Black"
        val winner = intent.getStringExtra("WINNER") ?: playerWhite

        // Update UI with player names
        binding.tvPlayer1.text = playerWhite
        binding.tvPlayer2.text = playerBlack

        binding.tvWinner.text = "$winner Wins!"

        binding.ivCross.setOnClickListener {
            finish()
        }

        binding.tvMainMenu.setOnClickListener {
            val intent = Intent(this@DialogActivity, GameOnboardingActivity::class.java)
            startActivity(intent)
            finish()
            Log.d("DialogActivity", "Main Menu button clicked")
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val intent = Intent(this@DialogActivity, GameOnboardingActivity::class.java)
                startActivity(intent)
                finish()
            }
        })

        binding.tvNewGame.setOnClickListener {
            val chessBoard = ChessBoard.fromChessBlocs(Utils.getInitialChessBoard())

            // Save to database
            chessBoardViewModel.addChessBoard(chessBoard)
            val intent = Intent(this, ChessBoarActivity::class.java)
            startActivity(intent)
            Log.d("DialogActivity", "New Game button clicked")
        }
    }
}
