package com.example.robomind.input

import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import kotlin.math.abs

class SoundDetector(
    private val onLoudSound: () -> Unit
) {

    private val sampleRate = 8000
    private val bufferSize = AudioRecord.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_IN_MONO,
        AudioFormat.ENCODING_PCM_16BIT
    )

    private val audioRecord = AudioRecord(
        MediaRecorder.AudioSource.MIC,
        sampleRate,
        AudioFormat.CHANNEL_IN_MONO,
        AudioFormat.ENCODING_PCM_16BIT,
        bufferSize
    )

    private var running = false

    fun start() {
        if (audioRecord.state != AudioRecord.STATE_INITIALIZED) return

        running = true
        audioRecord.startRecording()

        Thread {
            val buffer = ShortArray(bufferSize)
            while (running) {
                val read = audioRecord.read(buffer, 0, buffer.size)
                if (read > 0) {
                    val maxAmp = buffer.maxOf { abs(it.toInt()) }
                    if (maxAmp > 2000) {   // 🔊 loud sound threshold
                        onLoudSound()
                        Thread.sleep(1500) // prevent repeated triggers
                    }
                }
            }
        }.start()
    }

    fun stop() {
        running = false
        audioRecord.stop()
        audioRecord.release()
    }
}
