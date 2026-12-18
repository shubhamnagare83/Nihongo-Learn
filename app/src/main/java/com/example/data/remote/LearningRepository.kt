package com.example.data.remote

import android.content.Context
import com.example.R
import com.example.data.model.DailyHistory
import com.example.data.model.ItemType
import com.example.data.model.JlptLevel
import com.example.data.model.LearningProgress
import com.example.data.model.MockResult
import com.example.data.model.ThemeMode
import com.example.data.model.TutorMessage
import com.example.data.model.TutorMode
import com.example.data.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

class LearningRepository(private val db: FirebaseFirestore) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("Please sign in with Google before accessing cloud progress.")

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    private fun sanitizeId(raw: String): String =
        raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120).ifBlank { "item" }

    private fun <T> Flow<T>.guardFirestoreErrors(uid: String, op: OperationType, path: String): Flow<T> =
        catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val ex = firestoreError ?: (error as? Exception)
            if (ex != null && auth.currentUser?.uid == uid) {
                handleFirestoreError(ex, op, path)
            }
            throw error
        }

    fun observeProfile(): Flow<UserProfile?> = flow {
        val uid = requireUserId()
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { it.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .guardFirestoreErrors(uid, OperationType.GET, path)
        )
    }

    fun observeProgress(): Flow<List<LearningProgress>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/progress"
        emitAll(
            db.collection("users").document(uid).collection("progress")
                .snapshots()
                .map { snap -> snap.toObjects(LearningProgress::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .guardFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeMockResults(): Flow<List<MockResult>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/mockResults"
        emitAll(
            db.collection("users").document(uid).collection("mockResults")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .limit(30)
                .snapshots()
                .map { snap -> snap.toObjects(MockResult::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .guardFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeDailyHistory(): Flow<List<DailyHistory>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/dailyHistory"
        emitAll(
            db.collection("users").document(uid).collection("dailyHistory")
                .orderBy("dateKey", Query.Direction.DESCENDING)
                .limit(14)
                .snapshots()
                .map { snap -> snap.toObjects(DailyHistory::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .guardFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeTutorMessages(): Flow<List<TutorMessage>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/tutorMessages"
        emitAll(
            db.collection("users").document(uid).collection("tutorMessages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .limit(60)
                .snapshots()
                .map { snap -> snap.toObjects(TutorMessage::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .guardFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    suspend fun ensureProfile(displayName: String): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
            path = ref.path
            val snap = ref.get().await()
            if (!snap.exists()) {
                val safeName = displayName.trim().take(80).ifBlank { "Learner" }
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "activeLevel" to "N5",
                    "dailyGoal" to 20L,
                    "todayCompleted" to 0L,
                    "lastStudyDate" to todayKey(),
                    "streakDays" to 0L,
                    "longestStreak" to 0L,
                    "darkThemeMode" to "SYSTEM",
                    "reminderEnabled" to true,
                    "reminderHour" to 20L,
                    "totalXp" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun updateProfilePreferences(
        activeLevel: JlptLevel? = null,
        dailyGoal: Int? = null,
        themeMode: ThemeMode? = null,
        reminderEnabled: Boolean? = null,
        reminderHour: Int? = null
    ): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
            path = ref.path
            val updates = mutableMapOf<String, Any>(
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (activeLevel != null) updates["activeLevel"] = activeLevel.name
            if (dailyGoal != null) updates["dailyGoal"] = dailyGoal.coerceIn(5, 200).toLong()
            if (themeMode != null) updates["darkThemeMode"] = themeMode.name
            if (reminderEnabled != null) updates["reminderEnabled"] = reminderEnabled
            if (reminderHour != null) updates["reminderHour"] = reminderHour.coerceIn(0, 23).toLong()
            ref.update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun recordItemReview(
        itemId: String,
        itemType: ItemType,
        level: JlptLevel,
        isCorrect: Boolean,
        toggleBookmark: Boolean = false
    ): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}/progress/$itemId"
        return try {
            val uid = requireUserId()
            val key = sanitizeId("${itemType.name.lowercase()}_${itemId}")
            val ref = db.collection("users").document(uid).collection("progress").document(key)
            path = ref.path
            val today = todayKey()
            val snap = ref.get().await()
            if (!snap.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "itemType" to itemType.name,
                    "level" to level.name,
                    "mastery" to if (isCorrect) 1L else 0L,
                    "correctCount" to if (isCorrect) 1L else 0L,
                    "wrongCount" to if (isCorrect) 0L else 1L,
                    "weak" to !isCorrect,
                    "bookmarked" to toggleBookmark,
                    "lastReviewedDate" to today,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            } else {
                val curMastery = (snap.data?.get("mastery") as? Number)?.toLong() ?: 0L
                val curCorrect = (snap.data?.get("correctCount") as? Number)?.toLong() ?: 0L
                val curWrong = (snap.data?.get("wrongCount") as? Number)?.toLong() ?: 0L
                val curBookmark = (snap.data?.get("bookmarked") as? Boolean) ?: false
                val nextMastery = if (isCorrect) (curMastery + 1L).coerceAtMost(5L) else (curMastery - 1L).coerceAtLeast(0L)
                val nextWeak = !isCorrect || nextMastery <= 1L
                val updates = mapOf(
                    "mastery" to nextMastery,
                    "correctCount" to (curCorrect + if (isCorrect) 1L else 0L).coerceAtMost(10000L),
                    "wrongCount" to (curWrong + if (isCorrect) 0L else 1L).coerceAtMost(10000L),
                    "weak" to nextWeak,
                    "bookmarked" to if (toggleBookmark) !curBookmark else curBookmark,
                    "lastReviewedDate" to today,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.update(updates).await()
            }
            if (!toggleBookmark) {
                bumpStudyStats(
                    uid = uid,
                    wordsDelta = if (itemType == ItemType.VOCAB) 1L else 0L,
                    kanjiDelta = if (itemType == ItemType.KANJI) 1L else 0L,
                    grammarDelta = if (itemType == ItemType.GRAMMAR) 1L else 0L,
                    quizDelta = 0L,
                    xpDelta = if (isCorrect) 10L else 4L
                )
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun toggleBookmark(itemId: String, itemType: ItemType, level: JlptLevel): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}/progress/$itemId"
        return try {
            val uid = requireUserId()
            val key = sanitizeId("${itemType.name.lowercase()}_${itemId}")
            val ref = db.collection("users").document(uid).collection("progress").document(key)
            path = ref.path
            val snap = ref.get().await()
            if (!snap.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "itemType" to itemType.name,
                    "level" to level.name,
                    "mastery" to 0L,
                    "correctCount" to 0L,
                    "wrongCount" to 0L,
                    "weak" to false,
                    "bookmarked" to true,
                    "lastReviewedDate" to todayKey(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            } else {
                val cur = (snap.data?.get("bookmarked") as? Boolean) ?: false
                ref.update(
                    mapOf("bookmarked" to !cur, "updatedAt" to FieldValue.serverTimestamp())
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveQuizResult(
        level: JlptLevel,
        examType: String,
        score: Int,
        totalQuestions: Int,
        vocabScore: Int,
        grammarScore: Int,
        readingScore: Int,
        listeningScore: Int,
        durationSeconds: Int
    ): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}/mockResults"
        return try {
            val uid = requireUserId()
            val resultId = sanitizeId("${examType.lowercase()}_${UUID.randomUUID()}")
            val ref = db.collection("users").document(uid).collection("mockResults").document(resultId)
            path = ref.path
            val safeTotal = totalQuestions.coerceIn(1, 500)
            val safeScore = score.coerceIn(0, safeTotal)
            val passed = (safeScore.toFloat() / safeTotal.toFloat()) >= 0.6f
            val payload = mapOf(
                "userId" to uid,
                "level" to level.name,
                "examType" to examType,
                "score" to safeScore.toLong(),
                "totalQuestions" to safeTotal.toLong(),
                "vocabScore" to vocabScore.coerceIn(0, 500).toLong(),
                "grammarScore" to grammarScore.coerceIn(0, 500).toLong(),
                "readingScore" to readingScore.coerceIn(0, 500).toLong(),
                "listeningScore" to listeningScore.coerceIn(0, 500).toLong(),
                "durationSeconds" to durationSeconds.coerceIn(0, 18000).toLong(),
                "passed" to passed,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            ref.set(payload).await()
            bumpStudyStats(
                uid = uid,
                wordsDelta = vocabScore.toLong(),
                kanjiDelta = 0L,
                grammarDelta = grammarScore.toLong(),
                quizDelta = 1L,
                xpDelta = (safeScore * 15L).coerceAtLeast(20L)
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveTutorMessage(role: String, mode: TutorMode, text: String, level: JlptLevel): Result<Unit> {
        var path = "users/${auth.currentUser?.uid ?: "unauthenticated"}/tutorMessages"
        return try {
            val uid = requireUserId()
            val msgId = sanitizeId("msg_${UUID.randomUUID()}")
            val ref = db.collection("users").document(uid).collection("tutorMessages").document(msgId)
            path = ref.path
            val safeText = text.trim().take(8000)
            if (safeText.isEmpty()) return Result.success(Unit)
            val payload = mapOf(
                "userId" to uid,
                "role" to role,
                "mode" to mode.name,
                "text" to safeText,
                "level" to level.name,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            ref.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    private suspend fun bumpStudyStats(
        uid: String,
        wordsDelta: Long,
        kanjiDelta: Long,
        grammarDelta: Long,
        quizDelta: Long,
        xpDelta: Long
    ) {
        val today = todayKey()
        val yesterday = yesterdayKey()

        // Update dailyHistory/{today}
        val histRef = db.collection("users").document(uid).collection("dailyHistory").document(today)
        val histSnap = histRef.get().await()
        if (!histSnap.exists()) {
            histRef.set(
                mapOf(
                    "userId" to uid,
                    "dateKey" to today,
                    "wordsReviewed" to wordsDelta.coerceIn(0L, 5000L),
                    "kanjiReviewed" to kanjiDelta.coerceIn(0L, 5000L),
                    "grammarReviewed" to grammarDelta.coerceIn(0L, 5000L),
                    "quizzesCompleted" to quizDelta.coerceIn(0L, 500L),
                    "minutesStudied" to 2L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } else {
            val w = (histSnap.data?.get("wordsReviewed") as? Number)?.toLong() ?: 0L
            val k = (histSnap.data?.get("kanjiReviewed") as? Number)?.toLong() ?: 0L
            val g = (histSnap.data?.get("grammarReviewed") as? Number)?.toLong() ?: 0L
            val q = (histSnap.data?.get("quizzesCompleted") as? Number)?.toLong() ?: 0L
            val m = (histSnap.data?.get("minutesStudied") as? Number)?.toLong() ?: 0L
            histRef.update(
                mapOf(
                    "wordsReviewed" to (w + wordsDelta).coerceIn(0L, 5000L),
                    "kanjiReviewed" to (k + kanjiDelta).coerceIn(0L, 5000L),
                    "grammarReviewed" to (g + grammarDelta).coerceIn(0L, 5000L),
                    "quizzesCompleted" to (q + quizDelta).coerceIn(0L, 500L),
                    "minutesStudied" to (m + 1L).coerceIn(0L, 1440L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        }

        // Update profile streak & XP
        val profileRef = db.collection("users").document(uid)
        val profileSnap = profileRef.get().await()
        if (profileSnap.exists()) {
            val lastDate = profileSnap.data?.get("lastStudyDate") as? String ?: ""
            val curToday = (profileSnap.data?.get("todayCompleted") as? Number)?.toLong() ?: 0L
            val curStreak = (profileSnap.data?.get("streakDays") as? Number)?.toLong() ?: 0L
            val curLongest = (profileSnap.data?.get("longestStreak") as? Number)?.toLong() ?: 0L
            val curXp = (profileSnap.data?.get("totalXp") as? Number)?.toLong() ?: 0L

            val newToday = if (lastDate == today) curToday + 1L else 1L
            val newStreak = when {
                lastDate == today && curStreak > 0L -> curStreak
                lastDate == yesterday -> curStreak + 1L
                else -> 1L
            }.coerceIn(0L, 3650L)
            val newLongest = maxOf(curLongest, newStreak)

            profileRef.update(
                mapOf(
                    "todayCompleted" to newToday.coerceIn(0L, 1000L),
                    "lastStudyDate" to today,
                    "streakDays" to newStreak,
                    "longestStreak" to newLongest,
                    "totalXp" to (curXp + xpDelta).coerceIn(0L, 10000000L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
        }
    }
}
