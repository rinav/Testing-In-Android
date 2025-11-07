package dev.rinav.myapplication.quote

import android.content.Context
import android.content.res.AssetManager
import dev.rinav.myapplication.quote.data.domain.Quote
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations

class QuoteManagerTest {

    @Mock
    lateinit var context: Context

    @Mock
    lateinit var assetManager: AssetManager

    lateinit var quoteManager: QuoteManager

    @Before
    fun setup() {
        quoteManager = QuoteManager()
        
        MockitoAnnotations.openMocks(this)

        val testStream = QuoteManager::class.java.getResourceAsStream("/quotes.json")
        Mockito.doReturn(assetManager)
            .`when`(context).assets
        Mockito.`when`(context.assets.open(anyString()))
            .thenReturn(testStream)
    }

    private fun populateQuotesFromAssets() {
        quoteManager.populateQuotesFromAssets(context = context, fileName = "data.json")
    }

    private fun populateQuotesFromArray() {
        quoteManager.populateQuotes(
            quotes = arrayOf(
                Quote("first quote", "author 1"),
                Quote("second quote", "author 2"),
                Quote("third quote", "author 3"),
            )
        )
    }

    @Test
    fun testQuoteCount_when_populated_from_assets_expected_CorrectQuoteCount() {
        populateQuotesFromAssets()

        val result = quoteManager.quoteCount()
        assertEquals(5, result)
    }

    @Test
    fun testCurrentQuote_when_populated_from_assets_expected_CorrectQuote() {
        populateQuotesFromAssets()

        val result = quoteManager.getCurrentQuote()
        assertEquals("Quote 1", result.quote)
        assertEquals("Author 1", result.author)
    }

    @Test
    fun testPreviousQuote_when_populated_from_assets_expected_CorrectQuote() {
        populateQuotesFromAssets()

        val nextQuote = quoteManager.getNextQuote()
        assertEquals("Quote 2", nextQuote.quote)
        assertEquals("Author 2", nextQuote.author)

        val previousQuote = quoteManager.getPreviousQuote()
        assertEquals("Quote 1", previousQuote.quote)
        assertEquals("Author 1", previousQuote.author)
    }

    @Test
    fun testNextQuote_when_populated_from_assets_expected_CorrectQuote() {
        populateQuotesFromAssets()

        val result = quoteManager.getNextQuote()
        assertEquals("Quote 2", result.quote)
        assertEquals("Author 2", result.author)
    }

    @Test
    fun testQuoteCount_when_populated_from_array_expected_CorrectQuoteCount() {
        populateQuotesFromArray()

        val result = quoteManager.quoteCount()
        assertEquals(3, result)
    }

    @Test
    fun testCurrentQuote_when_populated_from_array_expected_CorrectQuote() {
        populateQuotesFromArray()

        val quote = quoteManager.getCurrentQuote()
        assertEquals("first quote", quote.quote)
    }

    @Test
    fun testPreviousQuote_when_populated_from_array_expected_CorrectQuote() {
        populateQuotesFromArray()

        val quote = quoteManager.getPreviousQuote()
        assertEquals("first quote", quote.quote)
    }

    @Test
    fun testNextQuote_when_populated_from_array_expected_CorrectQuote() {
        populateQuotesFromArray()

        val quote = quoteManager.getNextQuote()
        assertEquals("second quote", quote.quote)
    }
}