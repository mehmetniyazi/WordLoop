package com.neostudio.wordloop.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WordLoopDao {
    @Query("SELECT * FROM words ORDER BY addedAt DESC")
    fun observeWords(): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE id IN (:ids)")
    suspend fun wordsByIds(ids: List<Long>): List<WordEntity>

    @Query("SELECT * FROM words")
    suspend fun allWords(): List<WordEntity>

    @Insert
    suspend fun insertWords(words: List<WordEntity>): List<Long>

    @Update
    suspend fun updateWord(word: WordEntity)

    @Delete
    suspend fun deleteWord(word: WordEntity)

    @Query("SELECT * FROM review_log")
    fun observeLog(): Flow<List<ReviewLogEntity>>

    @Insert
    suspend fun insertLog(entry: ReviewLogEntity)

    @Query("SELECT * FROM week_reviews")
    fun observeWeekReviews(): Flow<List<WeekReviewEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeekReview(review: WeekReviewEntity)

    @Query("SELECT * FROM settings WHERE id = 1")
    fun observeSettings(): Flow<SettingsEntity?>

    @Upsert
    suspend fun upsertSettings(settings: SettingsEntity)

    /** Saves an answer: the word's new level and the log entry, together. */
    @Transaction
    suspend fun recordAnswer(updated: WordEntity, entry: ReviewLogEntity) {
        updateWord(updated)
        insertLog(entry)
    }
}
