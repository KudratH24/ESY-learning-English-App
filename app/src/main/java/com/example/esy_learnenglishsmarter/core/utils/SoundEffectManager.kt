package com.example.esy_learnenglishsmarter.core.utils

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sin

@Singleton
class SoundEffectManager @Inject constructor() {

    private val scope = CoroutineScope(Dispatchers.Default)

    fun playSuccessSound() {
        scope.launch {
            playChimeSequence(listOf(523.25, 659.25, 783.99), durationMs = 100)
        }
    }

    fun playFailureSound() {
        scope.launch {
            playBuzzSound(frequency = 180.0, durationMs = 250)
        }
    }

    private fun playChimeSequence(frequencies: List<Double>, durationMs: Int) {
        try {
            val sampleRate = 44100
            val samplesPerFreq = (sampleRate * durationMs / 1000)
            val totalSamples = samplesPerFreq * frequencies.size
            val buffer = ShortArray(totalSamples)

            var globalIdx = 0
            for (freq in frequencies) {
                for (i in 0 until samplesPerFreq) {
                    val time = i.toDouble() / sampleRate
                    val angle = 2.0 * Math.PI * freq * time
                    val sample = (sin(angle) * Short.MAX_VALUE * 0.4).toInt().toShort()
                    buffer[globalIdx++] = sample
                }
            }

            val audioTrack = AudioTrack.Builder()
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
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            audioTrack.write(buffer, 0, buffer.size)
            audioTrack.play()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun playBuzzSound(frequency: Double, durationMs: Int) {
        try {
            val sampleRate = 44100
            val numSamples = (sampleRate * durationMs / 1000)
            val buffer = ShortArray(numSamples)

            for (i in 0 until numSamples) {
                val time = i.toDouble() / sampleRate
                val angle = 2.0 * Math.PI * frequency * time
                val sample = if (sin(angle) > 0) (Short.MAX_VALUE * 0.3).toInt().toShort() else (-Short.MAX_VALUE * 0.3).toInt().toShort()
                buffer[i] = sample
            }

            val audioTrack = AudioTrack.Builder()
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
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            audioTrack.write(buffer, 0, buffer.size)
            audioTrack.play()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
