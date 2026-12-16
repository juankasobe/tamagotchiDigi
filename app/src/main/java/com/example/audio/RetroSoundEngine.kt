package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

enum class RetroSound {
    NAVIGATE,
    CONFIRM,
    CANCEL,
    EAT,
    CLEAN,
    HEAL,
    LIGHTS,
    TRAIN_HIT,
    TRAIN_CRIT,
    ATTACK,
    DAMAGE,
    VICTORY,
    DEFEAT,
    CARE_CALL,
    HATCH,
    EVOLVE
}

private data class ToneStep(
    val freqHz: Double,
    val durationMs: Int,
    val gapMs: Int = 18,
    val volume: Float = 0.24f
)

/**
 * Soft retro piezo-style synthesizer inspired by the original Bandai Digimon V-Pet.
 * Uses blended triangle + soft-clipped square waves with smooth attack/release envelopes
 * so tones are gentle, warm, and authentic rather than harsh.
 */
class RetroSoundEngine {

    @Volatile
    var enabled: Boolean = true

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val queue = Channel<RetroSound>(capacity = Channel.CONFLATED)

    init {
        scope.launch {
            for (sound in queue) {
                if (enabled) {
                    playSequence(sequenceFor(sound))
                }
            }
        }
    }

    fun play(sound: RetroSound) {
        if (!enabled) return
        queue.trySend(sound)
    }

    private fun sequenceFor(sound: RetroSound): List<ToneStep> = when (sound) {
        RetroSound.NAVIGATE -> listOf(
            ToneStep(1320.0, 34, gapMs = 0, volume = 0.16f)
        )
        RetroSound.CONFIRM -> listOf(
            ToneStep(1175.0, 38, gapMs = 14, volume = 0.18f),
            ToneStep(1568.0, 56, gapMs = 0, volume = 0.20f)
        )
        RetroSound.CANCEL -> listOf(
            ToneStep(988.0, 38, gapMs = 14, volume = 0.16f),
            ToneStep(740.0, 52, gapMs = 0, volume = 0.16f)
        )
        RetroSound.EAT -> listOf(
            ToneStep(784.0, 48, gapMs = 24, volume = 0.20f),
            ToneStep(988.0, 48, gapMs = 24, volume = 0.20f),
            ToneStep(1175.0, 75, gapMs = 0, volume = 0.22f)
        )
        RetroSound.CLEAN -> listOf(
            ToneStep(659.0, 45, gapMs = 16, volume = 0.18f),
            ToneStep(880.0, 45, gapMs = 16, volume = 0.20f),
            ToneStep(1175.0, 45, gapMs = 16, volume = 0.20f),
            ToneStep(1568.0, 90, gapMs = 0, volume = 0.22f)
        )
        RetroSound.HEAL -> listOf(
            ToneStep(880.0, 60, gapMs = 18, volume = 0.20f),
            ToneStep(1109.0, 60, gapMs = 18, volume = 0.20f),
            ToneStep(1319.0, 100, gapMs = 0, volume = 0.22f)
        )
        RetroSound.LIGHTS -> listOf(
            ToneStep(659.0, 65, gapMs = 20, volume = 0.16f),
            ToneStep(523.0, 90, gapMs = 0, volume = 0.15f)
        )
        RetroSound.TRAIN_HIT -> listOf(
            ToneStep(880.0, 42, gapMs = 12, volume = 0.22f),
            ToneStep(1175.0, 65, gapMs = 0, volume = 0.22f)
        )
        RetroSound.TRAIN_CRIT -> listOf(
            ToneStep(1047.0, 42, gapMs = 12, volume = 0.22f),
            ToneStep(1319.0, 45, gapMs = 12, volume = 0.24f),
            ToneStep(1760.0, 95, gapMs = 0, volume = 0.24f)
        )
        RetroSound.ATTACK -> listOf(
            ToneStep(988.0, 35, gapMs = 8, volume = 0.20f),
            ToneStep(784.0, 35, gapMs = 8, volume = 0.20f),
            ToneStep(1319.0, 55, gapMs = 0, volume = 0.22f)
        )
        RetroSound.DAMAGE -> listOf(
            ToneStep(440.0, 55, gapMs = 14, volume = 0.20f),
            ToneStep(311.0, 80, gapMs = 0, volume = 0.18f)
        )
        RetroSound.VICTORY -> listOf(
            ToneStep(784.0, 65, gapMs = 18, volume = 0.22f),
            ToneStep(988.0, 65, gapMs = 18, volume = 0.22f),
            ToneStep(1175.0, 65, gapMs = 18, volume = 0.24f),
            ToneStep(1568.0, 160, gapMs = 0, volume = 0.24f)
        )
        RetroSound.DEFEAT -> listOf(
            ToneStep(659.0, 85, gapMs = 20, volume = 0.18f),
            ToneStep(587.0, 85, gapMs = 20, volume = 0.18f),
            ToneStep(494.0, 140, gapMs = 0, volume = 0.18f)
        )
        RetroSound.CARE_CALL -> listOf(
            ToneStep(1397.0, 55, gapMs = 45, volume = 0.18f),
            ToneStep(1397.0, 55, gapMs = 0, volume = 0.18f)
        )
        RetroSound.HATCH -> listOf(
            ToneStep(659.0, 60, gapMs = 20, volume = 0.20f),
            ToneStep(784.0, 60, gapMs = 20, volume = 0.20f),
            ToneStep(1047.0, 75, gapMs = 20, volume = 0.22f),
            ToneStep(1319.0, 140, gapMs = 0, volume = 0.24f)
        )
        RetroSound.EVOLVE -> listOf(
            ToneStep(523.0, 65, gapMs = 16, volume = 0.20f),
            ToneStep(659.0, 65, gapMs = 16, volume = 0.20f),
            ToneStep(784.0, 65, gapMs = 16, volume = 0.22f),
            ToneStep(1047.0, 80, gapMs = 16, volume = 0.24f),
            ToneStep(1319.0, 80, gapMs = 16, volume = 0.24f),
            ToneStep(1568.0, 200, gapMs = 0, volume = 0.25f)
        )
    }

    private fun playSequence(steps: List<ToneStep>) {
        val sampleRate = 22050
        val totalSamples = steps.sumOf { ((it.durationMs + it.gapMs) * sampleRate) / 1000 }
        if (totalSamples <= 0) return

        val pcm = ShortArray(totalSamples)
        var cursor = 0

        for (step in steps) {
            val toneSamples = (step.durationMs * sampleRate) / 1000
            val gapSamples = (step.gapMs * sampleRate) / 1000
            val attackSamples = (0.008 * sampleRate).toInt().coerceAtLeast(1)
            val releaseSamples = (0.018 * sampleRate).toInt().coerceAtLeast(1)

            for (i in 0 until toneSamples) {
                if (cursor + i >= pcm.size) break
                val t = i.toDouble() / sampleRate.toDouble()
                val phase = (t * step.freqHz) % 1.0

                // Soft blend: 65% mellow sine/triangle + 35% gentle retro square harmonics
                val sineWave = sin(2.0 * PI * phase)
                val triWave = 4.0 * kotlin.math.abs(phase - 0.5) - 1.0
                val softSquare = (sin(2.0 * PI * phase) + 0.28 * sin(6.0 * PI * phase)) * 0.85
                val blended = 0.45 * triWave + 0.30 * sineWave + 0.25 * softSquare

                // Gentle attack + natural piezo decay envelope
                val attackEnv = if (i < attackSamples) i.toDouble() / attackSamples else 1.0
                val releaseEnv = if (i > toneSamples - releaseSamples) {
                    ((toneSamples - i).coerceAtLeast(0)).toDouble() / releaseSamples
                } else 1.0
                val decayEnv = 0.72 + 0.28 * exp(-3.5 * i.toDouble() / toneSamples.coerceAtLeast(1))

                val sampleVal = (blended * attackEnv * releaseEnv * decayEnv * step.volume * Short.MAX_VALUE)
                    .toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                pcm[cursor + i] = sampleVal.toShort()
            }
            cursor += toneSamples + gapSamples
        }

        try {
            val bufferBytes = pcm.size * 2
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferBytes)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(pcm, 0, pcm.size)
            track.play()
            val totalMs = steps.sumOf { it.durationMs + it.gapMs }.toLong()
            Thread.sleep(totalMs + 25L)
            track.stop()
            track.release()
        } catch (_: Throwable) {
            // Audio device unavailable (e.g., headless test environment) — fail gracefully
        }
    }
}
