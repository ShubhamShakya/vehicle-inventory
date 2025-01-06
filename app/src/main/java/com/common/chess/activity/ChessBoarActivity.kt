package com.common.chess.activity

import android.app.AlertDialog
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.common.chess.ChessAdapter
import com.common.chess.EqualHeightItemDecoration
import com.common.chess.R
import com.common.chess.databinding.ActivityMainBinding
import com.common.chess.databinding.DialogAdjustTimerBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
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

    private var isSpeakerOn = true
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

    private fun startUpTimer() {
        timerUp = object : CountDownTimer(timeUp, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeUp = millisUntilFinished
//                binding.tvTimeUp.text = formatTime(timeUp)
            }

            override fun onFinish() {
//                binding.tvTimeUp.text = getString(R.string.time_s_up)
                isUpTimerRunning = false
            }
        }.start()
        isUpTimerRunning = true
    }

    private fun startDownTimer() {
        timerDown = object : CountDownTimer(timeDown, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeDown = millisUntilFinished
//                binding.tvTimeDown.text = formatTime(timeDown)
            }

            override fun onFinish() {
//                binding.tvTimeDown.text = getString(R.string.time_s_up)
                isDownTimerRunning = false
            }
        }.start()
        isDownTimerRunning = true
    }

    private fun openTimerControls() {
        TODO("Not yet implemented")
    }

    private fun toggleVolume() {
        isSpeakerOn = !isSpeakerOn

//        binding.ivSpeaker.setImageResource(
//            if (isSpeakerOn) {
//                R.drawable.ic_speaker_on
//            } else {
//                R.drawable.ic_speaker_off
//            }
//        )
    }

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
                dialog.dismiss()
            } else {
                Toast.makeText(this, "Please enter valid time values", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resetTime() {
        timeUp = 300000 // reset to 5 minutes
        timeDown = 300000 // reset to 5 minutes
//        binding.tvTimeUp.text = formatTime(timeUp)
//        binding.tvTimeDown.text = formatTime(timeDown)
        pauseUpTimer()
        pauseDownTimer()
    }

    private fun formatTime(millis: Long): String {
        val minutes = millis / 60000
        val seconds = (millis % 60000) / 1000
        return String.format("%02d:%02d", minutes, seconds)
    }

    private fun pauseUpTimer() {
        timerUp?.cancel()
        isUpTimerRunning = false
    }

    private fun pauseDownTimer() {
        timerDown?.cancel()
        isDownTimerRunning = false
    }

}