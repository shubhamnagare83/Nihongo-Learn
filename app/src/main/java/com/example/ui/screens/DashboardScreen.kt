package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.CurriculumCatalog
import com.example.data.content.KanaData
import com.example.data.content.MinnaNoNihongoData
import com.example.data.local.OfflinePackEntity
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.data.model.UserProfile
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.LevelTogglePill
import com.example.ui.components.ProgressRing
import com.example.ui.components.SectionTitle
import com.example.ui.theme.IndigoN4
import com.example.ui.theme.KintsugiGold
import com.example.ui.theme.MatchaSuccess
import com.example.ui.theme.Navy900
import com.example.ui.theme.Navy950
import com.example.ui.theme.ToriiRed
import java.util.Calendar

@Composable
fun DashboardScreen(
    profile: UserProfile?,
    progressList: List<LearningProgress>,
    offlinePacks: List<OfflinePackEntity>,
    selectedLevel: JlptLevel,
    onSelectLevel: (JlptLevel) -> Unit,
    onOpenRoute: (String) -> Unit,
    onDownloadOffline: (JlptLevel) -> Unit,
    onSpeak: (String, Boolean) -> Unit = { _, _ -> }
) {
    val vocabTotal = CurriculumCatalog.vocab(selectedLevel).size
    val kanjiTotal = CurriculumCatalog.kanji(selectedLevel).size
    val grammarTotal = CurriculumCatalog.grammar(selectedLevel).size
    val minnaLessons = remember(selectedLevel) { MinnaNoNihongoData.byLevel(selectedLevel) }
    val minnaDone = remember(progressList, minnaLessons) {
        val doneIds = progressList
            .filter { it.itemType == ItemType.GRAMMAR.name && it.mastery >= 1L }
            .map { it.id.removePrefix("grammar_") }
            .toSet()
        minnaLessons.count { doneIds.contains(it.progressId) }
    }

    val vocabDone = progressList.count { it.level == selectedLevel.name && it.itemType == ItemType.VOCAB.name && it.mastery >= 1L }
    val kanjiDone = progressList.count { it.level == selectedLevel.name && it.itemType == ItemType.KANJI.name && it.mastery >= 1L }
    val grammarDone = progressList.count { it.level == selectedLevel.name && it.itemType == ItemType.GRAMMAR.name && it.mastery >= 1L && !it.id.startsWith("grammar_mnn_") }

    val dailyGoal = (profile?.dailyGoal ?: 20L).coerceAtLeast(1L).toInt()
    val todayDone = (profile?.todayCompleted ?: 0L).toInt()
    val streak = (profile?.streakDays ?: 0L).toInt()
    val totalXp = (profile?.totalXp ?: 0L).toInt()
    val name = profile?.displayName?.substringBefore(" ") ?: "Learner"
    val isPackDownloaded = offlinePacks.any { it.level == selectedLevel.name }

    val wordOfDay = remember {
        val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        KanaData.wordOfDayPool[day % KanaData.wordOfDayPool.size]
    }
    val wordSpeech = remember(wordOfDay) {
        wordOfDay.first.substringBefore(" (").trim()
    }

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Hero Banner
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(182.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_banner),
                        contentDescription = "Mount Fuji and rising sun banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Navy950.copy(alpha = 0.92f),
                                        Navy900.copy(alpha = 0.68f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = ToriiRed
                            ) {
                                Text(
                                    text = "${selectedLevel.name} · ${selectedLevel.japanese}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.16f)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LocalFireDepartment,
                                        contentDescription = "Streak",
                                        tint = Color(0xFFFFB74D),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "$streak day streak",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                        Column {
                            Text(
                                text = "こんにちは, $name!",
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$totalXp XP earned · नमस्कार, आजचा अभ्यास सुरू करूया!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.88f)
                            )
                        }
                    }
                }
            }
        }

        // Learning Path Selector (N5 vs N4 strictly separated)
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "Learning Path",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${selectedLevel.subtitle} · ${if (selectedLevel == JlptLevel.N5) "Minna Shokyu I (L1–25)" else "Minna Shokyu II (L26–50)"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                LevelTogglePill(selectedLevel = selectedLevel, onSelect = onSelectLevel)
            }
        }

        // Daily Goal + Offline Pack Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    ProgressRing(
                        progress = todayDone.toFloat() / dailyGoal.toFloat(),
                        color = MaterialTheme.colorScheme.secondary,
                        size = 76.dp,
                        strokeWidth = 8.dp,
                        centerText = "${((todayDone.toFloat() / dailyGoal) * 100).toInt().coerceAtMost(100)}%"
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Today's Learning Goal",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$todayDone of $dailyGoal items reviewed today",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isPackDownloaded) MatchaSuccess.copy(alpha = 0.14f) else MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { if (!isPackDownloaded) onDownloadOffline(selectedLevel) }
                                .testTag("offline_pack_chip")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPackDownloaded) Icons.Filled.CheckCircle else Icons.Filled.Download,
                                    contentDescription = "Offline pack status",
                                    tint = if (isPackDownloaded) MatchaSuccess else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isPackDownloaded) "${selectedLevel.name} Offline Ready" else "Download ${selectedLevel.name} Offline Pack",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isPackDownloaded) MatchaSuccess else MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Daily Word of the Day
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ToriiRed.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "WORD OF THE DAY · 今日の言葉",
                                style = MaterialTheme.typography.labelSmall,
                                color = ToriiRed,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = wordOfDay.first,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = wordOfDay.second,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = wordOfDay.third,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    AudioPlayButton(
                        onClick = { onSpeak(wordSpeech, false) },
                        contentDescription = "Pronounce word of the day"
                    )
                }
            }
        }

        // Featured Minna no Nihongo Textbook Roadmap Card
        item {
            val minnaRatio = if (minnaLessons.isNotEmpty()) minnaDone.toFloat() / minnaLessons.size.toFloat() else 0f
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Navy900),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenRoute("minna") }
                    .testTag("minna_featured_card")
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(ToriiRed)
                            ) {
                                Icon(Icons.Filled.Book, contentDescription = "Minna no Nihongo", tint = Color.White, modifier = Modifier.size(22.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Minna no Nihongo",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = if (selectedLevel == JlptLevel.N5) "みんなの日本語 初級 I · Lessons 1–25" else "みんなの日本語 初級 II · Lessons 26–50",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.78f)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Open Minna no Nihongo",
                            tint = Color.White.copy(alpha = 0.85f)
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Bunkei · Reibun · Marathi · Sensei Drills",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.84f)
                        )
                        Text(
                            text = "$minnaDone/${minnaLessons.size} done",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFD54F)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { minnaRatio.coerceIn(0f, 1f) },
                        color = ToriiRed,
                        trackColor = Color.White.copy(alpha = 0.18f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        // Featured Interactive Studio Strip (Kanji Draw + Kana Dojo)
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                StudioShortcutCard(
                    badge = "NEW",
                    symbol = "描",
                    title = "Kanji Draw Studio",
                    subtitle = "See & Draw · Trace",
                    accent = IndigoN4,
                    icon = Icons.Filled.Brush,
                    modifier = Modifier.weight(1f),
                    testTag = "shortcut_kanji_draw",
                    onClick = { onOpenRoute("kanji_draw") }
                )
                StudioShortcutCard(
                    badge = "46×2",
                    symbol = "あ",
                    title = "Kana Dojo",
                    subtitle = "Hiragana · मराठी",
                    accent = ToriiRed,
                    icon = Icons.Filled.Translate,
                    modifier = Modifier.weight(1f),
                    testTag = "shortcut_kana_dojo",
                    onClick = { onOpenRoute("kana_dojo") }
                )
            }
        }

        // Real Progress Breakdown
        item {
            SectionTitle(title = "${selectedLevel.name} Real Progress", trailing = "Cloud Synced")
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                MetricProgressCard("Vocab", vocabDone, vocabTotal, ToriiRed, Modifier.weight(1f)) { onOpenRoute("vocabulary") }
                MetricProgressCard("Kanji", kanjiDone, kanjiTotal, IndigoN4, Modifier.weight(1f)) { onOpenRoute("kanji") }
                MetricProgressCard("Grammar", grammarDone, grammarTotal, MatchaSuccess, Modifier.weight(1f)) { onOpenRoute("grammar") }
            }
        }

        // Study Modules Grid
        item {
            SectionTitle(title = "Study Modules", trailing = "N5 & N4 Separated")
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ModuleTile("Vocabulary", "$vocabTotal words · मराठी", "単語", Icons.Filled.Translate, ToriiRed, Modifier.weight(1f)) { onOpenRoute("vocabulary") }
                    ModuleTile("Kanji", "$kanjiTotal chars · Strokes", "漢字", Icons.Filled.Draw, IndigoN4, Modifier.weight(1f)) { onOpenRoute("kanji") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ModuleTile("Grammar", "$grammarTotal patterns", "文法", Icons.Filled.School, MatchaSuccess, Modifier.weight(1f)) { onOpenRoute("grammar") }
                    ModuleTile("Renshuu", "6 quiz modes", "練習", Icons.Filled.Quiz, KintsugiGold, Modifier.weight(1f)) { onOpenRoute("renshuu") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ModuleTile("Reading", "Stories & MR", "読解", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF3E6B89), Modifier.weight(1f)) { onOpenRoute("reading") }
                    ModuleTile("Listening", "Slow & Normal", "聴解", Icons.Filled.Headphones, Color(0xFF7B4B94), Modifier.weight(1f)) { onOpenRoute("listening") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    ModuleTile("AI Sensei", "Kaiwa & Marathi", "先生", Icons.Filled.AutoAwesome, ToriiRed, Modifier.weight(1f)) { onOpenRoute("tutor") }
                    ModuleTile("Mock Test", "Timed JLPT Sim", "試験", Icons.Filled.Timer, Navy900, Modifier.weight(1f)) { onOpenRoute("mock_test") }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun StudioShortcutCard(
    badge: String,
    symbol: String,
    title: String,
    subtitle: String,
    accent: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.09f)),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .testTag(testTag)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(accent)
                ) {
                    Icon(imageVector = icon, contentDescription = title, tint = Color.White, modifier = Modifier.size(18.dp))
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = accent.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = "$symbol · $badge",
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun MetricProgressCard(
    label: String,
    done: Int,
    total: Int,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val ratio = if (total > 0) done.toFloat() / total.toFloat() else 0f
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$done/$total",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { ratio.coerceIn(0f, 1f) },
                color = accent,
                trackColor = accent.copy(alpha = 0.16f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50))
            )
        }
    }
}

@Composable
private fun ModuleTile(
    title: String,
    subtitle: String,
    jpBadge: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .clickable { onClick() }
            .testTag("module_${title.lowercase().replace(" ", "_")}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.14f))
                ) {
                    Icon(imageVector = icon, contentDescription = title, tint = accent, modifier = Modifier.size(21.dp))
                }
                Text(
                    text = jpBadge,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
