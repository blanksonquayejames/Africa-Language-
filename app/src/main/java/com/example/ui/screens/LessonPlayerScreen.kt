package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.domain.model.ExerciseType
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.KenteAccentStrip
import com.example.ui.components.ToneContourPill
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonPlayerScreen(
    languageId: String,
    lessonId: String,
    viewModel: MainViewModel,
    onExit: () -> Unit
) {
    LaunchedEffect(languageId, lessonId) {
        viewModel.startLesson(languageId, lessonId)
    }

    val session by viewModel.lessonSession.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val userPrefs by viewModel.userPrefs.collectAsStateWithLifecycle()
    val savedPhrases by viewModel.savedPhrases.collectAsStateWithLifecycle()

    val savedIds = savedPhrases.map { it.phraseId }.toSet()
    val context = LocalContext.current

    var showHint by remember(session.currentIndex) { mutableStateOf(false) }
    var isListeningMic by remember { mutableStateOf(false) }

    val speechRecognizer = remember {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            SpeechRecognizer.createSpeechRecognizer(context)
        } else {
            null
        }
    }

    DisposableEffect(speechRecognizer) {
        onDispose {
            speechRecognizer?.destroy()
        }
    }

    val launchVoiceCapture: () -> Unit = {
        if (speechRecognizer != null) {
            speechRecognizer.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) { isListeningMic = true }
                override fun onBeginningOfSpeech() {}
                override fun onRmsChanged(rmsdB: Float) {}
                override fun onBufferReceived(buffer: ByteArray?) {}
                override fun onEndOfSpeech() { isListeningMic = false }
                override fun onError(error: Int) {
                    isListeningMic = false
                    viewModel.updateSpokenTranscript("Audio practiced (device speech engine unavailable offline)")
                    viewModel.markSpeakPracticeCompleted()
                }
                override fun onResults(results: Bundle?) {
                    isListeningMic = false
                    val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val heard = matches?.firstOrNull().orEmpty()
                    viewModel.updateSpokenTranscript(
                        if (heard.isNotBlank()) "Heard: \"$heard\"" else "Spoken practice recorded!"
                    )
                    viewModel.markSpeakPracticeCompleted()
                }
                override fun onPartialResults(partialResults: Bundle?) {}
                override fun onEvent(eventType: Int, params: Bundle?) {}
            })
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
            }
            try {
                speechRecognizer.startListening(intent)
            } catch (_: Exception) {
                isListeningMic = false
                viewModel.markSpeakPracticeCompleted()
            }
        } else {
            viewModel.updateSpokenTranscript("Practiced aloud with tonal guide")
            viewModel.markSpeakPracticeCompleted()
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.markMicPermissionDenied(false)
            launchVoiceCapture()
        } else {
            viewModel.markMicPermissionDenied(true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val lesson = session.lesson
                    val total = (lesson?.exercises?.size ?: 1).coerceAtLeast(1)
                    val progress = if (session.isCompleted) 1f
                    else (session.currentIndex.toFloat() / total.toFloat())
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${session.language?.name ?: ""} • ${lesson?.title ?: ""}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onExit,
                        modifier = Modifier.testTag("lesson_close_button")
                    ) {
                        Icon(Icons.Filled.Close, contentDescription = "Close lesson")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (session.isCompleted) {
                val total = (session.lesson?.exercises?.size ?: 1).coerceAtLeast(1)
                val accuracy = ((session.correctCount * 100) / total).coerceIn(0, 100)
                LessonCompleteView(
                    languageName = session.language?.name ?: "",
                    lessonTitle = session.lesson?.title ?: "",
                    xpEarned = session.lesson?.xpReward ?: 25,
                    accuracyPercent = accuracy,
                    onDone = onExit
                )
            } else {
                val exercise = session.currentExercise
                if (exercise != null) {
                    val phrase = exercise.targetPhrase
                    val isSaved = phrase.id in savedIds

                    Column(
                        modifier = Modifier
                            .widthIn(max = 700.dp)
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = exercise.type.label.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "Exercise ${session.currentIndex + 1} of ${session.lesson?.exercises?.size ?: 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = exercise.prompt,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        // Target Phrase Card with Media3 Audio & Bookmark
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        AudioPlayButton(
                                            isPlaying = audioState.isPlaying && audioState.activePhraseId == phrase.id,
                                            onClick = { viewModel.playPhrase(phrase) },
                                            modifier = Modifier.testTag("lesson_play_audio")
                                        )
                                        Column {
                                            if (exercise.type != ExerciseType.LISTEN_MATCH || session.isAnswerChecked) {
                                                Text(
                                                    text = phrase.nativeText,
                                                    style = MaterialTheme.typography.titleLarge,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            } else {
                                                Text(
                                                    text = "Tap audio to listen (${phrase.dialectTag})",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            Text(
                                                text = "/${phrase.phoneticGuide}/",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = { viewModel.toggleBookmarkPhrase(phrase, isSaved) },
                                        modifier = Modifier.testTag("lesson_bookmark_button")
                                    ) {
                                        Icon(
                                            imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                            contentDescription = stringResource(R.string.cd_bookmark_phrase),
                                            tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ToneContourPill(tones = phrase.tonePattern)

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        FilterChip(
                                            selected = userPrefs.slowPlaybackDefault,
                                            onClick = {
                                                val next = !userPrefs.slowPlaybackDefault
                                                viewModel.toggleSlowPlayback(next)
                                                viewModel.playPhrase(phrase, slowOverride = next)
                                            },
                                            modifier = Modifier.testTag("lesson_slow_toggle"),
                                            leadingIcon = {
                                                Icon(
                                                    Icons.Filled.SlowMotionVideo,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            },
                                            label = { Text("0.75x") }
                                        )
                                        TextButton(
                                            onClick = { showHint = !showHint },
                                            modifier = Modifier.testTag("lesson_hint_button")
                                        ) {
                                            Icon(
                                                Icons.Filled.Lightbulb,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Hint")
                                        }
                                    }
                                }

                                AnimatedVisibility(visible = showHint) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(
                                            text = "Hint: ${exercise.hint} • ${phrase.literalBreakdown}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                            KenteAccentStrip()
                        }

                        // Exercise Interaction Area
                        if (exercise.type == ExerciseType.SPEAK_PHRASE) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = "Speak & Match Tone Contour",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "Meaning: ${phrase.englishMeaning}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Button(
                                            onClick = {
                                                val hasPerm = ContextCompat.checkSelfPermission(
                                                    context,
                                                    Manifest.permission.RECORD_AUDIO
                                                ) == PackageManager.PERMISSION_GRANTED
                                                if (hasPerm) {
                                                    launchVoiceCapture()
                                                } else {
                                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                                }
                                            },
                                            enabled = !session.isAnswerChecked,
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("speak_mic_button"),
                                            shape = RoundedCornerShape(14.dp)
                                        ) {
                                            Icon(Icons.Filled.Mic, contentDescription = null)
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(if (isListeningMic) "Listening…" else "Record Voice")
                                        }

                                        OutlinedButton(
                                            onClick = { viewModel.markSpeakPracticeCompleted() },
                                            enabled = !session.isAnswerChecked,
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("speak_mark_practiced"),
                                            shape = RoundedCornerShape(14.dp)
                                        ) {
                                            Text("Self-Check Done")
                                        }
                                    }

                                    if (session.micPermissionDenied) {
                                        Text(
                                            text = "Microphone permission was declined — use 'Self-Check Done' after listening to the tonal guide.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (session.spokenTranscript.isNotBlank()) {
                                        Text(
                                            text = session.spokenTranscript,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                }
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                exercise.options.forEachIndexed { idx, option ->
                                    val isSelected = session.selectedOption == option
                                    val isCorrectOption = option == exercise.correctOption

                                    val borderColor = when {
                                        session.isAnswerChecked && isCorrectOption -> MaterialTheme.colorScheme.tertiary
                                        session.isAnswerChecked && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.error
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        else -> MaterialTheme.colorScheme.outlineVariant
                                    }
                                    val bgColor = when {
                                        session.isAnswerChecked && isCorrectOption -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                                        session.isAnswerChecked && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                                        isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                        else -> MaterialTheme.colorScheme.surface
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = bgColor,
                                        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable(enabled = !session.isAnswerChecked) {
                                                viewModel.selectExerciseOption(option)
                                            }
                                            .testTag("exercise_option_$idx")
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(16.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = option,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            if (session.isAnswerChecked && isCorrectOption) {
                                                Icon(
                                                    Icons.Filled.CheckCircle,
                                                    contentDescription = "Correct",
                                                    tint = MaterialTheme.colorScheme.tertiary
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Feedback & Cultural Note
                        AnimatedVisibility(visible = session.isAnswerChecked) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (session.isAnswerCorrect)
                                    MaterialTheme.colorScheme.tertiaryContainer
                                else
                                    MaterialTheme.colorScheme.errorContainer
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = if (session.isAnswerCorrect)
                                            "Ayekoo / Hongera! Well done!"
                                        else
                                            "Correct answer: ${exercise.correctOption}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (session.isAnswerCorrect)
                                            MaterialTheme.colorScheme.onTertiaryContainer
                                        else
                                            MaterialTheme.colorScheme.onErrorContainer
                                    )
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            Icons.Filled.Info,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "Cultural Note: ${phrase.culturalNote}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        if (!session.isAnswerChecked) {
                            if (exercise.type != ExerciseType.SPEAK_PHRASE) {
                                Button(
                                    onClick = { viewModel.checkCurrentAnswer() },
                                    enabled = session.selectedOption != null,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("lesson_check_button"),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Text("Check Answer", style = MaterialTheme.typography.titleMedium)
                                }
                            }
                        } else {
                            Button(
                                onClick = { viewModel.advanceExercise() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("lesson_continue_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (session.isAnswerCorrect)
                                        MaterialTheme.colorScheme.tertiary
                                    else
                                        MaterialTheme.colorScheme.primary
                                )
                            ) {
                                val isLast = session.currentIndex >= ((session.lesson?.exercises?.size ?: 1) - 1)
                                Text(
                                    text = if (isLast) "Finish Lesson" else "Continue",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonCompleteView(
    languageName: String,
    lessonTitle: String,
    xpEarned: Int,
    accuracyPercent: Int,
    onDone: () -> Unit
) {
    Column(
        modifier = Modifier
            .widthIn(max = 520.dp)
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer,
            modifier = Modifier.size(96.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = "Lesson complete trophy",
                    tint = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.size(52.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Lesson Complete!",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "$languageName — $lessonTitle",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("+$xpEarned XP", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                    Text("Saved to Offline Queue", style = MaterialTheme.typography.labelSmall)
                }
            }
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("$accuracyPercent%", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.tertiary)
                    Text("Accuracy", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
        Button(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("lesson_finish_button"),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Back to Language Hub", style = MaterialTheme.typography.titleMedium)
        }
    }
}
