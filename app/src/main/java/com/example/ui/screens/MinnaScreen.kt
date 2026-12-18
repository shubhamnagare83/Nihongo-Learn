package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.MinnaLesson
import com.example.data.content.MinnaNoNihongoData
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess

@Composable
fun MinnaScreen(
    level: JlptLevel,
    progressList: List<LearningProgress>,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onMarkLessonComplete: (MinnaLesson) -> Unit,
    onAskSenseiLesson: (MinnaLesson) -> Unit
) {
    var search by remember { mutableStateOf("") }
    val lessons = remember(level) { MinnaNoNihongoData.byLevel(level) }
    val completedSet = remember(progressList) {
        progressList
            .filter { it.itemType == ItemType.GRAMMAR.name && it.mastery >= 1L }
            .map { it.id.removePrefix("grammar_") }
            .toSet()
    }
    val completedCount = lessons.count { completedSet.contains(it.progressId) }
    val filtered = remember(lessons, search) {
        val q = search.trim()
        if (q.isEmpty()) lessons
        else lessons.filter {
            it.titleEn.contains(q, true) ||
                it.titleMr.contains(q, true) ||
                it.corePattern.contains(q, true) ||
                "lesson ${it.number}".contains(q, true) ||
                it.number.toString() == q
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Minna no Nihongo",
            subtitle = if (level == JlptLevel.N5) "Shokyu I · Lessons 1–25" else "Shokyu II · Lessons 26–50",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )

        // Course Progress Card
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Text(
                            text = "みんなの日本語 · ${if (level == JlptLevel.N5) "初級 I" else "初級 II"}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        )
                        Text(
                            text = "$completedCount / ${lessons.size} Chapters Completed",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondary) {
                        Text(
                            text = "${((completedCount.toFloat() / lessons.size.coerceAtLeast(1)) * 100).toInt()}%",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { completedCount.toFloat() / lessons.size.coerceAtLeast(1).toFloat() },
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            placeholder = { Text("Search chapter number, topic, pattern...") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search lessons") },
            trailingIcon = {
                if (search.isNotEmpty()) {
                    IconButton(onClick = { search = "" }) {
                        Icon(Icons.Filled.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("minna_search_input")
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.padding(16.dp)) {
                EmptyStateCard(title = "No chapter found", tip = "Try searching a lesson number from ${if (level == JlptLevel.N5) "1 to 25" else "26 to 50"}.")
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.number }) { lesson ->
                    MinnaLessonCard(
                        lesson = lesson,
                        completed = completedSet.contains(lesson.progressId),
                        onSpeak = onSpeak,
                        onMarkComplete = { onMarkLessonComplete(lesson) },
                        onAskSensei = { onAskSenseiLesson(lesson) }
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MinnaLessonCard(
    lesson: MinnaLesson,
    completed: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onMarkComplete: () -> Unit,
    onAskSensei: () -> Unit
) {
    var expanded by remember(lesson.number) { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (completed) MatchaSuccess.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .testTag("minna_lesson_${lesson.number}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (completed) MatchaSuccess.copy(alpha = 0.14f)
                            else MaterialTheme.colorScheme.primaryContainer
                        )
                ) {
                    Text(
                        text = "L${lesson.number}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (completed) MatchaSuccess else MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = lesson.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${lesson.titleJp} · ${lesson.titleMr}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (completed) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Lesson completed",
                        tint = MatchaSuccess,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("BUNKEI (Core Pattern)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(lesson.corePattern, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(lesson.patternMeaningEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    MarathiBadge(text = lesson.patternMeaningMr)

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("REIBUN (Example)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(lesson.exampleJp, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(lesson.exampleRomaji, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(lesson.exampleEn, style = MaterialTheme.typography.bodySmall)
                                Text(lesson.exampleMr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                            }
                            AudioPlayButton(onClick = { onSpeak(lesson.exampleJp, false) })
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        lesson.keyVocab.forEach { v ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Text(v, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp))
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = onAskSensei,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = "Drill with Sensei", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Drill L${lesson.number}")
                        }
                        Button(
                            onClick = onMarkComplete,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (completed) MatchaSuccess else MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (completed) "Reviewed ✓" else "Mark Done")
                        }
                    }
                }
            }
        }
    }
}
