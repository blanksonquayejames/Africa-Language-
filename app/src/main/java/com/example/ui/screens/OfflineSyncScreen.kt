package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.FolderZip
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.catalog.AfricanLanguagesCatalog
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.formatBytesReadable
import com.example.ui.viewmodel.MainViewModel

@Composable
fun OfflineSyncScreen(
    viewModel: MainViewModel,
    onOpenLanguageHub: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Offline & Sync, 1 = Saved Phrasebook

    val downloadedModules by viewModel.downloadedModules.collectAsStateWithLifecycle()
    val downloadingIds by viewModel.downloadingModuleIds.collectAsStateWithLifecycle()
    val savedPhrases by viewModel.savedPhrases.collectAsStateWithLifecycle()
    val syncQueue by viewModel.syncQueue.collectAsStateWithLifecycle()
    val userPrefs by viewModel.userPrefs.collectAsStateWithLifecycle()
    val offlineStats by viewModel.offlineStats.collectAsStateWithLifecycle()
    val isSyncing by viewModel.isSyncing.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()

    var serverUrlInput by remember(userPrefs.phpServerUrl) { mutableStateOf(userPrefs.phpServerUrl) }

    val pendingEventsCount = syncQueue.count { !it.synced }
    val allModules = viewModel.getAllModules()
    val downloadedIds = downloadedModules.map { it.moduleId }.toSet()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Offline Storage & Sync",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            modifier = Modifier.testTag("tab_offline_storage"),
                            icon = { Icon(Icons.Filled.Storage, contentDescription = null, modifier = Modifier.size(18.dp)) }
                        ) {
                            Text("Offline & Sync")
                        }
                        SegmentedButton(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            modifier = Modifier.testTag("tab_saved_phrases"),
                            icon = { Icon(Icons.Filled.Bookmark, contentDescription = null, modifier = Modifier.size(18.dp)) }
                        ) {
                            Text("Phrasebook (${savedPhrases.size})")
                        }
                    }
                }
            }

            if (selectedTab == 0) {
                // Local Cache & Sync Queue Summary
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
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
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.FolderZip,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Column {
                                        Text("Cache-First /uploads/audio/ Store", style = MaterialTheme.typography.titleMedium)
                                        Text(
                                            text = "${offlineStats.cachedAudioFiles} cached audio files • ${formatBytesReadable(offlineStats.cachedBytes)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (offlineStats.cachedAudioFiles > 0) {
                                    OutlinedButton(
                                        onClick = { viewModel.clearAudioCache() },
                                        modifier = Modifier.testTag("clear_audio_cache_button")
                                    ) {
                                        Text("Clear")
                                    }
                                }
                            }

                            Surface(
                                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Offline Progress Queue", style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            text = "$pendingEventsCount pending",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text(
                                        text = userPrefs.lastSyncMessage,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    OutlinedTextField(
                                        value = serverUrlInput,
                                        onValueChange = {
                                            serverUrlInput = it
                                            viewModel.savePhpServerUrl(it)
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("php_server_url_input"),
                                        label = { Text("Optional Self-Hosted PHP Server URL") },
                                        placeholder = { Text("https://example.com/afrilingo/") },
                                        singleLine = true,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    Button(
                                        onClick = { viewModel.syncNow() },
                                        enabled = !isSyncing,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sync_now_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        if (isSyncing) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("Syncing…")
                                        } else {
                                            Icon(Icons.Filled.CloudSync, contentDescription = null)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("Sync Queued Progress")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Downloaded Offline Modules
                item {
                    Text(
                        text = "Downloaded Modules (${downloadedModules.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                if (downloadedModules.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                        ) {
                            Text(
                                text = "No modules downloaded yet. Tap Download below to save audio & lessons for zero-connectivity study.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                } else {
                    items(downloadedModules, key = { it.moduleId }) { mod ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Filled.OfflinePin, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(mod.title, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        "${mod.audioFilesCount} audio files • ${formatBytesReadable(mod.sizeBytes)}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                IconButton(
                                    onClick = { viewModel.removeOfflineModule(mod.moduleId) },
                                    modifier = Modifier.testTag("remove_offline_${mod.moduleId}")
                                ) {
                                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove offline module")
                                }
                            }
                        }
                    }
                }

                // Available Modules for Quick Download
                item {
                    Text(
                        text = "Available Course Packs",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                items(allModules.filter { it.id !in downloadedIds }, key = { it.id }) { module ->
                    val lang = AfricanLanguagesCatalog.getLanguageById(module.languageId)
                    val isDownloading = module.id in downloadingIds
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${lang.name} • ${module.title}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "${module.lessons.size} lesson(s) • ${lang.routingProvider.label}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            OutlinedButton(
                                onClick = { viewModel.downloadModule(module) },
                                enabled = !isDownloading,
                                modifier = Modifier.testTag("offline_pack_download_${module.id}")
                            ) {
                                if (isDownloading) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                } else {
                                    Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Save")
                                }
                            }
                        }
                    }
                }
            } else {
                // Saved Phrasebook Tab
                if (savedPhrases.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Bookmark,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(36.dp)
                                )
                                Text(
                                    text = "Your Phrasebook is empty",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Tap the bookmark icon during any lesson to save phrases with tone notes and audio.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(savedPhrases, key = { it.phraseId }) { saved ->
                        val lang = AfricanLanguagesCatalog.getLanguageById(saved.languageId)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                AudioPlayButton(
                                    isPlaying = audioState.isPlaying && audioState.activePhraseId == saved.phraseId,
                                    onClick = { viewModel.playSavedPhrase(saved) }
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lang.name.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(saved.nativeText, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = "${saved.englishMeaning} • /${saved.phoneticGuide}/",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (saved.culturalNote.isNotBlank()) {
                                        Text(
                                            text = saved.culturalNote,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                IconButton(onClick = { viewModel.removeSavedPhrase(saved.phraseId) }) {
                                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove saved phrase")
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}
