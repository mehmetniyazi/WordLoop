package com.neostudio.wordloop.data

import com.neostudio.wordloop.data.db.ReviewLogEntity
import com.neostudio.wordloop.data.db.SettingsEntity
import com.neostudio.wordloop.data.db.WeekReviewEntity
import com.neostudio.wordloop.data.db.WordEntity
import com.neostudio.wordloop.data.db.WordLoopDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.time.LocalDate

/** The single place the app reads and writes its data. Everything stays in the local Room database. */
class WordRepository(
    private val dao: WordLoopDao,
    private val today: () -> LocalDate = { LocalDate.now() },
    private val now: () -> Long = { System.currentTimeMillis() },
) {
    val settings: Flow<Settings> = dao.observeSettings().map { it?.toSettings() ?: Settings() }

    val words: Flow<List<Word>> = dao.observeWords().map { list -> list.map { it.toWord() } }

    val weeks: Flow<List<WeekGroup>> = combine(words, dao.observeWeekReviews()) { words, reviews ->
        groupByWeek(words, reviews.map { it.weekStart }.toSet(), today())
    }

    val todayState: Flow<TodayState> = combine(words, weeks, dao.observeLog(), dao.observeWeekReviews(), settings) { words, weeks, log, reviews, settings ->
        val day = today()
        val dayNum = day.toEpochDay()
        val weekStart = LearningPattern.weekStart(day).toEpochDay()
        TodayState(
            today = day,
            settings = settings,
            streak = LearningPattern.streak(log.map { it.day }.toSet(), day),
            xpThisWeek = log.filter { it.day >= weekStart }.sumOf { it.xp } + reviews.filter { it.reviewedDay >= weekStart }.sumOf { it.xp },
            wordsKnown = words.count { it.isKnown },
            practisedToday = log.filter { it.day == dayNum }.map { it.wordId }.distinct().size,
            newCount = words.count { it.level == 0 }.coerceAtMost(settings.dailyGoal),
            dueCount = words.count { it.level > 0 && it.nextReview <= day },
            reviewWeek = weeks.firstOrNull { it.status == WeekStatus.ReviewReady },
            addedToday = words.filter { it.addedOn == day },
            totalWords = words.size,
        )
    }

    suspend fun addWords(drafts: List<WordDraft>, settings: Settings) {
        val day = today()
        val entities = drafts.filter { it.term.isNotBlank() }.map {
            WordEntity(
                term = it.term.trim(),
                translation = it.translation.trim(),
                sentence = it.sentence.trim(),
                sentenceTranslation = it.sentenceTranslation.trim(),
                sourceLanguage = settings.learningLanguage,
                targetLanguage = settings.nativeLanguage,
                source = it.source,
                addedAt = day.toEpochDay(),
                weekStart = LearningPattern.weekStart(day).toEpochDay(),
                nextReviewDay = day.toEpochDay(),
            )
        }
        if (entities.isNotEmpty()) dao.insertWords(entities)
    }

    suspend fun deleteWord(id: Long) {
        dao.wordsByIds(listOf(id)).firstOrNull()?.let { dao.deleteWord(it) }
    }

    /** Applies the Leitner rule to one answer and logs it for XP and streak. */
    suspend fun recordAnswer(wordId: Long, correct: Boolean) {
        val word = dao.wordsByIds(listOf(wordId)).firstOrNull() ?: return
        val day = today()
        val newLevel = LearningPattern.nextLevel(word.level, correct)
        val xp = when {
            !correct -> 0
            word.level == 0 -> LearningPattern.XP_NEW_WORD
            else -> LearningPattern.XP_REVIEW
        }
        dao.recordAnswer(
            word.copy(
                level = newLevel,
                nextReviewDay = day.plusDays(LearningPattern.intervalDays(newLevel)).toEpochDay(),
                correctCount = word.correctCount + if (correct) 1 else 0,
                wrongCount = word.wrongCount + if (correct) 0 else 1,
            ),
            ReviewLogEntity(wordId = wordId, day = day.toEpochDay(), at = now(), correct = correct, xp = xp),
        )
    }

    suspend fun finishWeeklyReview(weekStart: LocalDate) {
        dao.insertWeekReview(WeekReviewEntity(weekStart.toEpochDay(), today().toEpochDay(), LearningPattern.XP_WEEKLY_REVIEW))
    }

    suspend fun updateSettings(settings: Settings) {
        dao.upsertSettings(SettingsEntity(learningLanguage = settings.learningLanguage, nativeLanguage = settings.nativeLanguage, dailyGoal = settings.dailyGoal))
    }

    /** Today's session: new words to meet on flashcards, then a quiz over new + due words. */
    suspend fun dailySession(goal: Int): Session {
        val all = dao.allWords().map { it.toWord() }
        val day = today()
        val newWords = all.filter { it.level == 0 }.sortedBy { it.addedOn }.take(goal)
        val due = all.filter { it.level > 0 && it.nextReview <= day }.sortedBy { it.nextReview }.take(goal)
        return Session(learn = newWords, questions = (newWords + due).map { question(it, all) })
    }

    /** Every word of one week, including the ones already known. */
    suspend fun weeklyReview(weekStart: LocalDate): Session {
        val all = dao.allWords().map { it.toWord() }
        val week = all.filter { it.weekStart == weekStart }.shuffled()
        return Session(learn = emptyList(), questions = week.map { question(it, all) }, weekStart = weekStart)
    }

    private fun question(word: Word, pool: List<Word>): ClozeQuestion {
        val others = pool.map { it.term }.filter { !it.equals(word.term, ignoreCase = true) }.distinct().shuffled()
        val fillers = FALLBACK_DISTRACTORS.filter { f -> !f.equals(word.term, true) && others.none { it.equals(f, true) } }.shuffled()
        return ClozeQuestion(word, (listOf(word.term) + (others + fillers).take(3)).shuffled())
    }

    private fun SettingsEntity.toSettings() = Settings(learningLanguage, nativeLanguage, dailyGoal)

    companion object {
        /** Used as wrong options until the user has enough words of their own. */
        val FALLBACK_DISTRACTORS = listOf("window", "quickly", "borrow", "gentle", "weather", "careful", "journey", "simple", "honest", "silent")

        fun groupByWeek(words: List<Word>, reviewed: Set<Long>, today: LocalDate): List<WeekGroup> {
            val thisWeek = LearningPattern.weekStart(today)
            return words.groupBy { it.weekStart }.toSortedMap(compareByDescending { it }).map { (start, list) ->
                val end = start.plusDays(6)
                val unlock = LearningPattern.reviewUnlockDay(start)
                val status = when {
                    start == thisWeek -> WeekStatus.Current
                    start.toEpochDay() in reviewed -> WeekStatus.Reviewed
                    !today.isBefore(unlock) -> WeekStatus.ReviewReady
                    else -> WeekStatus.Waiting
                }
                val title = when (start) {
                    thisWeek -> "This week"
                    thisWeek.minusWeeks(1) -> "Last week"
                    else -> Dates.range(start, end)
                }
                WeekGroup(start, title, Dates.range(start, end), status, unlock, list.sortedByDescending { it.addedOn })
            }
        }
    }
}

data class Session(val learn: List<Word>, val questions: List<ClozeQuestion>, val weekStart: LocalDate? = null)
