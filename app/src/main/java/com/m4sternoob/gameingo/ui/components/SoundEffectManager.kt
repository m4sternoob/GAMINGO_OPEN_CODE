package com.m4sternoob.gameingo.ui.components

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Audio synthesis & haptic manager for Duolingo-level gamified feedback.
 * Uses native Android ToneGenerator and Vibrator without external audio asset bloat.
 */
class SoundEffectManager(private val context: Context) {

    private var toneGenerator: ToneGenerator? = null

    init {
        try {
            toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 80)
        } catch (_: Exception) {}
    }

    private fun getVibrator(): Vibrator? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Crisp ascending chime chord for correct answer!
     */
    fun playCorrect(scope: CoroutineScope) {
        scope.launch(Dispatchers.Default) {
            try {
                // Duolingo style uplifting two-tone chime
                toneGenerator?.startTone(ToneGenerator.TONE_DTMF_A, 120)
                delay(130)
                toneGenerator?.startTone(ToneGenerator.TONE_DTMF_D, 180)
            } catch (_: Exception) {}
        }
        vibrateSuccess()
    }

    /**
     * Subtle low buzz for incorrect answer.
     */
    fun playIncorrect(scope: CoroutineScope) {
        scope.launch(Dispatchers.Default) {
            try {
                toneGenerator?.startTone(ToneGenerator.TONE_PROP_BEEP2, 220)
            } catch (_: Exception) {}
        }
        vibrateError()
    }

    /**
     * Fanfare chime sequence when completing a lesson.
     */
    fun playCelebration(scope: CoroutineScope) {
        scope.launch(Dispatchers.Default) {
            try {
                val tones = listOf(
                    ToneGenerator.TONE_DTMF_1 to 100L,
                    ToneGenerator.TONE_DTMF_3 to 100L,
                    ToneGenerator.TONE_DTMF_5 to 100L,
                    ToneGenerator.TONE_DTMF_8 to 300L
                )
                for ((tone, dur) in tones) {
                    toneGenerator?.startTone(tone, dur.toInt())
                    delay(dur + 30)
                }
            } catch (_: Exception) {}
        }
        vibrateSuccess()
    }

    /**
     * Light tactile click for button presses.
     */
    fun playClick() {
        try {
            val vibrator = getVibrator()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                vibrator?.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(20)
            }
        } catch (_: Exception) {}
    }

    private fun vibrateSuccess() {
        try {
            val vibrator = getVibrator()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createOneShot(80, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(80)
            }
        } catch (_: Exception) {}
    }

    private fun vibrateError() {
        try {
            val vibrator = getVibrator()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val timings = longArrayOf(0, 70, 60, 100)
                val amplitudes = intArrayOf(0, 180, 0, 220)
                vibrator?.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(180)
            }
        } catch (_: Exception) {}
    }
}
