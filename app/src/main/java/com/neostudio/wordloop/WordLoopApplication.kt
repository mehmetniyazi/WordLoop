package com.neostudio.wordloop

import android.app.Application
import com.neostudio.wordloop.data.WordRepository
import com.neostudio.wordloop.data.db.WordLoopDatabase

class WordLoopApplication : Application() {
    val repository: WordRepository by lazy { WordRepository(WordLoopDatabase.create(this).dao()) }
}
