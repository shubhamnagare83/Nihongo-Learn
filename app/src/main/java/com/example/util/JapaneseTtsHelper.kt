package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class JapaneseTtsHelper(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val result = tts?.setLanguage(Locale.JAPANESE)
                    isReady = result != TextToSpeech.LANG_MISSING_DATA &&
                        result != TextToSpeech.LANG_NOT_SUPPORTED
                    if (!isReady) {
                        Log.w("JapaneseTTS", "Japanese TTS voice data missing on device; falling back to default.")
                    }
                }
            }
        } catch (e: Exception) {
            Log.e("JapaneseTTS", "Failed to initialize TTS", e)
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        if (text.isBlank()) return
        try {
            val engine = tts ?: return
            if (!isReady) {
                engine.language = Locale.JAPANESE
            }
            engine.setSpeechRate(if (slow) 0.65f else 1.0f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jp_${System.currentTimeMillis()}")
        } catch (e: Exception) {
            Log.e("JapaneseTTS", "TTS speak failed", e)
        }
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        }
    }
}
