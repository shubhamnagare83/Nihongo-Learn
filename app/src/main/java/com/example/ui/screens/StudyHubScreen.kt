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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumCatalog
import com.example.data.model.JlptLevel
import com.example.ui.components.LevelTogglePill
import com.example.ui.theme.IndigoN4
import com.example.ui.theme.MatchaSuccess
import com.example.ui.theme.Navy900
import com.example.ui.theme.ToriiRed

@Composable
fun StudyHubScreen(
    level: JlptLevel,
    onSelectLevel: (JlptLevel) -> Unit,
    onOpenRoute: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text("Study Library", style = MaterialTheme.typography.headlineLarge)
                    Text("${level.name} · ${level.subtitle}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                LevelTogglePill(selectedLevel = level, onSelect = onSelectLevel)
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
        item {
            HubRowCard(
                "Minna no Nihongo",
                if (level == JlptLevel.N5) "Shokyu I · Lessons 1–25 · Bunkei, Reibun & मराठी" else "Shokyu II · Lessons 26–50 · Bunkei, Reibun & मराठी",
                Icons.Filled.Book,
                Navy900
            ) { onOpenRoute("minna") }
        }
        item {
            HubRowCard(
                "Kanji Draw Studio",
                "See & Draw side-by-side, Overlay Trace, brush & ink tools",
                Icons.Filled.Brush,
                IndigoN4
            ) { onOpenRoute("kanji_draw") }
        }
        item {
            HubRowCard(
                "Kana Dojo",
                "46 Hiragana & Katakana characters · मराठी phonetics & audio",
                Icons.Filled.Translate,
                ToriiRed
            ) { onOpenRoute("kana_dojo") }
        }
        item {
            HubRowCard("Vocabulary & Flashcards", "${CurriculumCatalog.vocab(level).size} words · EN & मराठी · Audio", Icons.Filled.Translate, ToriiRed) { onOpenRoute("vocabulary") }
        }
        item {
            HubRowCard("Kanji Library", "${CurriculumCatalog.kanji(level).size} Kanji · Animated stroke order & quizzes", Icons.Filled.Draw, IndigoN4) { onOpenRoute("kanji") }
        }
        item {
            HubRowCard("Grammar Patterns", "${CurriculumCatalog.grammar(level).size} patterns · Structures & common mistakes", Icons.Filled.School, MatchaSuccess) { onOpenRoute("grammar") }
        }
        item {
            HubRowCard("Reading Passages", "${CurriculumCatalog.readings(level).size} short stories with translations & quiz", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF3E6B89)) { onOpenRoute("reading") }
        }
        item {
            HubRowCard("Listening Comprehension", "${CurriculumCatalog.listenings(level).size} dialogues · Slow 0.65x & Normal 1.0x", Icons.Filled.Headphones, Color(0xFF7B4B94)) { onOpenRoute("listening") }
        }
    }
}

@Composable
private fun HubRowCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Open", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
