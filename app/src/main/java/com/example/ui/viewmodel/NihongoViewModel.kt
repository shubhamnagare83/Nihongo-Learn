package com.example.ui.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.CurriculumCatalog
import com.example.data.local.OfflineDatabase
import com.example.data.local.OfflinePackEntity
import com.example.data.model.DailyHistory
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.data.model.MockResult
import com.example.data.model.ThemeMode
import com.example.data.model.TutorMessage
import com.example.data.model.TutorMode
import com.example.data.model.UserProfile
import com.example.data.remote.GeminiTutorRepository
import com.example.data.remote.LearningRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DataState<out T> {
    data object Loading : DataState<Nothing>
    data class Success<T>(val data: T) : DataState<T>
    data class Error(val message: String) : DataState<Nothing>
}

sealed interface TutorStreamState {
    data object Idle : TutorStreamState
    data object Loading : TutorStreamState
    data class Streaming(val partialText: String) : TutorStreamState
    data class Error(val message: String) : TutorStreamState
}

class NihongoViewModel(
    context: Context,
    private val displayName: String,
    private val repository: LearningRepository = LearningRepository(context),
    private val tutorRepo: GeminiTutorRepository = GeminiTutorRepository(),
    private val offlineDb: OfflineDatabase = OfflineDatabase.getInstance(context)
) : ViewModel() {

    private fun Throwable.extractFirestoreMessage(fallback: String): String {
        val fsErr = generateSequence(this) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        return (fsErr ?: this).localizedMessage ?: fallback
    }

    val profileState: StateFlow<DataState<UserProfile?>> = repository.observeProfile()
        .map<UserProfile?, DataState<UserProfile?>> { DataState.Success(it) }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            emit(DataState.Error(error.extractFirestoreMessage("Failed to load profile.")))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val progressState: StateFlow<DataState<List<LearningProgress>>> = repository.observeProgress()
        .map<List<LearningProgress>, DataState<List<LearningProgress>>> { DataState.Success(it) }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            emit(DataState.Error(error.extractFirestoreMessage("Failed to load learning progress.")))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val mockResultsState: StateFlow<DataState<List<MockResult>>> = repository.observeMockResults()
        .map<List<MockResult>, DataState<List<MockResult>>> { DataState.Success(it) }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            emit(DataState.Error(error.extractFirestoreMessage("Failed to load mock results.")))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val dailyHistoryState: StateFlow<DataState<List<DailyHistory>>> = repository.observeDailyHistory()
        .map<List<DailyHistory>, DataState<List<DailyHistory>>> { DataState.Success(it) }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            emit(DataState.Error(error.extractFirestoreMessage("Failed to load study history.")))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val tutorMessagesState: StateFlow<DataState<List<TutorMessage>>> = repository.observeTutorMessages()
        .map<List<TutorMessage>, DataState<List<TutorMessage>>> { DataState.Success(it) }
        .catch { error ->
            val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
            if (fsErr == null && error is CancellationException) throw error
            emit(DataState.Error(error.extractFirestoreMessage("Failed to load tutor messages.")))
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), DataState.Loading)

    val offlinePacks: StateFlow<List<OfflinePackEntity>> = offlineDb.offlinePackDao()
        .observePacks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _selectedLevel = MutableStateFlow(JlptLevel.N5)
    val selectedLevel: StateFlow<JlptLevel> = _selectedLevel.asStateFlow()

    private val _tutorStreamState = MutableStateFlow<TutorStreamState>(TutorStreamState.Idle)
    val tutorStreamState: StateFlow<TutorStreamState> = _tutorStreamState.asStateFlow()

    private val _bannerMessage = MutableStateFlow<String?>(null)
    val bannerMessage: StateFlow<String?> = _bannerMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureProfile(displayName)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Could not initialize profile." }
        }
        viewModelScope.launch {
            profileState.collect { state ->
                if (state is DataState.Success && state.data != null) {
                    _selectedLevel.value = JlptLevel.fromRaw(state.data.activeLevel)
                }
            }
        }
    }

    fun clearBanner() {
        _bannerMessage.value = null
    }

    fun setLevel(level: JlptLevel) {
        _selectedLevel.value = level
        viewModelScope.launch {
            repository.updateProfilePreferences(activeLevel = level)
                .onFailure { _bannerMessage.value = it.localizedMessage }
        }
    }

    fun updatePreferences(
        dailyGoal: Int? = null,
        themeMode: ThemeMode? = null,
        reminderEnabled: Boolean? = null,
        reminderHour: Int? = null
    ) {
        viewModelScope.launch {
            repository.updateProfilePreferences(
                dailyGoal = dailyGoal,
                themeMode = themeMode,
                reminderEnabled = reminderEnabled,
                reminderHour = reminderHour
            ).onFailure { _bannerMessage.value = it.localizedMessage }
        }
    }

    fun recordReview(itemId: String, itemType: ItemType, level: JlptLevel, isCorrect: Boolean) {
        viewModelScope.launch {
            repository.recordItemReview(itemId, itemType, level, isCorrect)
                .onFailure { _bannerMessage.value = it.localizedMessage }
        }
    }

    fun toggleBookmark(itemId: String, itemType: ItemType, level: JlptLevel) {
        viewModelScope.launch {
            repository.toggleBookmark(itemId, itemType, level)
                .onFailure { _bannerMessage.value = it.localizedMessage }
        }
    }

    fun savePracticeScore(
        level: JlptLevel,
        examType: String,
        score: Int,
        totalQuestions: Int,
        vocabScore: Int = 0,
        grammarScore: Int = 0,
        readingScore: Int = 0,
        listeningScore: Int = 0,
        durationSeconds: Int = 0
    ) {
        viewModelScope.launch {
            repository.saveQuizResult(
                level, examType, score, totalQuestions,
                vocabScore, grammarScore, readingScore, listeningScore, durationSeconds
            ).onFailure { _bannerMessage.value = it.localizedMessage }
        }
    }

    fun downloadOfflinePack(level: JlptLevel) {
        viewModelScope.launch {
            val vocabCount = CurriculumCatalog.vocab(level).size
            val kanjiCount = CurriculumCatalog.kanji(level).size
            val grammarCount = CurriculumCatalog.grammar(level).size
            val readingCount = CurriculumCatalog.readings(level).size
            val listeningCount = CurriculumCatalog.listenings(level).size
            offlineDb.offlinePackDao().savePack(
                OfflinePackEntity(
                    packId = "pack_${level.name.lowercase()}",
                    level = level.name,
                    title = "JLPT ${level.name} Complete Lesson Pack",
                    itemCount = vocabCount + kanjiCount + grammarCount + readingCount + listeningCount,
                    downloadedAtMs = System.currentTimeMillis(),
                    payloadSummary = "$vocabCount vocab · $kanjiCount kanji · $grammarCount grammar · $readingCount reading · $listeningCount listening"
                )
            )
            _bannerMessage.value = "${level.name} offline pack saved for offline study."
        }
    }

    fun removeOfflinePack(packId: String) {
        viewModelScope.launch {
            offlineDb.offlinePackDao().deletePack(packId)
        }
    }

    fun sendTutorPrompt(text: String, mode: TutorMode, level: JlptLevel) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            _tutorStreamState.value = TutorStreamState.Loading
            repository.saveTutorMessage("USER", mode, clean, level)
            try {
                val reply = tutorRepo.streamReply(clean, mode, level) { partial ->
                    _tutorStreamState.value = TutorStreamState.Streaming(partial)
                }
                if (reply.isNotBlank()) {
                    repository.saveTutorMessage("MODEL", mode, reply, level)
                    _tutorStreamState.value = TutorStreamState.Idle
                } else {
                    _tutorStreamState.value = TutorStreamState.Error("Sensei returned an empty response. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e("NihongoViewModel", "Tutor timed out", e)
                _tutorStreamState.value = TutorStreamState.Error("Sensei took too long to reply. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("NihongoViewModel", "Tutor AI failed", e)
                _tutorStreamState.value = TutorStreamState.Error(
                    e.localizedMessage ?: "Failed to reach Gemini AI Tutor. Check connection and try again."
                )
            }
        }
    }

    fun clearTutorError() {
        if (_tutorStreamState.value is TutorStreamState.Error) {
            _tutorStreamState.value = TutorStreamState.Idle
        }
    }
}
