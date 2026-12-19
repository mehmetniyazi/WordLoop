package com.neostudio.wordloop.data

import com.neostudio.wordloop.data.db.WordSource
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class LearningPatternTest {
    @Test fun correctMovesUpAndCapsAtFive() {
        assertEquals(1, LearningPattern.nextLevel(0, true))
        assertEquals(5, LearningPattern.nextLevel(5, true))
    }

    @Test fun wrongGoesBackToLevelOne() {
        assertEquals(1, LearningPattern.nextLevel(4, false))
        assertEquals(1, LearningPattern.nextLevel(0, false))
    }

    @Test fun intervalsFollowTheTable() {
        assertEquals(listOf(0L, 1, 3, 7, 14, 30), (0..5).map { LearningPattern.intervalDays(it) })
    }

    @Test fun weekStartsOnMonday() {
        assertEquals(LocalDate.of(2026, 12, 14), LearningPattern.weekStart(LocalDate.of(2026, 12, 20)))
        assertEquals(LocalDate.of(2026, 12, 14), LearningPattern.weekStart(LocalDate.of(2026, 12, 14)))
    }

    @Test fun reviewUnlocksSevenDaysAfterTheWeekCloses() {
        // Words added Dec 7–13 unlock their review on Dec 20.
        assertEquals(LocalDate.of(2026, 12, 20), LearningPattern.reviewUnlockDay(LocalDate.of(2026, 12, 7)))
    }

    @Test fun streakCountsBackFromTodayOrYesterday() {
        val today = LocalDate.of(2026, 12, 20)
        val d = { n: Long -> today.minusDays(n).toEpochDay() }
        assertEquals(3, LearningPattern.streak(setOf(d(0), d(1), d(2), d(4)), today))
        assertEquals(2, LearningPattern.streak(setOf(d(1), d(2)), today))
        assertEquals(0, LearningPattern.streak(setOf(d(2)), today))
    }

    @Test fun weeksGetTheRightStatus() {
        val today = LocalDate.of(2026, 12, 20)
        fun word(id: Long, added: LocalDate) = Word(id, "w$id", "", "", "", 0, WordSource.Text, added, LearningPattern.weekStart(added), added)
        val weeks = WordRepository.groupByWeek(
            listOf(word(1, today), word(2, LocalDate.of(2026, 12, 9)), word(3, LocalDate.of(2026, 12, 1))),
            reviewed = setOf(LocalDate.of(2026, 11, 30).toEpochDay()),
            today = today,
        )
        assertEquals(listOf(WeekStatus.Current, WeekStatus.ReviewReady, WeekStatus.Reviewed), weeks.map { it.status })
        assertEquals(listOf("This week", "Last week", "Nov 30 – Dec 6"), weeks.map { it.title })
    }
}
