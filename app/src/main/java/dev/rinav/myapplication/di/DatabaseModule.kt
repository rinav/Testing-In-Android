package dev.rinav.myapplication.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.rinav.myapplication.quote.data.db.QuoteDB
import dev.rinav.myapplication.quote.data.db.dao.QuotesDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun providesQuoteDB(
        @ApplicationContext context: Context
    ): QuoteDB {
        return Room.databaseBuilder(
            context = context,
            name = "quotes.db",
            klass = QuoteDB::class.java
        ).build()
    }

    @Provides
    fun providesQuotesDao(db: QuoteDB): QuotesDao = db.quotesDao()
}