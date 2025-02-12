package com.common.chess.utils

import android.app.Activity
import android.app.Application
import android.media.MediaPlayer
import com.common.chess.ChessBoard
import com.common.chess.MoveType
import com.common.chess.R
import com.google.gson.Gson

open class Controller : Application() {

    private var mediaPlayer: MediaPlayer? = null
    private var isAlreadyPlay = false

    fun playSound(activity: Activity, moveType: MoveType, isSpeakerOn: Boolean) {
        if (!isSpeakerOn) return

        val soundResId = when (moveType) {
            MoveType.REGULAR -> R.raw.move_self
            MoveType.CAPTURE -> R.raw.capture
            MoveType.CASTLING -> R.raw.castle
            MoveType.NOTIFY -> R.raw.notify
            MoveType.PROMOTE -> R.raw.promote
            MoveType.GAME_OVER -> R.raw.game_end
            MoveType.GAME_START -> R.raw.game_start
            MoveType.ILLEGAL -> R.raw.illegal
            MoveType.TEN_SECONDS -> R.raw.ten_seconds
            MoveType.PRE_MOVE -> R.raw.premove
        }

        try {
            stopNotificationSound() // Stop any existing sound before playing a new one

            mediaPlayer = MediaPlayer.create(activity, soundResId)
            mediaPlayer?.setOnCompletionListener {
                stopNotificationSound()
            }
            mediaPlayer?.start()
            isAlreadyPlay = true

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun stopNotificationSound() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        mediaPlayer = null
        isAlreadyPlay = false
    }

    fun ChessBoard.toJson(): String {
        return Gson().toJson(this)
    }

    fun fromJson(json: String): ChessBoard {
        return Gson().fromJson(json, ChessBoard::class.java)
    }


    /*    fun playMoveSound(moveType: MoveType, isSpeakerOn: Boolean) {
            if (!isSpeakerOn) return

                    val soundResId = when (moveType) {
            MoveType.REGULAR -> R.raw.move_self
            MoveType.CAPTURE -> R.raw.capture
            MoveType.CASTLING -> R.raw.castle
            MoveType.NOTIFY -> R.raw.notify
            MoveType.PROMOTE -> R.raw.promote
            MoveType.GAME_OVER -> R.raw.game_end
            MoveType.GAME_START -> R.raw.game_start
            MoveType.ILLEGAL -> R.raw.illegal
            MoveType.TEN_SECONDS -> R.raw.ten_seconds
            MoveType.PRE_MOVE -> R.raw.premove
        }

            try {
                if (mediaPlayer == null) {
                    mediaPlayer = MediaPlayer.create(baseContext, soundResId)
                } else {
                    mediaPlayer?.reset()
                    mediaPlayer?.setDataSource(
                        baseContext,
                        android.net.Uri.parse("android.resource://${baseContext.packageName}/$soundResId")
                    )
                    mediaPlayer?.prepare()
                }

                mediaPlayer?.setOnCompletionListener {
                    it.reset() // Reset after completion for reuse
                }
                mediaPlayer?.start()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fun releaseMediaPlayer() {
            mediaPlayer?.release()
            mediaPlayer = null
        }*/
}
