package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CurriculumCatalog
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.KanjiItem
import com.example.data.model.LearningProgress
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.MarathiBadge
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess
import kotlinx.coroutines.launch

@Composable
fun KanjiScreen(
    level: JlptLevel,
    progressList: List<LearningProgress>,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onReview: (String, Boolean) -> Unit,
    onOpenDrawStudio: () -> Unit = {}
) {
    var filterTab by remember { mutableStateOf("All") } // All, Weak, Quiz
    var selectedKanji by remember(level) { mutableStateOf<KanjiItem?>(null) }

    val allKanji = remember(level) { CurriculumCatalog.kanji(level) }
    val progressMap = remember(progressList) {
        progressList.filter { it.itemType == ItemType.KANJI.name }
            .associateBy { it.id.removePrefix("kanji_") }
    }
    val weakList = remember(allKanji, progressMap) {
        allKanji.filter { progressMap[it.id]?.weak == true }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Kanji Studio",
            subtitle = "${allKanji.size} ${level.name} Kanji · Animated Strokes",
            level = level,
            onBack = { if (selectedKanji != null) selectedKanji = null else onBack() },
            onLevelChange = onLevelChange
        )

        if (selectedKanji != null) {
            KanjiDetailPractice(
                kanji = selectedKanji!!,
                onSpeak = onSpeak,
                onMarkMastered = {
                    onReview(selectedKanji!!.id, true)
                    selectedKanji = null
                },
                onMarkWeak = {
                    onReview(selectedKanji!!.id, false)
                    selectedKanji = null
                }
            )
            return@Column
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            listOf("All", "Weak (${weakList.size})", "Quiz").forEach { tab ->
                val active = filterTab.startsWith(tab.substringBefore(" "))
                FilterChip(
                    selected = active,
                    onClick = { filterTab = tab.substringBefore(" ") },
                    label = { Text(tab) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
            FilterChip(
                selected = false,
                onClick = onOpenDrawStudio,
                label = { Text("Draw 描") },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    labelColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                modifier = Modifier.testTag("kanji_open_draw_studio")
            )
        }

        when {
            filterTab == "Quiz" -> KanjiQuickQuiz(allKanji, onReview)
            filterTab == "Weak" && weakList.isEmpty() -> {
                Box(modifier = Modifier.padding(16.dp)) {
                    EmptyStateCard(
                        title = "No weak Kanji yet",
                        tip = "Tap any Kanji to practice writing, or take a Kanji Quiz to spot items needing review."
                    )
                }
            }
            else -> {
                val list = if (filterTab == "Weak") weakList else allKanji
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(list, key = { it.id }) { kanji ->
                        val prog = progressMap[kanji.id]
                        Card(
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                1.dp,
                                if (prog?.weak == true) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedKanji = kanji }
                                .testTag("kanji_item_${kanji.id}")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.size(64.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = kanji.character,
                                            fontSize = 36.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${kanji.english} · ${kanji.strokeCount} strokes",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "On: ${kanji.onyomi} | Kun: ${kanji.kunyomi}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    MarathiBadge(text = kanji.marathi)
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}

@Composable
private fun KanjiDetailPractice(
    kanji: KanjiItem,
    onSpeak: (String, Boolean) -> Unit,
    onMarkMastered: () -> Unit,
    onMarkWeak: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val strokeProgress = remember(kanji.id) { Animatable(kanji.strokes.size.toFloat()) }
    val drawnPaths = remember(kanji.id) { mutableStateListOf<List<Offset>>() }
    var currentStroke by remember(kanji.id) { mutableStateOf<List<Offset>>(emptyList()) }
    var showGuide by remember { mutableStateOf(true) }

    LaunchedEffect(kanji.id) {
        strokeProgress.snapTo(0f)
        strokeProgress.animateTo(
            targetValue = kanji.strokes.size.toFloat(),
            animationSpec = tween(durationMillis = (kanji.strokes.size * 700).coerceAtLeast(800))
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(kanji.character, fontSize = 54.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(kanji.english, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("मराठी: ${kanji.marathi}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.secondary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("On: ${kanji.onyomi} | Kun: ${kanji.kunyomi}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${kanji.strokeCount} strokes · ${kanji.mnemonic}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    AudioPlayButton(onClick = { onSpeak(kanji.kunyomi.substringBefore("・").replace(".", ""), false) })
                }
            }
        }

        // Animated Stroke Order + Interactive Writing Pad
        item {
            Text("Animated Stroke Order & Writing Practice", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .pointerInput(kanji.id) {
                        detectDragGestures(
                            onDragStart = { offset -> currentStroke = listOf(offset) },
                            onDrag = { change, _ ->
                                change.consume()
                                currentStroke = currentStroke + change.position
                            },
                            onDragEnd = {
                                if (currentStroke.size > 1) drawnPaths.add(currentStroke)
                                currentStroke = emptyList()
                            },
                            onDragCancel = { currentStroke = emptyList() }
                        )
                    }
                    .testTag("kanji_writing_canvas")
            ) {
                val guideColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.22f)
                val gridColor = MaterialTheme.colorScheme.outline
                val strokeAnimColor = MaterialTheme.colorScheme.secondary
                val userInkColor = MaterialTheme.colorScheme.primary

                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Genkouyoushi practice grid
                    val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                    drawLine(gridColor, Offset(size.width / 2, 0f), Offset(size.width / 2, size.height), 2f, pathEffect = dash)
                    drawLine(gridColor, Offset(0f, size.height / 2), Offset(size.width, size.height / 2), 2f, pathEffect = dash)

                    val pad = minOf(size.width, size.height) * 0.85f
                    val ox = (size.width - pad) / 2f
                    val oy = (size.height - pad) / 2f

                    // Guide character strokes
                    if (showGuide) {
                        kanji.strokes.forEach { seg ->
                            if (seg.points.size >= 2) {
                                val p = Path().apply {
                                    moveTo(ox + seg.points.first().first * pad, oy + seg.points.first().second * pad)
                                    seg.points.drop(1).forEach { pt -> lineTo(ox + pt.first * pad, oy + pt.second * pad) }
                                }
                                drawPath(p, color = guideColor, style = Stroke(width = 16f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                            }
                        }
                    }

                    // Animated stroke order playback
                    val cur = strokeProgress.value
                    kanji.strokes.forEachIndexed { idx, seg ->
                        val frac = (cur - idx).coerceIn(0f, 1f)
                        if (frac > 0f && seg.points.size >= 2) {
                            val totalSegs = seg.points.size - 1
                            val scaled = frac * totalSegs
                            val p = Path().apply {
                                moveTo(ox + seg.points.first().first * pad, oy + seg.points.first().second * pad)
                                for (i in 0 until totalSegs) {
                                    val segFrac = (scaled - i).coerceIn(0f, 1f)
                                    if (segFrac > 0f) {
                                        val a = seg.points[i]
                                        val b = seg.points[i + 1]
                                        lineTo(
                                            ox + (a.first + (b.first - a.first) * segFrac) * pad,
                                            oy + (a.second + (b.second - a.second) * segFrac) * pad
                                        )
                                    }
                                }
                            }
                            drawPath(
                                p,
                                color = strokeAnimColor.copy(alpha = 0.82f),
                                style = Stroke(width = 10f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        }
                    }

                    // User drawn strokes
                    val allUser = drawnPaths.toList() + if (currentStroke.size > 1) listOf(currentStroke) else emptyList()
                    allUser.forEach { pts ->
                        val p = Path().apply {
                            moveTo(pts.first().x, pts.first().y)
                            pts.drop(1).forEach { lineTo(it.x, it.y) }
                        }
                        drawPath(p, color = userInkColor, style = Stroke(width = 12f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {
                        scope.launch {
                            strokeProgress.snapTo(0f)
                            strokeProgress.animateTo(
                                targetValue = kanji.strokes.size.toFloat(),
                                animationSpec = tween((kanji.strokes.size * 700).coerceAtLeast(800))
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = "Replay stroke order")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Animate")
                }
                OutlinedButton(
                    onClick = { drawnPaths.clear() },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Clear canvas")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear")
                }
                OutlinedButton(
                    onClick = { showGuide = !showGuide },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (showGuide) "Hide Guide" else "Guide")
                }
            }
        }

        item {
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Common Words", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    kanji.examples.forEach { ex ->
                        Text("• $ex", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = onMarkWeak, modifier = Modifier.weight(1f).height(50.dp)) {
                    Text("Mark Weak")
                }
                Button(
                    onClick = onMarkMastered,
                    colors = ButtonDefaults.buttonColors(containerColor = MatchaSuccess),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) {
                    Text("Mastered ✓")
                }
            }
        }
    }
}

@Composable
private fun KanjiQuickQuiz(allKanji: List<KanjiItem>, onReview: (String, Boolean) -> Unit) {
    var index by remember(allKanji) { mutableIntStateOf(0) }
    var selectedOpt by remember(index) { mutableStateOf<Int?>(null) }
    val item = allKanji[index % allKanji.size]
    val options = remember(item) {
        val wrong = allKanji.filter { it.id != item.id }.shuffled().take(3).map { it.english }
        (wrong + item.english).shuffled()
    }
    val correctIdx = options.indexOf(item.english)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Question ${index + 1} / ${allKanji.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.size(140.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(item.character, fontSize = 72.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        options.forEachIndexed { idx, opt ->
            val bg = when {
                selectedOpt == null -> MaterialTheme.colorScheme.surface
                idx == correctIdx -> MatchaSuccess.copy(alpha = 0.18f)
                idx == selectedOpt -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surface
            }
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = bg),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp)
                    .clickable(enabled = selectedOpt == null) {
                        selectedOpt = idx
                        onReview(item.id, idx == correctIdx)
                    }
            ) {
                Text(
                    text = opt,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        if (selectedOpt != null) {
            Spacer(modifier = Modifier.height(12.dp))
            MarathiBadge(text = "${item.marathi} (On: ${item.onyomi})")
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { index = (index + 1) % allKanji.size }) {
                Text("Next Kanji")
            }
        }
    }
}
