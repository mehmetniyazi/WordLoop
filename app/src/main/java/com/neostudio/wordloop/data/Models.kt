package com.neostudio.wordloop.data

import com.neostudio.wordloop.data.db.WordEntity
import com.neostudio.wordloop.data.db.WordSource
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

data class Word(
    val id: Long,
    val term: String,
    val translation: String,
    val sentence: String,
    val sentenceTranslation: String,
    val level: Int,
    val source: WordSource,
    val addedOn: LocalDate,
    val weekStart: LocalDate,
    val nextReview: LocalDate,
) {
    val isKnown get() = level >= LearningPattern.KNOWN_LEVEL
}

fun WordEntity.toWord() = Word(
    id = id,
    term = term,
    translation = translation,
    sentence = sentence,
    sentenceTranslation = sentenceTranslation,
    level = level,
    source = source,
    addedOn = LocalDate.ofEpochDay(addedAt),
    weekStart = LocalDate.ofEpochDay(weekStart),
    nextReview = LocalDate.ofEpochDay(nextReviewDay),
)

/** What the user typed or picked, before it is saved. */
data class WordDraft(
    val term: String,
    val translation: String,
    val sentence: String,
    val sentenceTranslation: String = "",
    val source: WordSource = WordSource.Text,
)

enum class WeekStatus { Current, Waiting, ReviewReady, Reviewed }

data class WeekGroup(
    val weekStart: LocalDate,
    val title: String,
    val range: String,
    val status: WeekStatus,
    val unlockDay: LocalDate,
    val words: List<Word>,
)

data class Settings(
    val learningLanguage: String = "English",
    val nativeLanguage: String = "Turkish",
    val dailyGoal: Int = 10,
)

/** Fill-in-the-blank: the word, its sentence, and the four options shown. */
data class ClozeQuestion(val word: Word, val options: List<String>)

data class TodayState(
    val today: LocalDate,
    val settings: Settings,
    val streak: Int,
    val xpThisWeek: Int,
    val wordsKnown: Int,
    val practisedToday: Int,
    val newCount: Int,
    val dueCount: Int,
    val reviewWeek: WeekGroup?,
    val addedToday: List<Word>,
    val totalWords: Int,
)

object Dates {
    private val monthDay = DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH)
    private val day = DateTimeFormatter.ofPattern("d", Locale.ENGLISH)
    private val long = DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.ENGLISH)

    fun long(date: LocalDate): String = long.format(date)
    fun short(date: LocalDate): String = monthDay.format(date)

    /** "Dec 14 – 20" or "Nov 30 – Dec 6". */
    fun range(start: LocalDate, end: LocalDate): String =
        if (start.month == end.month) "${monthDay.format(start)} – ${day.format(end)}" else "${monthDay.format(start)} – ${monthDay.format(end)}"

    /** "Today", "Thu" within this week, else "Dec 12". */
    fun added(date: LocalDate, today: LocalDate): String = when {
        date == today -> "Today"
        LearningPattern.weekStart(date) == LearningPattern.weekStart(today) -> date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
        else -> monthDay.format(date)
    }
}

object Languages {
    val all = listOf("English", "Turkish", "German", "Spanish", "French", "Italian", "Portuguese", "Japanese")

    fun code(language: String) = when (language) {
        "English" -> "EN"; "Turkish" -> "TR"; "German" -> "DE"; "Spanish" -> "ES"; "French" -> "FR"
        "Italian" -> "IT"; "Portuguese" -> "PT"; "Japanese" -> "JA"; else -> language.take(2).uppercase()
    }
}
