package dev.rinav.myapplication.quote

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import dev.rinav.myapplication.quote.data.domain.Quote
import kotlinx.serialization.SerializationException
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.io.FileNotFoundException

class QuoteManagerTest {
    lateinit var quoteManager: QuoteManager
    lateinit var quotes: Array<Quote>

    @Before
    fun setup() {
        quoteManager = QuoteManager()
        quotes = arrayOf(
            Quote("first quote", "author 1"),
            Quote("second quote", "author 2"),
            Quote("third quote", "author 3"),
        )
    }

    @Test(expected = FileNotFoundException::class)
    fun populateQuotesFromAssets_when_filename_not_passed_expected_exception_FileNotFoundException() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        quoteManager.populateQuotesFromAssets(context = context, fileName = "")
    }

    @Test(expected = SerializationException::class)
    fun populateQuotesFromAssets_when_invalid_json_expected_exception_SerializationException() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        quoteManager.populateQuotesFromAssets(context = context, fileName = "malformed.json")
    }

    @Test
    fun populateQuotesFromAssets_when_valid_json_expected_count() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        quoteManager.populateQuotesFromAssets(context = context, fileName = "quotes.json")
        assertEquals(102, quoteManager.quoteCount())
    }

    @Test
    fun populateQuotes_expected_CorrectQuoteCount() {
        quoteManager.populateQuotes(quotes)
        assertEquals(3, quoteManager.quoteCount())
    }

    @Test
    fun testCurrentQuote_expected_CorrectQuote() {
        quoteManager.populateQuotes(quotes)

        val quote = quoteManager.getCurrentQuote()
        assertEquals("first quote", quote.quote)
    }

    @Test
    fun testPreviousQuote_expected_CorrectQuote() {
        quoteManager.populateQuotes(quotes)

        val quote = quoteManager.getPreviousQuote()
        assertEquals("first quote", quote.quote)
    }

    @Test
    fun testNextQuote_expected_CorrectQuote() {
        quoteManager.populateQuotes(quotes)

        val quote = quoteManager.getNextQuote()
        assertEquals("second quote", quote.quote)
    }
}