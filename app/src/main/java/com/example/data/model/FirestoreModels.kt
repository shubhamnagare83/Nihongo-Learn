package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Learner",
    val activeLevel: String = "N5",
    val dailyGoal: Long = 20L,
    val todayCompleted: Long = 0L,
    val lastStudyDate: String = "",
    val streakDays: Long = 0L,
    val longestStreak: Long = 0L,
    val darkThemeMode: String = "SYSTEM",
    val reminderEnabled: Boolean = true,
    val reminderHour: Long = 20L,
    val totalXp: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LearningProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemType: String = "VOCAB",
    val level: String = "N5",
    val mastery: Long = 0L,
    val correctCount: Long = 0L,
    val wrongCount: Long = 0L,
    val weak: Boolean = false,
    val bookmarked: Boolean = false,
    val lastReviewedDate: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class MockResult(
    @DocumentId val id: String = "",
    val userId: String = "",
    val level: String = "N5",
    val examType: String = "MOCK",
    val score: Long = 0L,
    val totalQuestions: Long = 1L,
    val vocabScore: Long = 0L,
    val grammarScore: Long = 0L,
    val readingScore: Long = 0L,
    val listeningScore: Long = 0L,
    val durationSeconds: Long = 0L,
    val passed: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class DailyHistory(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dateKey: String = "",
    val wordsReviewed: Long = 0L,
    val kanjiReviewed: Long = 0L,
    val grammarReviewed: Long = 0L,
    val quizzesCompleted: Long = 0L,
    val minutesStudied: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TutorMessage(
    @DocumentId val id: String = "",
    val userId: String = "",
    val role: String = "USER",
    val mode: String = "CHAT",
    val text: String = "",
    val level: String = "N5",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
