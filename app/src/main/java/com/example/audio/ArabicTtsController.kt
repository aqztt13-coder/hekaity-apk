package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class ArabicTtsController(context: Context) {

    private var tts: TextToSpeech? = null
    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isArabicSupported = MutableStateFlow(true)
    val isArabicSupported: StateFlow<Boolean> = _isArabicSupported.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                val candidates = listOf(
                    Locale("ar", "SA"),
                    Locale("ar", "EG"),
                    Locale("ar")
                )
                var chosen = false
                for (locale in candidates) {
                    val result = engine.setLanguage(locale)
                    if (result != TextToSpeech.LANG_MISSING_DATA &&
                        result != TextToSpeech.LANG_NOT_SUPPORTED
                    ) {
                        chosen = true
                        break
                    }
                }
                _isArabicSupported.value = chosen
                engine.setSpeechRate(0.88f)
                engine.setPitch(1.06f)
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                    }
                })
                _isReady.value = true
            } else {
                _isReady.value = false
                _isArabicSupported.value = false
            }
        }
    }

    fun speak(text: String) {
        val engine = tts ?: return
        if (!_isReady.value) return
        engine.stop()
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "hekayati_page_${System.currentTimeMillis()}")
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        _isSpeaking.value = false
    }
}
