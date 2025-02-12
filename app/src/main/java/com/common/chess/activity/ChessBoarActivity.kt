package com.common.chess.activity

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.content.res.AppCompatResources
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.common.chess.ChessAdapter
import com.common.chess.EqualHeightItemDecoration
import com.common.chess.MoveType
import com.common.chess.R
import com.common.chess.databinding.ActivityMainBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.Controller
import com.common.chess.utils.DialogUtils
import com.common.chess.utils.Utils.getInitialChessBoard
import com.common.chess.utils.Utils.vibrateDevice
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import kotlinx.coroutines.launch

class ChessBoarActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var chessAdapter: ChessAdapter
    private lateinit var controller: Controller

    var isWhiteTurn = true
    var isWhiteCheck = false
    var isWhiteCheckMate = false
    var isBlackCheck = false
    var isBlackCheckMate = false
    var whiteWon = false

    private var timeUp: Long = 300000 // 5 minutes in milliseconds
    private var timeDown: Long = 300000 // 5 minutes in milliseconds

    private var timerUp: CountDownTimer? = null
    private var timerDown: CountDownTimer? = null

    var isSpeakerOn = true
    private var isUpTimerRunning = false
    private var isDownTimerRunning = false

    private val chessBoardViewModel: ChessBoardViewModel by viewModels {
        val application = application
        val taskDao = ChessDatabase.getDatabase(application).chessDao()
        val repository = ChessRepository(taskDao)
        ChessViewModelFactory(application, repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        controller = Controller()

        newGameStart()

        chessAdapter = ChessAdapter(this, getInitialChessBoard())
        binding.rvChessBoard.apply {
            layoutManager = GridLayoutManager(this@ChessBoarActivity, 8)
            addItemDecoration(EqualHeightItemDecoration(8))
            adapter = chessAdapter
            overScrollMode = View.OVER_SCROLL_NEVER
        }

        binding.bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.action_options -> {
                    showOptionsMenu(findViewById(R.id.action_options))
                    true
                }

                R.id.action_settings -> {
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                    true
                }

                R.id.toggle_volume -> {
                    toggleVolume()
                    true
                }

                else -> false
            }
        }

        binding.tvPlayerWhite.setOnClickListener {
            showInputDialog(binding.tvPlayerWhite)
        }

        binding.tvPlayerBlack.setOnClickListener {
            showInputDialog(binding.tvPlayerBlack)
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val dialog = DialogUtils.createConfirmationDialog(
                    context = this@ChessBoarActivity,
                    title = getString(R.string.exit_game),
                    message = getString(R.string.exit_game_confirmation),
                    positiveButtonText = getString(R.string.yes),
                    negativeButtonText = getString(R.string.no),
                    onPositiveButtonClick = {
                        finish()
                    }
                )
                dialog.show()
            }
        })
    }

    private fun newGameStart() {
        resetTimer()
        startWhiteTimer()
        controller.playSound(this, MoveType.GAME_START, isSpeakerOn)
    }

    private fun showInputDialog(textView: TextView) {
        val editText = EditText(this).apply {
            hint = context.getString(R.string.enter_player_name)
            setPadding(40, 20, 40, 20) // Add padding for better look
            setBackgroundResource(android.R.drawable.edit_text) // Use default edit text style
            gravity = Gravity.CENTER // Center the text
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 20, 40, 20)
            addView(editText)
        }

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.player_name))
            .setView(layout) // Add the layout with custom EditText
            .setPositiveButton(getString(R.string.ok)) { _, _ ->
                val inputText = editText.text.toString()
                if (inputText.isNotEmpty()) {
                    textView.text = inputText
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showOptionsMenu(view: View) {
        val popupMenu = PopupMenu(this, view)
        popupMenu.menuInflater.inflate(R.menu.options_menu, popupMenu.menu)

        popupMenu.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_adjust_timer -> {
                    adjustTimer()
                    true
                }

                R.id.action_resign -> {
                    gameOver()
//                    Toast.makeText(this, "Under development", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.action_save -> {
                    saveGame()
                    Toast.makeText(this, "Under development", Toast.LENGTH_SHORT).show()
                    true
                }

                else -> false
            }
        }
        popupMenu.show()
    }

    private fun saveGame() {
//        lifecycleScope.launch {
//            chessBoardViewModel.saveGame(chessAdapter.getChessBoardState())
//            Toast.makeText(this@ChessBoarActivity, "Game saved!", Toast.LENGTH_SHORT).show()
//        }
    }


    fun showError(errorMessage: String) {
        if (errorMessage.startsWith("Invalid move:")) {
            vibrateDevice(this, 100)
//            vibrateDeviceLowFrequency(this, 100, 5)
        }
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    }

    fun startBlackTimer() {
        timerUp = object : CountDownTimer(timeUp, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeUp = millisUntilFinished
                binding.tvTimeUp.text = formatTime(timeUp)
            }

            override fun onFinish() {
                binding.tvTimeUp.text = getString(R.string.time_s_up)
                gameOver()
                whiteWon = true
                isUpTimerRunning = false
            }
        }.start()
        isUpTimerRunning = true
    }

    fun startWhiteTimer() {
        timerDown = object : CountDownTimer(timeDown, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeDown = millisUntilFinished
                binding.tvTimeDown.text = formatTime(timeDown)
            }

            override fun onFinish() {
                binding.tvTimeDown.text = getString(R.string.time_s_up)
                gameOver()
                whiteWon = false
                isDownTimerRunning = false
            }
        }.start()
        isDownTimerRunning = true
    }

    private fun gameOver() {
        controller.playSound(this, MoveType.GAME_OVER, isSpeakerOn)
        val intent = Intent(this, DialogActivity::class.java).apply {
            putExtra("PLAYER_WHITE", binding.tvPlayerWhite.text.toString())
            putExtra("PLAYER_BLACK", binding.tvPlayerBlack.text.toString())
            if (whiteWon) {
                putExtra("WINNER", binding.tvPlayerWhite.text.toString())
            } else {
                putExtra("WINNER", binding.tvPlayerBlack.text.toString())
            }
        }
        startActivity(intent)
    }

    private fun toggleVolume() {
        isSpeakerOn = !isSpeakerOn

        val menu = binding.bottomNavigation.menu
        val menuItem = menu.findItem(R.id.toggle_volume)

        menuItem?.icon = AppCompatResources.getDrawable(
            this,
            if (isSpeakerOn) R.drawable.ic_speaker_on else R.drawable.ic_speaker_off
        )
    }

    /*private fun adjustTimer() {
        val dialogBinding = DialogAdjustTimerBinding.inflate(layoutInflater)

        val builder = AlertDialog.Builder(this@ChessBoarActivity)
        builder.setView(dialogBinding.root)

        val dialog = builder.create()
        dialog.show()

        // Handle setting the time
        dialogBinding.btnSaveTime.setOnClickListener {
            val hours = dialogBinding.etHours.text.toString().toIntOrNull() ?: 0
            val minutes = dialogBinding.etMinutes.text.toString().toIntOrNull() ?: 0
            val seconds = dialogBinding.etSeconds.text.toString().toIntOrNull() ?: 0

            // Convert the input to milliseconds
            val totalMillis = (hours * 3600 + minutes * 60 + seconds) * 1000L

            if (dialogBinding.etMinutes.text.toString().isEmpty() && dialogBinding.etSeconds.text.toString().isEmpty()) {
                Toast.makeText(this, "Please enter time values", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (totalMillis > 0 && hours == 0 && minutes < 60 && seconds < 60) {
                timeUp = totalMillis
                timeDown = totalMillis
//                binding.tvTimeUp.text = formatTime(timeUp)
//                binding.tvTimeDown.text = formatTime(timeDown)
                resetTimer()
                dialog.dismiss()
            } else {
                Toast.makeText(this, "Please enter valid time values", Toast.LENGTH_SHORT).show()
            }
        }
    }*/

    private fun adjustTimer() {
        val optionsWithDurations = mapOf(
            "1 min" to 60000L,
            "5 min" to 300000L,
            "10 min" to 600000L,
            "15 min" to 900000L,
            "30 min" to 1800000L
        )

        val options = optionsWithDurations.keys.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("Select time")
            .setItems(options) { _, which ->
                val selectedOption = options[which]
                val selectedDuration = optionsWithDurations[selectedOption]!!

                timeUp = selectedDuration
                timeDown = selectedDuration

                resetTimer()
                startWhiteTimer()
                Toast.makeText(this, "Timer set to $selectedOption", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun resetTimer() {
//        timeUp = 300000 // reset to 5 minutes
//        timeDown = 300000 // reset to 5 minutes
        binding.tvTimeUp.text = formatTime(timeUp)
        binding.tvTimeDown.text = formatTime(timeDown)
        pauseBlackTimer()
        pauseWhiteTimer()
    }

    private fun formatTime(millis: Long): String {
        val minutes = millis / 60000
        val seconds = (millis % 60000) / 1000
        return String.format("%02d:%02d", minutes, seconds)
    }

    fun pauseBlackTimer() {
        timerUp?.cancel()
        isUpTimerRunning = false
    }

    fun pauseWhiteTimer() {
        timerDown?.cancel()
        isDownTimerRunning = false
    }
}