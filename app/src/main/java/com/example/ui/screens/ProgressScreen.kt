package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.OfflinePackEntity
import com.example.data.model.DailyHistory
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.data.model.MockResult
import com.example.data.model.ThemeMode
import com.example.data.model.UserProfile
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.SectionTitle
import com.example.ui.theme.IndigoN4
import com.example.ui.theme.MatchaSuccess
import com.example.ui.theme.ToriiRed

@Composable
fun ProgressScreen(
    profile: UserProfile?,
    progressList: List<LearningProgress>,
    mockResults: List<MockResult>,
    dailyHistory: List<DailyHistory>,
    offlinePacks: List<OfflinePackEntity>,
    onUpdatePreferences: (Int?, ThemeMode?, Boolean?, Int?) -> Unit,
    onDownloadPack: (JlptLevel) -> Unit,
    onRemovePack: (String) -> Unit,
    onSignOut: () -> Unit
) {
    val wordsLearned = progressList.count { it.itemType == ItemType.VOCAB.name && it.mastery >= 1L }
    val kanjiMastered = progressList.count { it.itemType == ItemType.KANJI.name && it.mastery >= 3L }
    val grammarCompleted = progressList.count { it.itemType == ItemType.GRAMMAR.name && it.mastery >= 1L }
    val weakTopics = progressList.filter { it.weak }

    val themeMode = ThemeMode.fromRaw(profile?.darkThemeMode)
    val reminderEnabled = profile?.reminderEnabled ?: true
    var goalSlider by remember(profile?.dailyGoal) { mutableFloatStateOf((profile?.dailyGoal ?: 20L).toFloat()) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text("Progress & Settings", style = MaterialTheme.typography.headlineLarge)
                    Text(profile?.displayName ?: "Learner", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                }
                OutlinedButton(
                    onClick = onSignOut,
                    modifier = Modifier.testTag("sign_out_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Sign out")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Sign Out")
                }
            }
        }

        // Totals
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatChip("Words Learned", wordsLearned.toString(), ToriiRed, Modifier.weight(1f))
                StatChip("Kanji Mastered", kanjiMastered.toString(), IndigoN4, Modifier.weight(1f))
                StatChip("Grammar Done", grammarCompleted.toString(), MatchaSuccess, Modifier.weight(1f))
            }
        }

        // Daily Study History Bar Chart
        item {
            SectionTitle(title = "Daily Study Activity", trailing = "${dailyHistory.size} days logged")
            Spacer(modifier = Modifier.height(8.dp))
            if (dailyHistory.isEmpty()) {
                EmptyStateCard("No study history yet", "Complete flashcards, kanji reviews, or quizzes to see your real daily chart.")
            } else {
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val ordered = dailyHistory.reversed().takeLast(7)
                    val maxVal = ordered.maxOfOrNull { (it.wordsReviewed + it.kanjiReviewed + it.grammarReviewed + it.quizzesCompleted).toInt() }?.coerceAtLeast(1) ?: 1
                    Column(modifier = Modifier.padding(16.dp)) {
                        val barColor = MaterialTheme.colorScheme.secondary
                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                        ) {
                            val slotW = size.width / ordered.size.coerceAtLeast(1)
                            val barW = slotW * 0.56f
                            ordered.forEachIndexed { idx, h ->
                                val total = (h.wordsReviewed + h.kanjiReviewed + h.grammarReviewed + h.quizzesCompleted).toFloat()
                                val frac = (total / maxVal).coerceIn(0.06f, 1f)
                                val x = idx * slotW + (slotW - barW) / 2f
                                drawRoundRect(
                                    color = trackColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(barW, size.height),
                                    cornerRadius = CornerRadius(12f, 12f)
                                )
                                val bh = size.height * frac
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, size.height - bh),
                                    size = Size(barW, bh),
                                    cornerRadius = CornerRadius(12f, 12f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            ordered.forEach {
                                Text(it.dateKey.takeLast(5), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        // Weak Topics
        item {
            SectionTitle(title = "Weak Topics to Revise", trailing = "${weakTopics.size} flagged")
        }
        if (weakTopics.isEmpty()) {
            item {
                EmptyStateCard("All clear!", "No weak items right now. Any missed quiz or flashcard item appears here.")
            }
        } else {
            items(weakTopics.take(5), key = { it.id }) { item ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text("${item.level} · ${item.itemType} (${item.id})", style = MaterialTheme.typography.titleSmall)
                        Text("${item.wrongCount} misses", style = MaterialTheme.typography.labelSmall, color = ToriiRed)
                    }
                }
            }
        }

        // Mock Exam History
        item {
            SectionTitle(title = "Recent Mock & Renshuu Scores", trailing = "${mockResults.size} saved")
        }
        if (mockResults.isEmpty()) {
            item {
                EmptyStateCard("No exam results yet", "Take a Renshuu drill or Mock Exam to track your progress.")
            }
        } else {
            items(mockResults.take(5), key = { it.id }) { res ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Column {
                            Text("${res.level} · ${res.examType.replace("_", " ")}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("V:${res.vocabScore} G:${res.grammarScore} R:${res.readingScore} L:${res.listeningScore}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            text = "${res.score}/${res.totalQuestions}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (res.passed) MatchaSuccess else ToriiRed
                        )
                    }
                }
            }
        }

        // Offline Lesson Packs
        item {
            SectionTitle(title = "Offline Lesson Packs", trailing = "Room Cache")
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                JlptLevel.entries.forEach { lvl ->
                    val saved = offlinePacks.firstOrNull { it.level == lvl.name }
                    if (saved == null) {
                        Button(
                            onClick = { onDownloadPack(lvl) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.Download, contentDescription = "Download ${lvl.name}")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Save ${lvl.name}")
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onRemovePack(saved.packId) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove ${lvl.name}")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("${lvl.name} Saved")
                        }
                    }
                }
            }
        }

        // Theme & Study Preferences
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Appearance & Goals", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ThemeMode.entries.forEach { mode ->
                            FilterChip(
                                selected = themeMode == mode,
                                onClick = { onUpdatePreferences(null, mode, null, null) },
                                label = { Text(mode.label) }
                            )
                        }
                    }
                    Column {
                        Text("Daily Goal: ${goalSlider.toInt()} items / day", style = MaterialTheme.typography.titleSmall)
                        Slider(
                            value = goalSlider,
                            onValueChange = { goalSlider = it },
                            onValueChangeFinished = { onUpdatePreferences(goalSlider.toInt(), null, null, null) },
                            valueRange = 5f..60f,
                            steps = 10
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text("Daily Revision Reminder", style = MaterialTheme.typography.titleSmall)
                            Text("Keep your streak alive at ${profile?.reminderHour ?: 20}:00", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = reminderEnabled,
                            onCheckedChange = { onUpdatePreferences(null, null, it, null) }
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(18.dp)) }
    }
}

@Composable
private fun StatChip(label: String, value: String, accent: Color, modifier: Modifier = Modifier) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium, color = accent, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
