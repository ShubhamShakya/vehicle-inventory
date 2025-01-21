package com.common.chess.activity

import android.os.Bundle
import androidx.activity.viewModels
import com.common.chess.databinding.ActivityDialogBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import com.common.chess.settingsModule.SettingsAdapter

class DialogActivity : BaseCompatActivity() {

    private lateinit var binding: ActivityDialogBinding
    private lateinit var settingsAdapter: SettingsAdapter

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



    }
}
