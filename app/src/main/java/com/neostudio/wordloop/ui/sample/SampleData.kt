package com.neostudio.wordloop.ui.sample

import com.neostudio.wordloop.data.ClozeQuestion
import com.neostudio.wordloop.data.LearningPattern
import com.neostudio.wordloop.data.Settings
import com.neostudio.wordloop.data.TodayState
import com.neostudio.wordloop.data.Word
import com.neostudio.wordloop.data.WordRepository
import com.neostudio.wordloop.data.db.WordSource
import java.time.LocalDate

/** Fake data for @Preview only. The running app reads everything from the Room database. */
object SampleData {
    val today: LocalDate = LocalDate.of(2026, 12, 20)
    private var nextId = 1L
    private fun w(term: String, tr: String, s: String, st: String, level: Int, daysAgo: Long, src: WordSource = WordSource.Text): Word {
        val added = today.minusDays(daysAgo)
        return Word(nextId++, term, tr, s, st, level, src, added, LearningPattern.weekStart(added), today)
    }

    val words = listOf(
        w("serendipity", "mutlu tesadüf", "Finding that café was pure serendipity.", "O kafeyi bulmak tam bir mutlu tesadüftü.", 0, 0, WordSource.Screenshot),
        w("reluctant", "isteksiz", "She was reluctant to leave the party early.", "Partiden erken ayrılmaya isteksizdi.", 0, 0),
        w("meticulous", "titiz", "He keeps meticulous notes of every meeting.", "Her toplantının titiz notlarını tutar.", 2, 3, WordSource.Screenshot),
        w("ubiquitous", "her yerde bulunan", "Phones are ubiquitous these days.", "Telefonlar bugünlerde her yerde.", 3, 8),
        w("eloquent", "etkili konuşan", "She gave an eloquent speech.", "Etkileyici bir konuşma yaptı.", 4, 10),
        w("vivid", "canlı", "I have vivid memories of that summer.", "O yaza dair canlı anılarım var.", 5, 19),
    )

    val weeks = WordRepository.groupByWeek(words, emptySet(), today)

    val quiz = words.take(3).map { ClozeQuestion(it, listOf(it.term, "fragile", "hollow", "thrive").shuffled()) }

    val todayState = TodayState(
        today = today, settings = Settings(), streak = 12, xpThisWeek = 340, wordsKnown = 2, practisedToday = 4,
        newCount = 2, dueCount = 3, reviewWeek = weeks.firstOrNull { it.title == "Last week" },
        addedToday = words.filter { it.addedOn == today }, totalWords = words.size,
    )

    /** Stand-in for screenshot text recognition, which is not built yet. */
    const val recognizedText = "Honestly, finding that tiny café was pure serendipity. The owner was meticulous about every cup, and the place felt cozy despite the cumbersome old furniture."
}
