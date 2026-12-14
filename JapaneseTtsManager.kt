package com.amoreproject.nihongozero.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class JapaneseTtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts?.setLanguage(Locale.JAPANESE)
                tts?.setSpeechRate(0.92f)
                isReady = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(text: String, onUnavailable: () -> Unit = {}) {
        if (text.isBlank()) return
        if (!isReady) {
            onUnavailable()
            return
        }
        tts?.stop()
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "nihongozero_${System.currentTimeMillis()}")
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
