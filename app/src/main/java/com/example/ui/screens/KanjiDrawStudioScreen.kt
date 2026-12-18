package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import com.example.data.model.JlptLevel
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.MatchaSuccess
import com.example.ui.theme.Navy900
import com.example.ui.theme.ToriiRed
import kotlinx.coroutines.launch

private data class DrawnStroke(
    val points: List<Offset>,
    val color: Color,
    val width: Float
)

private enum class DrawMode(val label: String) {
    SIDE_BY_SIDE("See & Draw"),
    TRACE("Overlay Trace")
}

private enum class GridStyle(val label: String) {
    CROSS("Cross"),
    THREE_BY_THREE("3×3"),
    BLANK("Blank")
}

@Composable
fun KanjiDrawStudioScreen(
    level: JlptLevel,
    onLevelChange: (JlptLevel) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String, Boolean) -> Unit,
    onMarkPracticed: (String, Boolean) -> Unit
) {
    val allKanji = remember(level) { CurriculumCatalog.kanji(level) }
    var currentIndex by remember(level) { mutableIntStateOf(0) }
    val safeIndex = currentIndex.coerceIn(0, (allKanji.size - 1).coerceAtLeast(0))
    val kanji = allKanji[safeIndex]

    var drawMode by remember { mutableStateOf(DrawMode.SIDE_BY_SIDE) }
    var gridStyle by remember { mutableStateOf(GridStyle.CROSS) }
    var guideOpacity by remember { mutableFloatStateOf(0.28f) }
    var brushWidth by remember { mutableFloatStateOf(16f) }
    var inkColor by remember { mutableStateOf(Navy900) }
    var savedToast by remember(kanji.id) { mutableStateOf(false) }

    val strokes = remember(kanji.id) { mutableStateListOf<DrawnStroke>() }
    var activePoints by remember(kanji.id) { mutableStateOf<List<Offset>>(emptyList()) }
    val strokeAnim = remember(kanji.id) { Animatable(0f) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(kanji.id, drawMode) {
        if (drawMode == DrawMode.TRACE) {
            strokeAnim.snapTo(0f)
            strokeAnim.animateTo(
                targetValue = kanji.strokes.size.toFloat(),
                animationSpec = tween((kanji.strokes.size * 650).coerceAtLeast(700))
            )
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SubScreenHeader(
            title = "Kanji Draw Studio",
            subtitle = "Look at the Kanji & draw freely",
            level = level,
            onBack = onBack,
            onLevelChange = onLevelChange
        )

        // Kanji horizontal selector strip
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(allKanji) { idx, item ->
                val selected = idx == safeIndex
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { currentIndex = idx }
                        .testTag("draw_pick_${item.id}")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.character,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Mode & Reference Bar
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    DrawMode.entries.forEach { m ->
                        FilterChip(
                            selected = drawMode == m,
                            onClick = { drawMode = m },
                            label = { Text(m.label) }
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { currentIndex = (safeIndex - 1 + allKanji.size) % allKanji.size }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous Kanji")
                    }
                    IconButton(onClick = { currentIndex = (safeIndex + 1) % allKanji.size }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next Kanji")
                    }
                }
            }

            // Reference Card (always clearly visible in See & Draw mode!)
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(if (drawMode == DrawMode.SIDE_BY_SIDE) 112.dp else 72.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = kanji.character,
                                    fontSize = if (drawMode == DrawMode.SIDE_BY_SIDE) 70.sp else 44.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = kanji.english,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "मराठी: ${kanji.marathi}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "On: ${kanji.onyomi}\nKun: ${kanji.kunyomi}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${kanji.strokeCount} strokes · ${kanji.mnemonic}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AudioPlayButton(
                            onClick = { onSpeak(kanji.kunyomi.substringBefore("・").replace(".", ""), false) }
                        )
                    }
                }
            }

            // Large Drawing Canvas
            item {
                val canvasBorder = MaterialTheme.colorScheme.outline
                val gridColor = MaterialTheme.colorScheme.outline
                val animStrokeColor = MaterialTheme.colorScheme.secondary

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(2.dp, canvasBorder, RoundedCornerShape(24.dp))
                        .pointerInput(kanji.id, inkColor, brushWidth) {
                            detectDragGestures(
                                onDragStart = { activePoints = listOf(it) },
                                onDrag = { change, _ ->
                                    change.consume()
                                    activePoints = activePoints + change.position
                                },
                                onDragEnd = {
                                    if (activePoints.size > 1) {
                                        strokes.add(DrawnStroke(activePoints, inkColor, brushWidth))
                                    }
                                    activePoints = emptyList()
                                },
                                onDragCancel = { activePoints = emptyList() }
                            )
                        }
                        .testTag("kanji_draw_studio_canvas")
                ) {
                    // Overlay reference character inside Trace mode
                    if (drawMode == DrawMode.TRACE) {
                        Text(
                            text = kanji.character,
                            fontSize = 210.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = guideOpacity),
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                        when (gridStyle) {
                            GridStyle.CROSS -> {
                                drawLine(gridColor, Offset(size.width / 2f, 0f), Offset(size.width / 2f, size.height), 2f, pathEffect = dash)
                                drawLine(gridColor, Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), 2f, pathEffect = dash)
                            }
                            GridStyle.THREE_BY_THREE -> {
                                for (i in 1..2) {
                                    drawLine(gridColor, Offset(size.width * i / 3f, 0f), Offset(size.width * i / 3f, size.height), 1.5f, pathEffect = dash)
                                    drawLine(gridColor, Offset(0f, size.height * i / 3f), Offset(size.width, size.height * i / 3f), 1.5f, pathEffect = dash)
                                }
                            }
                            GridStyle.BLANK -> Unit
                        }

                        // Stroke order guide animation overlay
                        if (drawMode == DrawMode.TRACE && strokeAnim.value > 0f) {
                            val pad = minOf(size.width, size.height) * 0.78f
                            val ox = (size.width - pad) / 2f
                            val oy = (size.height - pad) / 2f
                            val cur = strokeAnim.value
                            kanji.strokes.forEachIndexed { idx, seg ->
                                val frac = (cur - idx).coerceIn(0f, 1f)
                                if (frac > 0f && seg.points.size >= 2) {
                                    val totalSegs = seg.points.size - 1
                                    val scaled = frac * totalSegs
                                    val p = Path().apply {
                                        moveTo(ox + seg.points.first().first * pad, oy + seg.points.first().second * pad)
                                        for (i in 0 until totalSegs) {
                                            val sf = (scaled - i).coerceIn(0f, 1f)
                                            if (sf > 0f) {
                                                val a = seg.points[i]
                                                val b = seg.points[i + 1]
                                                lineTo(
                                                    ox + (a.first + (b.first - a.first) * sf) * pad,
                                                    oy + (a.second + (b.second - a.second) * sf) * pad
                                                )
                                            }
                                        }
                                    }
                                    drawPath(
                                        p,
                                        color = animStrokeColor.copy(alpha = 0.55f),
                                        style = Stroke(width = 12f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                                    )
                                }
                            }
                        }

                        // Student's drawn strokes
                        strokes.forEach { st ->
                            if (st.points.size >= 2) {
                                val p = Path().apply {
                                    moveTo(st.points.first().x, st.points.first().y)
                                    st.points.drop(1).forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(p, color = st.color, style = Stroke(width = st.width, cap = StrokeCap.Round, join = StrokeJoin.Round))
                            }
                        }
                        if (activePoints.size >= 2) {
                            val p = Path().apply {
                                moveTo(activePoints.first().x, activePoints.first().y)
                                activePoints.drop(1).forEach { lineTo(it.x, it.y) }
                            }
                            drawPath(p, color = inkColor, style = Stroke(width = brushWidth, cap = StrokeCap.Round, join = StrokeJoin.Round))
                        }
                    }

                    // Stroke count badge inside canvas
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "${strokes.size} / ${kanji.strokeCount} strokes",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Brush Tools Row
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text("Ink:", style = MaterialTheme.typography.labelLarge)
                                listOf(Navy900, ToriiRed, Color(0xFF1E222A)).forEach { col ->
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(col)
                                            .border(
                                                width = if (inkColor == col) 3.dp else 1.dp,
                                                color = if (inkColor == col) MaterialTheme.colorScheme.secondaryContainer else Color.Gray.copy(alpha = 0.3f),
                                                shape = CircleShape
                                            )
                                            .clickable { inkColor = col }
                                    )
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                GridStyle.entries.forEach { g ->
                                    FilterChip(
                                        selected = gridStyle == g,
                                        onClick = { gridStyle = g },
                                        label = { Text(g.label) }
                                    )
                                }
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Brush", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(56.dp))
                            Slider(
                                value = brushWidth,
                                onValueChange = { brushWidth = it },
                                valueRange = 8f..28f,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (drawMode == DrawMode.TRACE) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Guide", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(56.dp))
                                Slider(
                                    value = guideOpacity,
                                    onValueChange = { guideOpacity = it },
                                    valueRange = 0.08f..0.55f,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Action Buttons
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        enabled = strokes.isNotEmpty(),
                        onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "Undo", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Undo")
                    }
                    OutlinedButton(
                        enabled = strokes.isNotEmpty(),
                        onClick = { strokes.clear() },
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Icon(Icons.Filled.DeleteOutline, contentDescription = "Clear", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Clear")
                    }
                    OutlinedButton(
                        onClick = {
                            drawMode = DrawMode.TRACE
                            scope.launch {
                                strokeAnim.snapTo(0f)
                                strokeAnim.animateTo(
                                    targetValue = kanji.strokes.size.toFloat(),
                                    animationSpec = tween((kanji.strokes.size * 650).coerceAtLeast(700))
                                )
                            }
                        },
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = "Animate", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Order")
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        onMarkPracticed(kanji.id, true)
                        savedToast = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (savedToast) MatchaSuccess else MaterialTheme.colorScheme.secondary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("draw_mark_practiced_button")
                ) {
                    Icon(Icons.Filled.Check, contentDescription = "Save practice")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (savedToast) "Saved to Progress! Tap → for next" else "Mark ${kanji.character} Practiced")
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
