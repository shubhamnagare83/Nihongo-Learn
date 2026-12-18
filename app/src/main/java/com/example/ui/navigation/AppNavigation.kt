package com.example.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.model.ItemType
import com.example.data.model.TutorMode
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.GrammarScreen
import com.example.ui.screens.KanaDojoScreen
import com.example.ui.screens.KanjiDrawStudioScreen
import com.example.ui.screens.KanjiScreen
import com.example.ui.screens.ListeningScreen
import com.example.ui.screens.MinnaScreen
import com.example.ui.screens.MockTestScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.ReadingScreen
import com.example.ui.screens.RenshuuScreen
import com.example.ui.screens.StudyHubScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.viewmodel.DataState
import com.example.ui.viewmodel.NihongoViewModel

private data class NavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val topTabs = listOf(
    NavTab("home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    NavTab("study", "Study", Icons.Filled.School, Icons.Outlined.School),
    NavTab("renshuu", "Practice", Icons.Filled.Quiz, Icons.Outlined.Quiz),
    NavTab("tutor", "Sensei", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    NavTab("progress", "Progress", Icons.Filled.BarChart, Icons.Outlined.BarChart)
)

@Composable
fun NihongoAppScaffold(
    viewModel: NihongoViewModel,
    onSpeak: (String, Boolean) -> Unit,
    onStopAudio: () -> Unit,
    onSignOut: () -> Unit
) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "home"
    val snackbarHostState = remember { SnackbarHostState() }

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()
    val mockState by viewModel.mockResultsState.collectAsStateWithLifecycle()
    val historyState by viewModel.dailyHistoryState.collectAsStateWithLifecycle()
    val tutorMessagesState by viewModel.tutorMessagesState.collectAsStateWithLifecycle()
    val offlinePacks by viewModel.offlinePacks.collectAsStateWithLifecycle()
    val selectedLevel by viewModel.selectedLevel.collectAsStateWithLifecycle()
    val tutorStream by viewModel.tutorStreamState.collectAsStateWithLifecycle()
    val banner by viewModel.bannerMessage.collectAsStateWithLifecycle()

    val profile = (profileState as? DataState.Success)?.data
    val progressList = (progressState as? DataState.Success)?.data.orEmpty()
    val mockResults = (mockState as? DataState.Success)?.data.orEmpty()
    val dailyHistory = (historyState as? DataState.Success)?.data.orEmpty()
    val tutorMessages = (tutorMessagesState as? DataState.Success)?.data.orEmpty()

    LaunchedEffect(banner) {
        val msg = banner
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearBanner()
        }
    }

    val navigateTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp
        val showChrome = currentRoute in topTabs.map { it.route }

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!isWide && showChrome) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("nav_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isWide && showChrome) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() },
                    modifier = Modifier.weight(1f)
                ) {
                    composable("home") {
                        DashboardScreen(
                            profile = profile,
                            progressList = progressList,
                            offlinePacks = offlinePacks,
                            selectedLevel = selectedLevel,
                            onSelectLevel = viewModel::setLevel,
                            onOpenRoute = { navController.navigate(it) { launchSingleTop = true } },
                            onDownloadOffline = viewModel::downloadOfflinePack,
                            onSpeak = onSpeak
                        )
                    }
                    composable("study") {
                        StudyHubScreen(
                            level = selectedLevel,
                            onSelectLevel = viewModel::setLevel,
                            onOpenRoute = { navController.navigate(it) { launchSingleTop = true } }
                        )
                    }
                    composable("vocabulary") {
                        VocabularyScreen(
                            level = selectedLevel,
                            progressList = progressList,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onReview = { id, ok -> viewModel.recordReview(id, ItemType.VOCAB, selectedLevel, ok) },
                            onToggleBookmark = { id -> viewModel.toggleBookmark(id, ItemType.VOCAB, selectedLevel) }
                        )
                    }
                    composable("kanji") {
                        KanjiScreen(
                            level = selectedLevel,
                            progressList = progressList,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onReview = { id, ok -> viewModel.recordReview(id, ItemType.KANJI, selectedLevel, ok) },
                            onOpenDrawStudio = { navController.navigate("kanji_draw") { launchSingleTop = true } }
                        )
                    }
                    composable("kanji_draw") {
                        KanjiDrawStudioScreen(
                            level = selectedLevel,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onMarkPracticed = { id, ok -> viewModel.recordReview(id, ItemType.KANJI, selectedLevel, ok) }
                        )
                    }
                    composable("minna") {
                        MinnaScreen(
                            level = selectedLevel,
                            progressList = progressList,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onMarkLessonComplete = { lesson ->
                                viewModel.recordReview(lesson.progressId, ItemType.GRAMMAR, lesson.level, true)
                            },
                            onAskSenseiLesson = { lesson ->
                                viewModel.setLevel(lesson.level)
                                viewModel.sendTutorPrompt(
                                    text = "Teach me Minna no Nihongo Lesson ${lesson.number} (${lesson.titleEn}: ${lesson.corePattern}) with examples, Marathi translations, and 3 quick practice questions.",
                                    mode = TutorMode.EXPLAIN_GRAMMAR,
                                    level = lesson.level
                                )
                                navigateTab("tutor")
                            }
                        )
                    }
                    composable("kana_dojo") {
                        KanaDojoScreen(
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak
                        )
                    }
                    composable("grammar") {
                        GrammarScreen(
                            level = selectedLevel,
                            progressList = progressList,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onReview = { id, ok -> viewModel.recordReview(id, ItemType.GRAMMAR, selectedLevel, ok) }
                        )
                    }
                    composable("renshuu") {
                        RenshuuScreen(
                            level = selectedLevel,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navigateTab("home") },
                            onSpeak = onSpeak,
                            onSaveScore = { lvl, type, score, total ->
                                viewModel.savePracticeScore(lvl, type, score, total)
                            }
                        )
                    }
                    composable("reading") {
                        ReadingScreen(
                            level = selectedLevel,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onReview = { id, type, ok -> viewModel.recordReview(id, type, selectedLevel, ok) }
                        )
                    }
                    composable("listening") {
                        ListeningScreen(
                            level = selectedLevel,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onStopAudio = onStopAudio,
                            onReview = { id, type, ok -> viewModel.recordReview(id, type, selectedLevel, ok) }
                        )
                    }
                    composable("tutor") {
                        TutorScreen(
                            level = selectedLevel,
                            messages = tutorMessages,
                            streamState = tutorStream,
                            onSelectLevel = viewModel::setLevel,
                            onSend = { text, mode -> viewModel.sendTutorPrompt(text, mode, selectedLevel) },
                            onSpeak = onSpeak,
                            onClearError = viewModel::clearTutorError
                        )
                    }
                    composable("mock_test") {
                        MockTestScreen(
                            level = selectedLevel,
                            onLevelChange = viewModel::setLevel,
                            onBack = { navController.popBackStack() },
                            onSpeak = onSpeak,
                            onSaveMockResult = { lvl, score, total, v, g, r, l, dur ->
                                viewModel.savePracticeScore(lvl, "MOCK", score, total, v, g, r, l, dur)
                            }
                        )
                    }
                    composable("progress") {
                        ProgressScreen(
                            profile = profile,
                            progressList = progressList,
                            mockResults = mockResults,
                            dailyHistory = dailyHistory,
                            offlinePacks = offlinePacks,
                            onUpdatePreferences = viewModel::updatePreferences,
                            onDownloadPack = viewModel::downloadOfflinePack,
                            onRemovePack = viewModel::removeOfflinePack,
                            onSignOut = onSignOut
                        )
                    }
                }
            }
        }
    }
}
