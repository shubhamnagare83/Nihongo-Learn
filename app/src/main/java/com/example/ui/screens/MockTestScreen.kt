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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.MockAndRenshuuBank
import com.example.data.model.JlptLevel
import com.example.data.model.QuizQuestion
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.ProgressRing
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess
import com.example.ui.theme.ToriiRed
import kotlinx.coroutines.delay

@Composable
fun MockTestScreen(
    level: JlptLevel,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onSaveMockResult: (JlptLevel, Int, Int, Int, Int, Int, Int, Int) -> Unit
) {
    val totalTimeSec = if (level == JlptLevel.N5) 12 * 60 else 15 * 60
    var started by remember(level) { mutableStateOf(false) }
    var submitted by remember(level) { mutableStateOf(false) }
    var sessionSeed by remember { mutableIntStateOf(0) }
    val questions = remember(level, sessionSeed) { MockAndRenshuuBank.buildMockExam(level) }
    val answers = remember(level, sessionSeed) { mutableStateMapOf<Int, Int>() }
    var secondsLeft by remember(level, sessionSeed) { mutableIntStateOf(totalTimeSec) }

    LaunchedEffect(started, submitted, sessionSeed) {
        if (started && !submitted) {
            while (secondsLeft > 0) {
                delay(1000L)
                secondsLeft--
            }
            if (!submitted) {
                submitted = true
                saveMockBreakdown(level, questions, answers, totalTimeSec - secondsLeft, onSaveMockResult)
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "JLPT ${level.name} Mock",
            subtitle = "Vocab · Grammar · Reading · Listening",
            level = level,
            onBack = onBack,
            onLevelChange = { if (!started || submitted) onLevelChange(it) }
        )

        if (!started) {
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(22.dp)) {
                        Text("模擬試験 · ${level.name}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondaryContainer)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Timed JLPT ${level.name} Simulation", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            "${questions.size} questions · ${totalTimeSec / 60} minutes · Pass mark: 60%. All scores and section breakdowns are saved to your Progress Tracker.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.84f)
                        )
                    }
                }
                SectionPillInfo("Vocabulary & Kanji", "4 questions")
                SectionPillInfo("Grammar Usage", "4 questions")
                SectionPillInfo("Reading Comprehension", "${questions.count { it.section == "READING" }} questions")
                SectionPillInfo("Listening Audio (TTS)", "${questions.count { it.section == "LISTENING" }} questions")
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = { started = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier.fillMaxWidth().height(56.dp).testTag("mock_start_button")
                ) {
                    Text("Start ${level.name} Mock Exam", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            }
            return@Column
        }

        if (submitted) {
            val vocabScore = sectionScore(questions, answers, "VOCAB")
            val grammarScore = sectionScore(questions, answers, "GRAMMAR")
            val readingScore = sectionScore(questions, answers, "READING")
            val listeningScore = sectionScore(questions, answers, "LISTENING")
            val totalScore = vocabScore + grammarScore + readingScore + listeningScore
            val pct = (totalScore.toFloat() / questions.size.coerceAtLeast(1)).coerceIn(0f, 1f)
            val passed = pct >= 0.6f

            LazyColumn(
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    ProgressRing(
                        progress = pct,
                        color = if (passed) MatchaSuccess else ToriiRed,
                        size = 112.dp,
                        strokeWidth = 10.dp,
                        centerText = "${(pct * 100).toInt()}%"
                    )
                }
                item {
                    Text(
                        text = if (passed) "合格! Passed ${level.name} Mock" else "Keep Practicing — Almost There!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (passed) MatchaSuccess else ToriiRed,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Score: $totalScore / ${questions.size} · Time used: ${(totalTimeSec - secondsLeft) / 60}m ${(totalTimeSec - secondsLeft) % 60}s",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        SectionPillInfo("Vocabulary", "$vocabScore / ${questions.count { it.section == "VOCAB" }}")
                        SectionPillInfo("Grammar", "$grammarScore / ${questions.count { it.section == "GRAMMAR" }}")
                        SectionPillInfo("Reading", "$readingScore / ${questions.count { it.section == "READING" }}")
                        SectionPillInfo("Listening", "$listeningScore / ${questions.count { it.section == "LISTENING" }}")
                    }
                }
                item {
                    Button(
                        onClick = {
                            sessionSeed++
                            started = false
                            submitted = false
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Text("Take Another Mock Exam")
                    }
                }
            }
            return@Column
        }

        // Timer bar
        val mins = secondsLeft / 60
        val secs = secondsLeft % 60
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Timer, contentDescription = "Time remaining", tint = MaterialTheme.colorScheme.secondary)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = String.format("%02d:%02d", mins, secs),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (secondsLeft < 60) ToriiRed else MaterialTheme.colorScheme.onSurface
                    )
                }
                Text("Answered ${answers.size} / ${questions.size}", style = MaterialTheme.typography.labelLarge)
            }
        }
        LinearProgressIndicator(
            progress = { answers.size.toFloat() / questions.size.coerceAtLeast(1) },
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.fillMaxWidth().height(4.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(questions.size) { index ->
                val q = questions[index]
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Q${index + 1} · ${q.section}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            if (q.audioScript.isNotBlank()) {
                                Row {
                                    AudioPlayButton(onClick = { onSpeak(q.audioScript, false) }, contentDescription = "Play normal")
                                    OutlinedButton(onClick = { onSpeak(q.audioScript, true) }) { Text("0.65x") }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(q.prompt, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        if (q.japaneseText.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(q.japaneseText, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        q.options.forEachIndexed { optIdx, opt ->
                            val picked = answers[index] == optIdx
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (picked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    1.dp,
                                    if (picked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                                    .clickable { answers[index] = optIdx }
                            ) {
                                Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                            }
                        }
                    }
                }
            }
            item {
                Button(
                    onClick = {
                        submitted = true
                        saveMockBreakdown(level, questions, answers, totalTimeSec - secondsLeft, onSaveMockResult)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier.fillMaxWidth().height(54.dp).testTag("mock_submit_button")
                ) {
                    Text("Submit Mock Exam", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

private fun sectionScore(questions: List<QuizQuestion>, answers: Map<Int, Int>, section: String): Int =
    questions.withIndex().count { (idx, q) -> q.section == section && answers[idx] == q.answerIndex }

private fun saveMockBreakdown(
    level: JlptLevel,
    questions: List<QuizQuestion>,
    answers: Map<Int, Int>,
    durationSec: Int,
    onSave: (JlptLevel, Int, Int, Int, Int, Int, Int, Int) -> Unit
) {
    val v = sectionScore(questions, answers, "VOCAB")
    val g = sectionScore(questions, answers, "GRAMMAR")
    val r = sectionScore(questions, answers, "READING")
    val l = sectionScore(questions, answers, "LISTENING")
    onSave(level, v + g + r + l, questions.size, v, g, r, l, durationSec)
}

@Composable
private fun SectionPillInfo(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(label, style = MaterialTheme.typography.titleSmall)
            Text(value, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        }
    }
}
