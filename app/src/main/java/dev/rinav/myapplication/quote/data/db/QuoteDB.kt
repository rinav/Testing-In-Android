package dev.rinav.myapplication.quote.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.rinav.myapplication.quote.data.db.dao.QuotesDao

@Database(
    version = 1,
    entities = [Quote::class]
)
abstract class QuoteDB : RoomDatabase() {
    abstract fun quotesDao(): QuotesDao
}