package com.common.chess.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import com.common.chess.ChessBoard
import com.common.chess.R
import com.common.chess.databinding.ActivityGameOnboardingBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.Controller
import com.common.chess.utils.Utils
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.core.view.isVisible

class GameOnboardingActivity : BaseCompatActivity() {
    private lateinit var binding: ActivityGameOnboardingBinding
    private lateinit var controller: Controller
    private var savedGamesList = emptyList<ChessBoard>()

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
        setupSpinner()
        loadSavedGames()

        binding.tvNewGame.setOnClickListener {
            val chessBoard = ChessBoard.fromChessBlocs(Utils.getInitialChessBoard())

            // Save to database
            chessBoardViewModel.addChessBoard(chessBoard)
            startChessActivity(chessBoard)
            Log.d("GameOnboardingActivity", "New Game button clicked")
        }

        binding.tvSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
            Log.d("GameOnboardingActivity", "Settings button clicked")
        }

        binding.tvResumeGame.setOnClickListener {
            toggleSpinnerVisibility()
            Log.d("GameOnboardingActivity", "Resume Game button clicked")
        }
    }

    private fun setupSpinner() {
        binding.spinnerSavedGames.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) { // Skip the hint item
                    val selectedGame = savedGamesList[position - 1]
                    startChessActivity(selectedGame)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun loadSavedGames() {
        chessBoardViewModel.getAllChessBoards().observe(this) { chessBoards ->
            savedGamesList = chessBoards

            // Create spinner items with a hint as first item
            val spinnerItems = mutableListOf(getString(R.string.select_game_to_load))
            spinnerItems.addAll(chessBoards.map {
                SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date(it.timestamp))
            })

            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                spinnerItems
            ).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }

            binding.spinnerSavedGames.adapter = adapter
        }
    }

    private fun startChessActivity(chessBoard: ChessBoard) {
        val chessBlocs = ChessBoard.toChessBlocs(chessBoard.boardStateJson)
        val intent = Intent(this, ChessBoarActivity::class.java).apply {
            putExtra("CHESS_BLOCS", ArrayList(chessBlocs))
        }
        startActivity(intent)
    }

    private fun toggleSpinnerVisibility() {
        binding.spinnerSavedGames.visibility = if (binding.spinnerSavedGames.isVisible) {
            View.GONE
        } else {
            View.VISIBLE
        }
    }
}