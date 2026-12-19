package com.neostudio.wordloop.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/** Everything WordLoop saves lives in this on-device SQLite database. Nothing is synced anywhere. */
@Database(
    entities = [WordEntity::class, ReviewLogEntity::class, WeekReviewEntity::class, SettingsEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class WordLoopDatabase : RoomDatabase() {
    abstract fun dao(): WordLoopDao

    companion object {
        fun create(context: Context): WordLoopDatabase =
            Room.databaseBuilder(context.applicationContext, WordLoopDatabase::class.java, "wordloop.db").build()
    }
}
