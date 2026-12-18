package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CurriculumCatalog
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.ListeningLesson
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingPassage
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess

@Composable
fun ReadingScreen(
    level: JlptLevel,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onReview: (String, ItemType, Boolean) -> Unit
) {
    val passages = remember(level) { CurriculumCatalog.readings(level) }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Reading",
            subtitle = "${passages.size} ${level.name} short stories · EN + मराठी",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(passages, key = { it.id }) { passage ->
                ReadingCard(passage, onSpeak) { ok ->
                    onReview(passage.id, ItemType.READING, ok)
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ReadingCard(
    passage: ReadingPassage,
    onSpeak: (String, Boolean) -> Unit,
    onAnswered: (Boolean) -> Unit
) {
    var showEn by remember { mutableStateOf(false) }
    var showMr by remember { mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(passage.titleJp, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text("${passage.titleEn} · ${passage.titleMr}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                AudioPlayButton(onClick = { onSpeak(passage.japaneseBody, false) }, contentDescription = "Read story aloud")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = passage.japaneseBody,
                    fontSize = 18.sp,
                    lineHeight = 28.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { showEn = !showEn }) { Text(if (showEn) "Hide EN" else "English") }
                TextButton(onClick = { showMr = !showMr }) { Text(if (showMr) "Hide मराठी" else "मराठी") }
                TextButton(onClick = { onSpeak(passage.japaneseBody, true) }) { Text("Slow Audio") }
            }
            if (showEn) {
                Text(passage.englishTranslation, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(6.dp))
            }
            if (showMr) {
                MarathiBadge(text = passage.marathiTranslation)
                Spacer(modifier = Modifier.height(8.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Comprehension Check", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            passage.questions.forEach { q ->
                InlineQuestionBlock(q, onAnswered)
            }
        }
    }
}

@Composable
fun ListeningScreen(
    level: JlptLevel,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onStopAudio: () -> Unit,
    onReview: (String, ItemType, Boolean) -> Unit
) {
    val lessons = remember(level) { CurriculumCatalog.listenings(level) }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Listening",
            subtitle = "${lessons.size} ${level.name} dialogues · Slow & Normal audio",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(lessons, key = { it.id }) { lesson ->
                ListeningCard(lesson, onSpeak, onStopAudio) { ok ->
                    onReview(lesson.id, ItemType.LISTENING, ok)
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ListeningCard(
    lesson: ListeningLesson,
    onSpeak: (String, Boolean) -> Unit,
    onStopAudio: () -> Unit,
    onAnswered: (Boolean) -> Unit
) {
    var showTranscript by remember { mutableStateOf(false) }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(lesson.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("${lesson.titleMr} · ${lesson.speakers}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(lesson.scenario, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { onSpeak(lesson.japaneseScript, false) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.weight(1f).testTag("listen_normal_${lesson.id}")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = "Normal speed")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("1.0x")
                }
                Button(
                    onClick = { onSpeak(lesson.japaneseScript, true) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier.weight(1f).testTag("listen_slow_${lesson.id}")
                ) {
                    Icon(Icons.Filled.SlowMotionVideo, contentDescription = "Slow speed")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("0.65x")
                }
                OutlinedButton(onClick = onStopAudio) {
                    Icon(Icons.Filled.Stop, contentDescription = "Stop audio")
                }
            }
            TextButton(onClick = { showTranscript = !showTranscript }) {
                Text(if (showTranscript) "Hide Transcript" else "Show Transcript & Translations")
            }
            if (showTranscript) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(lesson.japaneseScript, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                        Text(lesson.englishScript, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        MarathiBadge(text = lesson.marathiScript)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
            Text("Listening Comprehension", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            lesson.questions.forEach { q ->
                InlineQuestionBlock(q, onAnswered)
            }
        }
    }
}

@Composable
private fun InlineQuestionBlock(q: QuizQuestion, onAnswered: (Boolean) -> Unit) {
    var selected by remember(q.id) { mutableStateOf<Int?>(null) }
    Column(modifier = Modifier.padding(top = 8.dp)) {
        Text(q.prompt, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(4.dp))
        q.options.forEachIndexed { idx, opt ->
            val bg = when {
                selected == null -> MaterialTheme.colorScheme.surface
                idx == q.answerIndex -> MatchaSuccess.copy(alpha = 0.2f)
                idx == selected -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surface
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = bg,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .clickable(enabled = selected == null) {
                        selected = idx
                        onAnswered(idx == q.answerIndex)
                    }
            ) {
                Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(11.dp))
            }
        }
        if (selected != null) {
            Text(q.explanationEn, style = MaterialTheme.typography.bodySmall, color = MatchaSuccess, modifier = Modifier.padding(top = 4.dp))
            if (q.explanationMr.isNotBlank()) {
                Text(q.explanationMr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}
