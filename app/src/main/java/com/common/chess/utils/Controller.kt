package com.common.chess.utils

import android.app.Application
import android.media.MediaPlayer
import com.common.chess.MoveType
import com.common.chess.R

open class Controller : Application() {

    private var mediaPlayer: MediaPlayer? = null

    fun playMoveSound(moveType: MoveType, isSpeakerOn: Boolean) {
        if (!isSpeakerOn) return

        val soundResId = when (moveType) {
            MoveType.REGULAR -> R.raw.move_self
            MoveType.CAPTURE -> R.raw.capture
            MoveType.CASTLING -> R.raw.castle
            MoveType.NOTIFY -> R.raw.notify
            MoveType.PROMOTE -> R.raw.promote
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
    }
}
