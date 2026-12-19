package com.neostudio.wordloop.ui.sample

/** Placeholder data for the design phase. Replaced by Room + the translator later. */
enum class WordSource { Text, Screenshot }

data class Word(
    val term: String,
    val translation: String,
    val sentence: String,
    val sentenceTranslation: String,
    val mastery: Int,
    val source: WordSource = WordSource.Text,
    val addedOn: String = "Today",
)

enum class WeekStatus { Current, ReviewReady, Reviewed }

data class WeekGroup(val title: String, val range: String, val status: WeekStatus, val words: List<Word>)

object SampleData {
    val today = listOf(
        Word("serendipity", "mutlu tesadüf", "Finding that café was pure serendipity.", "O kafeyi bulmak tam bir mutlu tesadüftü.", 1, WordSource.Screenshot),
        Word("reluctant", "isteksiz", "She was reluctant to leave the party early.", "Partiden erken ayrılmaya isteksizdi.", 0),
        Word("thrive", "gelişmek, serpilmek", "Plants thrive in this kind of light.", "Bitkiler bu tür ışıkta gelişir.", 2),
    )

    val thisWeek = today + listOf(
        Word("cumbersome", "hantal", "The old laptop was heavy and cumbersome.", "Eski dizüstü ağır ve hantaldı.", 3, addedOn = "Fri"),
        Word("meticulous", "titiz", "He keeps meticulous notes of every meeting.", "Her toplantının titiz notlarını tutar.", 2, WordSource.Screenshot, "Thu"),
        Word("wander", "dolaşmak", "We wandered through the old town all afternoon.", "Bütün öğleden sonra eski şehirde dolaştık.", 4, addedOn = "Tue"),
    )

    val lastWeek = listOf(
        Word("ubiquitous", "her yerde bulunan", "Phones are ubiquitous these days.", "Telefonlar bugünlerde her yerde.", 3, addedOn = "Dec 12"),
        Word("eloquent", "etkili konuşan", "She gave an eloquent speech.", "Etkileyici bir konuşma yaptı.", 4, addedOn = "Dec 10"),
        Word("fragile", "kırılgan", "Handle the box carefully, it's fragile.", "Kutuyu dikkatli taşı, kırılgan.", 2, WordSource.Screenshot, "Dec 9"),
    )

    val weeks = listOf(
        WeekGroup("This week", "Dec 14 – 20", WeekStatus.Current, thisWeek),
        WeekGroup("Last week", "Dec 7 – 13", WeekStatus.ReviewReady, lastWeek),
        WeekGroup("Nov 30 – Dec 6", "Nov 30 – Dec 6", WeekStatus.Reviewed, listOf(
            Word("hollow", "içi boş", "The tree trunk was hollow.", "Ağacın gövdesinin içi boştu.", 5, addedOn = "Dec 3"),
            Word("vivid", "canlı", "I have vivid memories of that summer.", "O yaza dair canlı anılarım var.", 5, addedOn = "Dec 1"),
        )),
    )

    /** Fill-in-the-blank: the word, its sentence, and the options shown. */
    data class ClozeQuestion(val word: Word, val options: List<String>)

    val quiz = listOf(
        ClozeQuestion(lastWeek[0], listOf("fragile", "ubiquitous", "eloquent", "hollow")),
        ClozeQuestion(lastWeek[1], listOf("eloquent", "cumbersome", "vivid", "reluctant")),
        ClozeQuestion(lastWeek[2], listOf("meticulous", "thrive", "fragile", "wander")),
    )

    val recognizedText = "Honestly, finding that tiny café was pure serendipity. The owner was meticulous about every cup, and the place felt cozy despite the cumbersome old furniture."

    val languages = listOf("English", "Turkish", "German", "Spanish", "French", "Italian", "Portuguese", "Japanese")
}
