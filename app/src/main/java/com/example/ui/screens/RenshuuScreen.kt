package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess

private enum class RenshuuMode(val title: String, val examType: String) {
    VOCAB("Vocab MCQ", "RENSHUU_VOCAB"),
    KANJI("Kanji MCQ", "RENSHUU_KANJI"),
    GRAMMAR("Grammar MCQ", "RENSHUU_GRAMMAR"),
    FILL("Fill Blanks", "RENSHUU_GRAMMAR"),
    SENTENCE("Sentences", "RENSHUU_SENTENCE"),
    TRANSLATION("Marathi", "RENSHUU_TRANSLATION")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RenshuuScreen(
    level: JlptLevel,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onSaveScore: (JlptLevel, String, Int, Int) -> Unit
) {
    var mode by remember { mutableStateOf(RenshuuMode.VOCAB) }
    var sessionKey by remember { mutableIntStateOf(0) }
    val questions = remember(level, mode, sessionKey) {
        when (mode) {
            RenshuuMode.VOCAB -> MockAndRenshuuBank.buildVocabMcqs(level, 6)
            RenshuuMode.KANJI -> MockAndRenshuuBank.buildKanjiMcqs(level, 6)
            RenshuuMode.GRAMMAR -> MockAndRenshuuBank.buildGrammarMcqs(level, 6)
            RenshuuMode.FILL -> MockAndRenshuuBank.buildFillBlank(level)
            RenshuuMode.SENTENCE -> MockAndRenshuuBank.buildSentenceFormation(level)
            RenshuuMode.TRANSLATION -> MockAndRenshuuBank.buildTranslationMcqs(level, 6)
        }
    }

    var currentIndex by remember(level, mode, sessionKey) { mutableIntStateOf(0) }
    var score by remember(level, mode, sessionKey) { mutableIntStateOf(0) }
    var selectedOpt by remember(currentIndex, mode, sessionKey) { mutableStateOf<Int?>(null) }
    var finished by remember(level, mode, sessionKey) { mutableStateOf(false) }

    // For Sentence Formation
    val assembled = remember(currentIndex, mode, sessionKey) { mutableStateListOf<String>() }
    var sentenceChecked by remember(currentIndex, mode, sessionKey) { mutableStateOf(false) }
    var sentenceCorrect by remember(currentIndex, mode, sessionKey) { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Renshuu Practice",
            subtitle = "Interactive ${level.name} drills · Instant feedback",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            RenshuuMode.entries.forEach { m ->
                FilterChip(
                    selected = mode == m,
                    onClick = { mode = m; sessionKey++ },
                    label = { Text(m.title) }
                )
            }
        }

        if (finished) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                Text("練習完了!", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Score: $score / ${questions.size}", style = MaterialTheme.typography.displayMedium)
                Spacer(modifier = Modifier.height(6.dp))
                val pct = ((score.toFloat() / questions.size.coerceAtLeast(1)) * 100).toInt()
                Text(
                    text = if (pct >= 70) "素晴らしい! Great accuracy — saved to cloud." else "Keep practicing! Review weak points and retry.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = { sessionKey++ },
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("renshuu_retry_button")
                ) {
                    Text("Practice Another Set")
                }
            }
            return@Column
        }

        val q = questions[currentIndex.coerceIn(0, questions.lastIndex)]
        val progress = (currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1).toFloat()

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Q ${currentIndex + 1} / ${questions.size}", style = MaterialTheme.typography.labelLarge)
                    Text("Score: $score", style = MaterialTheme.typography.labelLarge, color = MatchaSuccess)
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(q.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        if (q.japaneseText.isNotBlank() && mode != RenshuuMode.SENTENCE) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = q.japaneseText,
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.weight(1f)
                                )
                                if (q.audioScript.isNotBlank()) {
                                    AudioPlayButton(onClick = { onSpeak(q.audioScript, false) })
                                }
                            }
                        }
                    }
                }
            }

            if (mode == RenshuuMode.SENTENCE) {
                item {
                    SentenceBuilderBlock(
                        question = q,
                        assembled = assembled,
                        checked = sentenceChecked,
                        isCorrect = sentenceCorrect,
                        onCheck = {
                            val built = assembled.joinToString("")
                            val ok = built == q.japaneseText
                            sentenceChecked = true
                            sentenceCorrect = ok
                            if (ok) score++
                            onSpeak(q.japaneseText, false)
                        }
                    )
                }
            } else {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        q.options.forEachIndexed { idx, opt ->
                            val bg = when {
                                selectedOpt == null -> MaterialTheme.colorScheme.surface
                                idx == q.answerIndex -> MatchaSuccess.copy(alpha = 0.2f)
                                idx == selectedOpt -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = bg),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = selectedOpt == null) {
                                        selectedOpt = idx
                                        if (idx == q.answerIndex) score++
                                    }
                                    .testTag("renshuu_option_$idx")
                            ) {
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            val answered = if (mode == RenshuuMode.SENTENCE) sentenceChecked else selectedOpt != null
            if (answered) {
                item {
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            val ok = if (mode == RenshuuMode.SENTENCE) sentenceCorrect else selectedOpt == q.answerIndex
                            Text(
                                text = if (ok) "正解! Correct" else "もう一回! Not quite",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (ok) MatchaSuccess else MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(q.explanationEn, style = MaterialTheme.typography.bodySmall)
                            if (q.explanationMr.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                MarathiBadge(text = q.explanationMr)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = {
                            if (currentIndex < questions.lastIndex) {
                                currentIndex++
                            } else {
                                onSaveScore(level, mode.examType, score, questions.size)
                                finished = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("renshuu_next_button")
                    ) {
                        Text(if (currentIndex < questions.lastIndex) "Next Question" else "Finish & Save Score")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceBuilderBlock(
    question: QuizQuestion,
    assembled: MutableList<String>,
    checked: Boolean,
    isCorrect: Boolean,
    onCheck: () -> Unit
) {
    val shuffled = remember(question.id) { question.sentenceTokens.shuffled() }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, if (checked) (if (isCorrect) MatchaSuccess else MaterialTheme.colorScheme.secondary) else MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (assembled.isEmpty()) "Tap tiles below in order..." else assembled.joinToString("  "),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(16.dp)
            )
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            shuffled.forEach { token ->
                val used = assembled.contains(token)
                OutlinedButton(
                    enabled = !used && !checked,
                    onClick = { assembled.add(token) }
                ) {
                    Text(token, style = MaterialTheme.typography.titleSmall)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                enabled = !checked && assembled.isNotEmpty(),
                onClick = { assembled.clear() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset Tiles")
            }
            Spacer(modifier = Modifier.width(4.dp))
            Button(
                enabled = !checked && assembled.size == question.sentenceTokens.size,
                onClick = onCheck,
                modifier = Modifier.weight(1f)
            ) {
                Text("Check Sentence")
            }
        }
    }
}
