package dev.rinav.myapplication.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import dev.rinav.myapplication.quote.data.db.QuoteDB
import dev.rinav.myapplication.quote.data.db.dao.QuotesDao
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DatabaseModule::class]
)
class TestDatabaseModule {

    @Provides
    @Singleton
    fun providesQuoteDB(
        @ApplicationContext context: Context
    ): QuoteDB {
        return Room
            .inMemoryDatabaseBuilder(context = context, klass = QuoteDB::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @Provides
    fun providesQuotesDao(db: QuoteDB): QuotesDao = db.quotesDao()
}