package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CurriculumCatalog
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.data.model.VocabItem
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess

@Composable
fun VocabularyScreen(
    level: JlptLevel,
    progressList: List<LearningProgress>,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onReview: (String, Boolean) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    var search by remember { mutableStateOf("") }
    var selectedCategory by remember(level) { mutableStateOf("All") }
    var flashcardMode by remember { mutableStateOf(false) }

    val categories = remember(level) { CurriculumCatalog.vocabCategories(level) }
    val allWords = remember(level) { CurriculumCatalog.vocab(level) }
    val filtered = remember(allWords, search, selectedCategory) {
        allWords.filter { item ->
            val catOk = selectedCategory == "All" || item.category == selectedCategory
            val q = search.trim()
            val qOk = q.isEmpty() ||
                item.english.contains(q, true) ||
                item.marathi.contains(q, true) ||
                item.romaji.contains(q, true) ||
                item.hiragana.contains(q, true) ||
                item.kanji.contains(q, true) ||
                item.katakana.contains(q, true)
            catOk && qOk
        }
    }

    val progressMap = remember(progressList) {
        progressList.filter { it.itemType == ItemType.VOCAB.name }
            .associateBy { it.id.removePrefix("vocab_") }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Vocabulary",
            subtitle = "${allWords.size} verified ${level.name} words · EN + मराठी",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search word, romaji, मराठी...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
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
                    .weight(1f)
                    .testTag("vocab_search_input")
            )
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (flashcardMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .size(52.dp)
                    .clickable { flashcardMode = !flashcardMode }
                    .testTag("vocab_flashcard_toggle")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (flashcardMode) Icons.Outlined.ViewAgenda else Icons.Filled.Style,
                        contentDescription = if (flashcardMode) "Switch to list view" else "Switch to flashcard mode",
                        tint = if (flashcardMode) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.padding(16.dp)) {
                EmptyStateCard(title = "No matching words", tip = "Try another keyword or reset the category filter.")
            }
        } else if (flashcardMode) {
            FlashcardDeck(
                words = filtered,
                onSpeak = onSpeak,
                onReview = onReview
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.id }) { word ->
                    val prog = progressMap[word.id]
                    VocabCard(
                        item = word,
                        progress = prog,
                        onSpeak = onSpeak,
                        onMarkKnown = { onReview(word.id, true) },
                        onMarkWeak = { onReview(word.id, false) },
                        onToggleBookmark = { onToggleBookmark(word.id) }
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun VocabCard(
    item: VocabItem,
    progress: LearningProgress?,
    onSpeak: (String, Boolean) -> Unit,
    onMarkKnown: () -> Unit,
    onMarkWeak: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val primaryDisplay = item.kanji.ifBlank { item.katakana.ifBlank { item.hiragana } }
    val mastered = (progress?.mastery ?: 0L) >= 3L
    val bookmarked = progress?.bookmarked ?: false

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (mastered) MatchaSuccess.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = item.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        if (mastered) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Mastered", tint = MatchaSuccess, modifier = Modifier.size(16.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = primaryDisplay,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = buildString {
                            append(item.hiragana)
                            if (item.katakana.isNotBlank() && item.katakana != item.hiragana) append(" · ${item.katakana}")
                            append(" · ${item.romaji}")
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                AudioPlayButton(onClick = { onSpeak(item.hiragana, false) })
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (bookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark word",
                        tint = if (bookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.english,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            MarathiBadge(text = item.marathi)

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = item.exampleJp,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            AudioPlayButton(onClick = { onSpeak(item.exampleJp, true) }, contentDescription = "Play example slowly")
                        }
                        Text(item.exampleRomaji, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.exampleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        Text(item.exampleMr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = onMarkWeak,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Needs Review")
                    }
                    Button(
                        onClick = onMarkKnown,
                        colors = ButtonDefaults.buttonColors(containerColor = MatchaSuccess),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Got It ✓")
                    }
                }
            }
        }
    }
}

@Composable
private fun FlashcardDeck(
    words: List<VocabItem>,
    onSpeak: (String, Boolean) -> Unit,
    onReview: (String, Boolean) -> Unit
) {
    var index by remember(words) { mutableIntStateOf(0) }
    var flipped by remember(index, words) { mutableStateOf(false) }
    val safeIndex = index.coerceIn(0, (words.size - 1).coerceAtLeast(0))
    val word = words[safeIndex]
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 260f),
        label = "flashcard_flip"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Card ${safeIndex + 1} / ${words.size} · Tap card to flip",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (rotation < 90f) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primary
            ),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 14f * density
                }
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface")
        ) {
            if (rotation < 90f) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    Text(
                        text = word.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = word.kanji.ifBlank { word.katakana.ifBlank { word.hiragana } },
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(word.hiragana, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { onSpeak(word.hiragana, false) }) { Text("Normal") }
                        OutlinedButton(onClick = { onSpeak(word.hiragana, true) }) { Text("Slow") }
                    }
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f }
                        .padding(24.dp)
                ) {
                    Text(word.romaji, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.78f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(word.english, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("मराठी: ${word.marathi}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondaryContainer, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(word.exampleJp, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onPrimary, textAlign = TextAlign.Center)
                    Text(word.exampleEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), textAlign = TextAlign.Center)
                    Text(word.exampleMr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondaryContainer, textAlign = TextAlign.Center)
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedButton(
                onClick = {
                    onReview(word.id, false)
                    index = (safeIndex + 1) % words.size
                },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("flashcard_again_button")
            ) {
                Text("Practice Again")
            }
            Button(
                onClick = {
                    onReview(word.id, true)
                    index = (safeIndex + 1) % words.size
                },
                colors = ButtonDefaults.buttonColors(containerColor = MatchaSuccess),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("flashcard_known_button")
            ) {
                Text("I Know This")
            }
        }
    }
}
