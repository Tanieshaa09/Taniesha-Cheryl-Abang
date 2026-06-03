package com.example.audio

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

object SoundSynthesizer {

    fun playAnimalSound(animal: String) {
        CoroutineScope(Dispatchers.Default).launch {
            try {
                when (animal.lowercase()) {
                    "camel" -> playCamelSound()
                    "tiger" -> playTigerSound()
                    "blue_whale" -> playWhaleSound()
                    "polar_bear" -> playPolarBearSound()
                    "quiz_correct" -> playQuizCorrectSound()
                    "quiz_incorrect" -> playQuizIncorrectSound()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun playCamelSound() {
        val sampleRate = 8000
        val duration = 1.0
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // low rumbling growl modulated with a periodic low oscillation and heavy noise
            val mod = sin(2 * Math.PI * 4.0 * t) // 4Hz modulator
            val freq = 40.0 + 15.0 * mod
            val noise = (Math.random() * 2.0 - 1.0) * 0.4
            val envelope = if (t < 0.1) t / 0.1 else (1.0 - t)
            val wave = (sin(2 * Math.PI * freq * t) * 0.5 + noise * 0.5) * envelope
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 8500).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playTigerSound() {
        val sampleRate = 8000
        val duration = 1.2
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // sweeping, low roaring growl with massive frequency/amplitude noise modulation
            val mod = sin(2 * Math.PI * 35.0 * t) // high speed growl raspiness
            val freq = 110.0 - 40.0 * (t / duration) + 25.0 * mod
            val noise = (Math.random() * 2.0 - 1.0) * 0.72
            // Attack Sustain Decay Envelope
            val envelope = when {
                t < 0.15 -> t / 0.15
                t > 0.85 -> (1.2 - t) / 0.35
                else -> 1.0
            }
            val wave = (sin(2 * Math.PI * freq * t) * 0.4 + noise * 0.6) * envelope
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 12000).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playWhaleSound() {
        val sampleRate = 16000
        val duration = 1.8
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // beautiful frequency-modulated high whistling tone with echo-like sweeping patterns
            val freq = 550.0 + 150.0 * sin(2 * Math.PI * 0.8 * t) + 40.0 * sin(2 * Math.PI * 12.0 * t)
            val envelope = sin(Math.PI * t / duration) // smooth dome envelope
            val wave = sin(2 * Math.PI * freq * t) * envelope
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 15500).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playPolarBearSound() {
        val sampleRate = 8000
        val duration = 1.1
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // blowing warm cold wind growl
            val freq = 65.0 + 10.0 * sin(2 * Math.PI * 22.0 * t)
            val noise = (Math.random() * 2.0 - 1.0) * 0.65
            val envelope = if (t < 0.2) t / 0.2 else (1.1 - t) / 0.9
            val wave = (sin(2 * Math.PI * freq * t) * 0.3 + noise * 0.7) * envelope
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 9500).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playQuizCorrectSound() {
        val sampleRate = 16000
        val duration = 0.5
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // C5 to G5 joyful chime
            val freq = if (t < 0.15) 523.25 else 784.0
            val envelope = if (t < 0.15) (0.15 - t) / 0.15 else (0.5 - t) / 0.35
            val wave = sin(2 * Math.PI * freq * t) * envelope * 0.65
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 16000).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playQuizIncorrectSound() {
        val sampleRate = 8000
        val duration = 0.4
        val numSamples = (duration * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        
        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // Low buzz sweep 110Hz to 85Hz
            val freq = 110.0 - 25.0 * (t / duration)
            val square = if (sin(2 * Math.PI * freq * t) > 0) 1.0 else -1.0
            val envelope = (0.4 - t) / 0.4
            val wave = square * envelope * 0.45
            buffer[i] = (wave.coerceIn(-1.0, 1.0) * 11000).toInt().toShort()
        }
        
        playPcmShortArray(buffer, sampleRate)
    }

    private fun playPcmShortArray(buffer: ShortArray, sampleRate: Int) {
        val minBufferSize = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        val size = if (minBufferSize > buffer.size) minBufferSize else buffer.size
        val audioTrack = AudioTrack(
            AudioManager.STREAM_MUSIC,
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            size,
            AudioTrack.MODE_STATIC
        )
        audioTrack.write(buffer, 0, buffer.size)
        audioTrack.play()
        
        CoroutineScope(Dispatchers.Default).launch {
            try {
                kotlinx.coroutines.delay((buffer.size.toDouble() / sampleRate * 1000).toLong() + 200)
                audioTrack.stop()
                audioTrack.release()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
