package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.data.content.CurriculumCatalog
import com.example.data.model.GrammarItem
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess

@Composable
fun GrammarScreen(
    level: JlptLevel,
    progressList: List<LearningProgress>,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onReview: (String, Boolean) -> Unit
) {
    val patterns = remember(level) { CurriculumCatalog.grammar(level) }
    val progressMap = remember(progressList) {
        progressList.filter { it.itemType == ItemType.GRAMMAR.name }
            .associateBy { it.id.removePrefix("grammar_") }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Grammar",
            subtitle = "${patterns.size} ${level.name} patterns · Marathi & quizzes",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(patterns, key = { it.id }) { item ->
                GrammarCard(
                    item = item,
                    completed = (progressMap[item.id]?.mastery ?: 0L) >= 1L,
                    onSpeak = onSpeak,
                    onQuizAnswered = { correct -> onReview(item.id, correct) }
                )
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun GrammarCard(
    item: GrammarItem,
    completed: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onQuizAnswered: (Boolean) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedAnswer by remember(item.id) { mutableStateOf<Int?>(null) }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (completed) MatchaSuccess.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .testTag("grammar_card_${item.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.pattern,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${item.romajiTitle} · ${item.meaningEn}",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (completed) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Completed",
                        tint = MatchaSuccess,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            MarathiBadge(text = item.meaningMr)

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("STRUCTURE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(item.structure, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(item.explanation, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "मराठी: ${item.marathiExplanation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Icon(
                                Icons.Outlined.WarningAmber,
                                contentDescription = "Common mistake",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("Common Mistake", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Text(item.commonMistake, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Examples", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    item.examples.forEach { ex ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(10.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(ex.jp, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(ex.romaji, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(ex.en, style = MaterialTheme.typography.bodySmall)
                                    Text(ex.mr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                                }
                                AudioPlayButton(onClick = { onSpeak(ex.jp, false) })
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Quick Check", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(item.quizQuestion, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(6.dp))
                    item.quizOptions.forEachIndexed { idx, opt ->
                        val bg = when {
                            selectedAnswer == null -> MaterialTheme.colorScheme.surface
                            idx == item.quizAnswerIndex -> MatchaSuccess.copy(alpha = 0.2f)
                            idx == selectedAnswer -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                                .clickable(enabled = selectedAnswer == null) {
                                    selectedAnswer = idx
                                    onQuizAnswered(idx == item.quizAnswerIndex)
                                }
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
            }
        }
    }
}
