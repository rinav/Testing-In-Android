package dev.rinav.myapplication.quote.data.db.dao

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dev.rinav.myapplication.quote.data.db.Quote
import dev.rinav.myapplication.quote.data.db.QuoteDB
import dev.rinav.myapplication.utils.getOrAwaitValue
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class QuotesDaoHiltTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @get:Rule
    val hiltAndroidRule = HiltAndroidRule(this)

    @Inject
    lateinit var quotesDB: QuoteDB

    private val dao: QuotesDao by lazy { quotesDB.quotesDao() }

    @Before
    fun setup() {
        hiltAndroidRule.inject()
    }

    @After
    fun teardown() {
        quotesDB.close()
    }

    @Test
    fun test_insert_quote_expect_inserted_quote() = runTest {
        val quote = Quote(id = 99, quote = "Stay Sharp", author = "Various")

        dao.insertQuote(quote = quote)

        val result = dao.getQuotes().getOrAwaitValue()
        assertEquals(1, result.size)
        assertEquals(99, result[0].id)
        assertEquals("Stay Sharp", result[0].quote)
        assertEquals("Various", result[0].author)
    }

    @Test
    fun deleteQuote_expected_no_results() = runTest {
        val quote = Quote(
            id = 1,
            quote = "No Pain No Gain",
            author = "Various"
        )
        dao.insertQuote(quote = quote)
        dao.deleteQuotes()

        val result = dao.getQuotes().getOrAwaitValue()
        assertEquals(0, result.size)
    }

    @Test
    fun updateQuote_expected_updated_quote() = runTest {
        val quote = Quote(
            id = 1,
            quote = "No Pain No Gain",
            author = "Various"
        )
        dao.insertQuote(quote = quote)

        val updatedQuote = Quote(
            id = 1,
            quote = "Aspire For More",
            author = "Unknown"
        )
        dao.updateQuote(updatedQuote)

        val result = dao.getQuotes().getOrAwaitValue()
        assertEquals("Aspire For More", result[0].quote)
        assertEquals("Unknown", result[0].author)
        assertEquals(updatedQuote, result[0])
    }

    @Test
    fun getQuoteById_expected_correct_quote() = runTest {
        for (i in 1..5) {
            val quote = Quote(
                id = i,
                quote = "Quote $i",
                author = "Various $i"
            )
            dao.insertQuote(quote = quote)
        }

        val result = dao.getQuoteById(2)
        assertEquals("Quote 2", result.quote)
        assertEquals("Various 2", result.author)
    }

    @Test
    fun getQuotes_expected_allQuotes() = runTest {
        val quotes = (1..3).map { id ->
            Quote(
                id = id,
                quote = "Quote $id",
                author = "Various $id"
            ).also { dao.insertQuote(it) }
        }

        val result = dao.getQuotes().getOrAwaitValue()
        assertEquals(3, result.size)
        assertEquals(result, quotes)
    }
}