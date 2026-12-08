package com.example.data.audio

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.example.domain.model.PhraseItem
import com.example.domain.model.ToneLevel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

data class AudioPlaybackState(
    val activePhraseId: String? = null,
    val isPlaying: Boolean = false,
    val isSlowSpeed: Boolean = false,
    val isLoading: Boolean = false,
    val lastCachedFileName: String? = null
)

/**
 * Cache-First Media3 ExoPlayer audio engine mirroring the /uploads/audio/ pipeline.
 * 1. Checks local internal storage cache (/uploads/audio/<audioFileName>).
 * 2. If missing, attempts native TTS synthesis when supported, or generates a warm
 *    tonal-contour PCM WAV file reflecting the phrase's High/Mid/Low tones with 200ms padding.
 * 3. Plays the cached file via Jetpack Media3 ExoPlayer with adjustable speed (1.0x / 0.75x).
 */
class AfriAudioEngine(private val context: Context) {

    private val audioDir: File = File(context.filesDir, "uploads/audio").apply {
        if (!exists()) mkdirs()
    }

    private val _playbackState = MutableStateFlow(AudioPlaybackState())
    val playbackState: StateFlow<AudioPlaybackState> = _playbackState.asStateFlow()

    private val exoPlayer: ExoPlayer = ExoPlayer.Builder(context.applicationContext).build()
    private var tts: TextToSpeech? = null
    private var ttsReady: Boolean = false

    private val pendingUtterances = mutableMapOf<String, CompletableDeferred<Boolean>>()

    init {
        exoPlayer.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _playbackState.value = _playbackState.value.copy(isPlaying = isPlaying)
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED || playbackState == Player.STATE_IDLE) {
                    _playbackState.value = _playbackState.value.copy(
                        isPlaying = false,
                        isLoading = false
                    )
                }
            }
        })

        tts = TextToSpeech(context.applicationContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        utteranceId?.let { pendingUtterances.remove(it)?.complete(true) }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        utteranceId?.let { pendingUtterances.remove(it)?.complete(false) }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        utteranceId?.let { pendingUtterances.remove(it)?.complete(false) }
                    }
                })
            }
        }
    }

    fun isCached(audioFileName: String): Boolean {
        val file = File(audioDir, audioFileName)
        return file.exists() && file.length() > 44L
    }

    fun getTotalCachedBytes(): Long {
        return audioDir.listFiles()?.sumOf { it.length() } ?: 0L
    }

    fun getCachedFilesCount(): Int {
        return audioDir.listFiles()?.count { it.isFile && it.length() > 44L } ?: 0
    }

    suspend fun ensurePhraseCached(phrase: PhraseItem): File = withContext(Dispatchers.IO) {
        val targetFile = File(audioDir, phrase.audioFileName)
        if (targetFile.exists() && targetFile.length() > 44L) {
            return@withContext targetFile
        }

        val ttsSucceeded = trySynthesizeWithTts(phrase, targetFile)
        if (!ttsSucceeded || !targetFile.exists() || targetFile.length() <= 44L) {
            writeToneContourWav(phrase.tonePattern, targetFile)
        }
        targetFile
    }

    suspend fun playPhrase(phrase: PhraseItem, slowSpeed: Boolean) {
        _playbackState.value = _playbackState.value.copy(
            activePhraseId = phrase.id,
            isSlowSpeed = slowSpeed,
            isLoading = true
        )

        val file = ensurePhraseCached(phrase)
        withContext(Dispatchers.Main) {
            exoPlayer.stop()
            val mediaItem = MediaItem.fromUri(Uri.fromFile(file))
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.playbackParameters = PlaybackParameters(if (slowSpeed) 0.75f else 1.0f)
            exoPlayer.prepare()
            exoPlayer.play()
            _playbackState.value = _playbackState.value.copy(
                activePhraseId = phrase.id,
                isLoading = false,
                isSlowSpeed = slowSpeed,
                lastCachedFileName = phrase.audioFileName
            )
        }
    }

    suspend fun playToneSequence(
        id: String,
        tones: List<ToneLevel>,
        spokenFallback: String? = null
    ) {
        _playbackState.value = _playbackState.value.copy(
            activePhraseId = id,
            isLoading = true
        )
        val file = withContext(Dispatchers.IO) {
            val f = File(audioDir, "tone_guide_${id}.wav")
            if (!f.exists() || f.length() <= 44L) {
                writeToneContourWav(tones.ifEmpty { listOf(ToneLevel.MID) }, f)
            }
            f
        }
        withContext(Dispatchers.Main) {
            exoPlayer.stop()
            exoPlayer.setMediaItem(MediaItem.fromUri(Uri.fromFile(file)))
            exoPlayer.playbackParameters = PlaybackParameters(1.0f)
            exoPlayer.prepare()
            exoPlayer.play()
            if (!spokenFallback.isNullOrBlank() && ttsReady) {
                tts?.language = Locale.US
                tts?.setSpeechRate(0.9f)
                tts?.speak(spokenFallback, TextToSpeech.QUEUE_FLUSH, null, "guide_$id")
            }
            _playbackState.value = _playbackState.value.copy(
                activePhraseId = id,
                isLoading = false
            )
        }
    }

    fun stop() {
        exoPlayer.stop()
        tts?.stop()
        _playbackState.value = _playbackState.value.copy(isPlaying = false, isLoading = false)
    }

    fun clearCache(): Int {
        val files = audioDir.listFiles() ?: return 0
        var deleted = 0
        files.forEach {
            if (it.delete()) deleted++
        }
        return deleted
    }

    fun release() {
        exoPlayer.release()
        tts?.shutdown()
        tts = null
    }

    private suspend fun trySynthesizeWithTts(phrase: PhraseItem, outFile: File): Boolean {
        val engine = tts ?: return false
        if (!ttsReady) return false

        val locale = when (phrase.languageId) {
            "sw" -> Locale("sw", "KE")
            "ar" -> Locale("ar")
            "fr" -> Locale.FRENCH
            else -> return false // Use clean tonal contour WAV for tonal languages not natively in Android TTS
        }

        val availability = engine.isLanguageAvailable(locale)
        if (availability < TextToSpeech.LANG_AVAILABLE) {
            return false
        }

        return withContext(Dispatchers.Main) {
            engine.language = locale
            val utteranceId = "utt_${phrase.id}_${System.currentTimeMillis()}"
            val deferred = CompletableDeferred<Boolean>()
            pendingUtterances[utteranceId] = deferred
            val result = engine.synthesizeToFile(
                phrase.nativeText,
                Bundle(),
                outFile,
                utteranceId
            )
            if (result != TextToSpeech.SUCCESS) {
                pendingUtterances.remove(utteranceId)
                return@withContext false
            }
            withTimeoutOrNull(2500L) { deferred.await() } ?: false
        }
    }

    /**
     * Generates a 44.1kHz 16-bit mono PCM WAV file with 200ms silence padding at start and end,
     * rendering warm marimba-like harmonic notes corresponding to the exact H/M/L tones.
     */
    private fun writeToneContourWav(tones: List<ToneLevel>, targetFile: File) {
        val sampleRate = 44100
        val padSamples = (sampleRate * 0.20).toInt() // ~200ms padding
        val syllableDurationSec = 0.26
        val gapSamples = (sampleRate * 0.06).toInt()
        val syllableSamples = (sampleRate * syllableDurationSec).toInt()

        val activeTones = tones.ifEmpty { listOf(ToneLevel.MID, ToneLevel.HIGH) }
        val totalSamples = padSamples * 2 +
            activeTones.size * syllableSamples +
            (activeTones.size - 1) * gapSamples

        val pcmData = ShortArray(totalSamples)
        var cursor = padSamples

        activeTones.forEachIndexed { idx, tone ->
            val baseFreq = when (tone) {
                ToneLevel.HIGH -> 523.25 // C5
                ToneLevel.MID -> 440.00  // A4
                ToneLevel.LOW -> 349.23  // F4
            }
            for (i in 0 until syllableSamples) {
                val t = i.toDouble() / sampleRate
                // Smooth attack + exponential marimba-like warm decay
                val attack = (i / (sampleRate * 0.015)).coerceAtMost(1.0)
                val decay = exp(-t * 5.2)
                val fundamental = sin(2.0 * PI * baseFreq * t)
                val secondHarmonic = 0.28 * sin(2.0 * PI * (baseFreq * 2.0) * t)
                val sampleVal = (fundamental + secondHarmonic) * attack * decay * 0.48
                pcmData[cursor + i] = (sampleVal * Short.MAX_VALUE).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    .toShort()
            }
            cursor += syllableSamples
            if (idx < activeTones.lastIndex) {
                cursor += gapSamples
            }
        }

        writeWavHeaderAndData(targetFile, pcmData, sampleRate)
    }

    private fun writeWavHeaderAndData(file: File, pcm: ShortArray, sampleRate: Int) {
        val dataSize = pcm.size * 2
        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put("RIFF".toByteArray(Charsets.US_ASCII))
            putInt(36 + dataSize)
            put("WAVE".toByteArray(Charsets.US_ASCII))
            put("fmt ".toByteArray(Charsets.US_ASCII))
            putInt(16) // PCM chunk size
            putShort(1) // PCM format
            putShort(1) // Mono
            putInt(sampleRate)
            putInt(sampleRate * 2) // byte rate
            putShort(2) // block align
            putShort(16) // bits per sample
            put("data".toByteArray(Charsets.US_ASCII))
            putInt(dataSize)
        }.array()

        val pcmBytes = ByteBuffer.allocate(dataSize).order(ByteOrder.LITTLE_ENDIAN)
        pcm.forEach { pcmBytes.putShort(it) }

        FileOutputStream(file).use { fos ->
            fos.write(header)
            fos.write(pcmBytes.array())
        }
    }
}
