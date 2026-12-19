package com.neostudio.wordloop.data

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

/** The rules from docs/LEARNING_PATTERN.md, kept free of Android so they are easy to test. */
object LearningPattern {
    const val MAX_LEVEL = 5
    const val KNOWN_LEVEL = 4
    const val XP_NEW_WORD = 10
    const val XP_REVIEW = 5
    const val XP_WEEKLY_REVIEW = 50

    /** Days until a word at [level] comes back. Level 0 means "again in this session". */
    fun intervalDays(level: Int): Long = when (level.coerceIn(0, MAX_LEVEL)) {
        0 -> 0
        1 -> 1
        2 -> 3
        3 -> 7
        4 -> 14
        else -> 30
    }

    /** Correct: up one level. Wrong: back to level 1. */
    fun nextLevel(level: Int, correct: Boolean): Int = if (correct) (level + 1).coerceAtMost(MAX_LEVEL) else 1

    fun weekStart(day: LocalDate): LocalDate = day.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    /** A week's review unlocks 7 days after it closes on Sunday: Mon Dec 7 → Sun Dec 20. */
    fun reviewUnlockDay(weekStart: LocalDate): LocalDate = weekStart.plusDays(13)

    /** Days in a row, ending today or yesterday, with at least one answer. */
    fun streak(activeDays: Set<Long>, today: LocalDate): Int {
        var day = today.toEpochDay()
        if (day !in activeDays) day -= 1
        var count = 0
        while (day in activeDays) { count++; day-- }
        return count
    }
}
