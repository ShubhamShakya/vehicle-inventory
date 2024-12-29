package com.common.chess.activity

import android.os.Bundle
import androidx.activity.viewModels
import com.common.chess.databinding.ActivityGameOnboardingBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory

class GameOnboardingActivity : BaseCompatActivity() {
    private lateinit var binding: ActivityGameOnboardingBinding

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


    }


}