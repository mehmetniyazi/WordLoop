package com.neostudio.wordloop.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class WordSource { Text, Screenshot }

/**
 * One word the user added. Dates are stored as epoch days (LocalDate.toEpochDay()).
 * [weekStart] is the Monday of the week the word was added in: that is its loop.
 */
@Entity(tableName = "words", indices = [Index("weekStart"), Index("nextReviewDay")])
data class WordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val term: String,
    val translation: String,
    val sentence: String,
    val sentenceTranslation: String,
    val sourceLanguage: String,
    val targetLanguage: String,
    val source: WordSource,
    val addedAt: Long,
    val weekStart: Long,
    /** Leitner level 0–5. 0 = new, never answered correctly. */
    val level: Int = 0,
    val nextReviewDay: Long,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
)

/** One answer in a session. Drives XP, streak and "practised today". */
@Entity(
    tableName = "review_log",
    foreignKeys = [ForeignKey(entity = WordEntity::class, parentColumns = ["id"], childColumns = ["wordId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("wordId"), Index("day")],
)
data class ReviewLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val wordId: Long,
    val day: Long,
    val at: Long,
    val correct: Boolean,
    val xp: Int,
)

/** A week whose weekly review was finished. */
@Entity(tableName = "week_reviews")
data class WeekReviewEntity(
    @PrimaryKey val weekStart: Long,
    val reviewedDay: Long,
    val xp: Int,
)

/** Single-row user settings. */
@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey val id: Int = 1,
    val learningLanguage: String = "English",
    val nativeLanguage: String = "Turkish",
    val dailyGoal: Int = 10,
)
