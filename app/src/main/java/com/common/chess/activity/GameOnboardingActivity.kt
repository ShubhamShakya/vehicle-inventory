package com.common.chess.activity

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.common.chess.ChessBoard
import com.common.chess.R
import com.common.chess.databinding.ActivityGameOnboardingBinding
import com.common.chess.databinding.SpinnerDropdownItemBinding
import com.common.chess.databinding.SpinnerItemBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.Controller
import com.common.chess.utils.Utils
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
            binding.spinnerSavedGames.visibility =
                if (binding.spinnerSavedGames.isVisible) View.GONE else View.VISIBLE
            Log.d("GameOnboardingActivity", "Resume Game button clicked")
        }
    }

    private fun setupSpinner() {
        binding.spinnerSavedGames.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) { // Skip the hint item
                    startChessActivity(savedGamesList[position - 1])
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun loadSavedGames() {
        chessBoardViewModel.getAllChessBoards().observe(this) { chessBoards ->
            savedGamesList = chessBoards

            val spinnerItems = mutableListOf(getString(R.string.select_game_to_load)).apply {
                addAll(chessBoards.map {
                    SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(Date(it.timestamp))
                })
            }

            val adapter = object : ArrayAdapter<String>(
                this,
                R.layout.spinner_item,
                spinnerItems
            ) {
                override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
                    val binding = convertView?.tag as? SpinnerDropdownItemBinding ?: run {
                        val inflater = layoutInflater
                        SpinnerDropdownItemBinding.inflate(inflater, parent, false).apply {
                            root.tag = this
                        }
                    }

                    binding.text1.text = getItem(position)
                    binding.text1.setTextColor(
                        if (position == 0) getColor(R.color.white)
                        else ContextCompat.getColor(this@GameOnboardingActivity, R.color.permanent_black)
                    )

                    return binding.root
                }

                override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                    val binding = convertView?.tag as? SpinnerItemBinding ?: run {
                        val inflater = layoutInflater
                        SpinnerItemBinding.inflate(inflater, parent, false).apply {
                            root.tag = this
                        }
                    }

                    binding.text1.text = getItem(position)
                    binding.text1.setTextColor(
                        if (position == 0) getColor(R.color.white)
                        else ContextCompat.getColor(this@GameOnboardingActivity, R.color.permanent_black)
                    )

                    return binding.root
                }
            }

            binding.spinnerSavedGames.adapter = adapter
        }
    }

    private fun startChessActivity(chessBoard: ChessBoard) {
        val chessBlocs = ChessBoard.toChessBlocs(chessBoard.boardStateJson)
        startActivity(
            Intent(this, ChessBoarActivity::class.java).apply {
                putExtra("CHESS_BLOCS", ArrayList(chessBlocs))
            }
        )
    }
}