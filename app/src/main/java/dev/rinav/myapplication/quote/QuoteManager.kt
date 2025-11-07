package dev.rinav.myapplication.quote

import android.content.Context
import dev.rinav.myapplication.quote.data.domain.Quote
import kotlinx.serialization.json.Json

class QuoteManager {
    private var quotes = emptyArray<Quote>()
    private var currentQuoteIndex = 0

    fun populateQuotesFromAssets(context: Context, fileName: String) {
        val inputStream = context.assets.open(fileName)
        val size: Int = inputStream.available()
        val buffer = ByteArray(size)

        inputStream.read(buffer)
        inputStream.close()

        val jsonString = String(bytes = buffer, Charsets.UTF_8)
        quotes = Json.decodeFromString<Array<Quote>>(string = jsonString)
    }

    fun populateQuotes(quotes: Array<Quote>) {
        this.quotes = quotes
    }

    fun getCurrentQuote(): Quote = quotes[currentQuoteIndex]

    fun getNextQuote(): Quote {
        if (currentQuoteIndex == quotes.size - 1) return quotes[currentQuoteIndex]
        return quotes[++currentQuoteIndex]
    }

    fun getPreviousQuote(): Quote {
        if (currentQuoteIndex == 0) return quotes[currentQuoteIndex]
        return quotes[--currentQuoteIndex]
    }

    fun quoteCount(): Int = quotes.size
}