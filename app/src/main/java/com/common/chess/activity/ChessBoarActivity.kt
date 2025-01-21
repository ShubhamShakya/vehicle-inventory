package com.common.chess.activity

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.GridLayoutManager
import com.common.chess.ChessAdapter
import com.common.chess.EqualHeightItemDecoration
import com.common.chess.R
import com.common.chess.databinding.ActivityMainBinding
import com.common.chess.databinding.DialogAdjustTimerBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.utils.DialogUtils
import com.common.chess.utils.Utils.getInitialChessBoard
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory

class ChessBoarActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var chessAdapter: ChessAdapter
    var isWhiteTurn = true
    var isWhiteCheck = false
    var isWhiteCheckMate = false
    var isBlackCheck = false
    var isBlackCheckMate = false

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

        resetTimer()
        startWhiteTimer()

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
//                    gameOver()
                    Toast.makeText(this, "Under development", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.action_save -> {
                    Toast.makeText(this, "Under development", Toast.LENGTH_SHORT).show()
                    true
                }

                else -> false
            }
        }
        popupMenu.show()
    }

    fun showError(errorMessage: String) {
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
                isUpTimerRunning = false
            }
        }.start()
        isUpTimerRunning = true
    }

    private fun gameOver() {
        val intent = Intent(this, DialogActivity::class.java)
        startActivity(intent)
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
                isDownTimerRunning = false
            }
        }.start()
        isDownTimerRunning = true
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

//    private fun adjustTimer() {
//
//        val timePickerDialog = TimePickerDialog(
//            this,
//            { _, hourOfDay, minute ->
//                // Handle the selected time
//                val selectedTime = String.format("%02d:%02d", hourOfDay, minute)
//                Toast.makeText(this, "Selected Time: $selectedTime", Toast.LENGTH_SHORT).show()
//            },
//            12, // Default hour
//            0,  // Default minute
//            true // Is 24-hour format
//        )
//        timePickerDialog.show()
//
//        val timePicker: TimePicker = findViewById(R.id.timePicker)
//        timePicker.setIs24HourView(true)
//
//        timePicker.setOnTimeChangedListener { _, hourOfDay, minute ->
//            val selectedTime = String.format("%02d:%02d", hourOfDay, minute)
//            Toast.makeText(this, "Time: $selectedTime", Toast.LENGTH_SHORT).show()
//        }
//
//
//        // Handle setting the time
////        dialogBinding.btnSaveTime.setOnClickListener {
////            val hours = dialogBinding.etHours.text.toString().toIntOrNull() ?: 0
////            val minutes = dialogBinding.etMinutes.text.toString().toIntOrNull() ?: 0
////            val seconds = dialogBinding.etSeconds.text.toString().toIntOrNull() ?: 0
//
//            // Convert the input to milliseconds
//            val totalMillis = (hours * 3600 + minutes * 60 + seconds) * 1000L
//
//            if (totalMillis > 0) {
//                timeUp = totalMillis
//                timeDown = totalMillis
////                binding.tvTimeUp.text = formatTime(timeUp)
////                binding.tvTimeDown.text = formatTime(timeDown)
//                resetTimer()
//                dialog.dismiss()
//            } else {
//                Toast.makeText(this, "Please enter valid time values", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }

    private fun adjustTimer() {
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

            if (totalMillis > 0) {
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