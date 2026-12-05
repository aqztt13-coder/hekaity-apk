package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Offline synthesized sound effects engine (zero external audio assets required).
 * Produces soft, warm chime tones suitable for young children.
 */
class SoundEffectsController {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Volatile
    var isEnabled: Boolean = true

    fun playPageTurn() {
        if (!isEnabled) return
        playNotes(
            listOf(
                NoteSpec(freqHz = 523.25, durationMs = 70, volume = 0.16),
                NoteSpec(freqHz = 659.25, durationMs = 80, volume = 0.14)
            )
        )
    }

    fun playChoiceSelected() {
        if (!isEnabled) return
        playNotes(
            listOf(
                NoteSpec(freqHz = 587.33, durationMs = 80, volume = 0.18),
                NoteSpec(freqHz = 783.99, durationMs = 120, volume = 0.18)
            )
        )
    }

    fun playQuizCorrect() {
        if (!isEnabled) return
        playNotes(
            listOf(
                NoteSpec(freqHz = 523.25, durationMs = 85, volume = 0.2),
                NoteSpec(freqHz = 659.25, durationMs = 85, volume = 0.2),
                NoteSpec(freqHz = 783.99, durationMs = 140, volume = 0.22)
            )
        )
    }

    fun playQuizWrong() {
        if (!isEnabled) return
        playNotes(
            listOf(
                NoteSpec(freqHz = 349.23, durationMs = 95, volume = 0.14),
                NoteSpec(freqHz = 311.13, durationMs = 120, volume = 0.12)
            )
        )
    }

    fun playStoryComplete() {
        if (!isEnabled) return
        playNotes(
            listOf(
                NoteSpec(freqHz = 523.25, durationMs = 90, volume = 0.2),
                NoteSpec(freqHz = 659.25, durationMs = 90, volume = 0.2),
                NoteSpec(freqHz = 783.99, durationMs = 100, volume = 0.22),
                NoteSpec(freqHz = 1046.50, durationMs = 210, volume = 0.24)
            )
        )
    }

    fun release() {
        scope.cancel()
    }

    private data class NoteSpec(
        val freqHz: Double,
        val durationMs: Int,
        val volume: Double
    )

    private fun playNotes(notes: List<NoteSpec>) {
        scope.launch {
            try {
                val sampleRate = 22050
                val totalSamples = notes.sumOf { (sampleRate * it.durationMs) / 1000 }
                if (totalSamples <= 0) return@launch

                val pcm = ShortArray(totalSamples)
                var offset = 0
                notes.forEach { note ->
                    val count = (sampleRate * note.durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val attack = (i.toDouble() / (sampleRate * 0.012)).coerceIn(0.0, 1.0)
                        val decay = exp(-4.5 * i.toDouble() / count)
                        val wave = sin(2.0 * PI * note.freqHz * t) +
                            0.22 * sin(4.0 * PI * note.freqHz * t)
                        val sample = (wave * note.volume * attack * decay * Short.MAX_VALUE)
                            .toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                            .toShort()
                        if (offset + i < pcm.size) {
                            pcm[offset + i] = sample
                        }
                    }
                    offset += count
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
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
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val playMs = notes.sumOf { it.durationMs.toLong() } + 80L
                kotlinx.coroutines.delay(playMs)
                track.stop()
                track.release()
            } catch (_: Throwable) {
                // Gracefully ignore audio hardware unavailability
            }
        }
    }
}
