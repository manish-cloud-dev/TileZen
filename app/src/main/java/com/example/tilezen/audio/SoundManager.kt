package com.example.tilezen.audio

import android.media.AudioManager
import android.media.ToneGenerator

class SoundManager {
    private val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
    var isMuted: Boolean = false

    fun playTap() {
        if (!isMuted) toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 45)
    }

    fun playMatch() {
        if (!isMuted) toneGen.startTone(ToneGenerator.TONE_PROP_ACK, 120)
    }

    fun playWin() {
        if (!isMuted) toneGen.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 300)
    }

    fun playGameOver() {
        if (!isMuted) toneGen.startTone(ToneGenerator.TONE_SUP_ERROR, 250)
    }

    fun release() {
        toneGen.release()
    }
}
