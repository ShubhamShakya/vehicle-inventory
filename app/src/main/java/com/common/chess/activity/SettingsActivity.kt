package com.common.chess.activity

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.common.chess.utils.DialogUtils
import com.common.chess.R
import com.common.chess.databinding.ActivitySettingsBinding
import com.common.chess.roomdb.ChessDatabase
import com.common.chess.roomdb.ChessRepository
import com.common.chess.viewmodel.ChessBoardViewModel
import com.common.chess.viewmodel.ChessViewModelFactory
import com.common.chess.settingsModule.PreferenceHelper
import com.common.chess.settingsModule.SettingsAdapter
import com.common.chess.settingsModule.SettingsItem
import kotlinx.coroutines.launch


class SettingsActivity : BaseCompatActivity(), SettingsAdapter.OnItemClickListener {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var settingsAdapter: SettingsAdapter

    private val chessBoardViewModel: ChessBoardViewModel by viewModels {
        val application = application
        val taskDao = ChessDatabase.getDatabase(application).chessDao()
        val repository = ChessRepository(taskDao)
        ChessViewModelFactory(application, repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            title = getString(R.string.settings)
        }

        setupSettingsList()
    }

    private fun openWebActivity(url: String) {
        val intent = Intent(this, WebActivity::class.java)
        intent.putExtra("URL", url)
        startActivity(intent)
    }

    private fun setupSettingsList() {
        val isDarkModeEnabled = PreferenceHelper.isDarkModeEnabled(this)

        val settingsList = listOf(
            SettingsItem(
                R.drawable.theme,
                title = getString(R.string.dark_mode),
                description = getString(R.string.enable_dark_mode),
                isChecked = isDarkModeEnabled
            ), SettingsItem(
                R.drawable.ic_delete,
                title = getString(R.string.clear_all_games),
                description = null
            ), SettingsItem(
                R.drawable.support,
                title = getString(R.string.help_feedback),
                description = getString(R.string.get_help_send_feedback)
            ), SettingsItem(
                R.drawable.about,
                title = getString(R.string.about),
                description = getString(R.string.app_info)
            ), SettingsItem(
                R.drawable.ic_privacy,
                title = getString(R.string.privacy_policy),
//                description = getString(R.string.app_info)
            )
        )

        settingsAdapter = SettingsAdapter(settingsList, this)
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@SettingsActivity)
            adapter = settingsAdapter
        }
    }

    override fun onItemClick(position: Int) {
        val selectedSetting = settingsAdapter.settingsList[position]
        when (selectedSetting.title) {

            getString(R.string.dark_mode) -> {
                toggleDarkMode(selectedSetting.isChecked ?: false)
            }

            getString(R.string.clear_all_games) -> {
                showClearGamesConfirmationDialog()
            }

            getString(R.string.help_feedback) -> {
                shareToGMail(getString(R.string.support_email), "Feedback")
            }

            getString(R.string.privacy_policy) -> {
                openWebActivity("https://privacypolicappandroidne.netlify.app")
            }

            getString(R.string.about) -> {
                openWebActivity("https://aboutnotes.netlify.app")
            }

            // Handle other settings here...
        }
    }

    private fun toggleDarkMode(isChecked: Boolean) {
        PreferenceHelper.setDarkModeEnabled(this, isChecked)

        val mode = if (isChecked) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun showClearGamesConfirmationDialog() {
        val dialog = DialogUtils.createConfirmationDialog(context = this,
            title = getString(R.string.clear_all_games),
            message = getString(R.string.clear_all_games_confirmation),
            positiveButtonText = getString(R.string.yes),
            negativeButtonText = getString(R.string.no),
            onPositiveButtonClick = {
                lifecycleScope.launch {
                    if (chessBoardViewModel.getBoardCount() > 0) {
                        chessBoardViewModel.deleteAllChessBoards()
                        settingsAdapter.notifyDataSetChanged()
                        Toast.makeText(
                            this@SettingsActivity,
                            getString(R.string.games_cleared),
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            this@SettingsActivity,
                            getString(R.string.no_games_to_clear),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            })
        dialog.show()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
