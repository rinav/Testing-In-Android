package dev.rinav.myapplication.quote

import android.content.Context
import androidx.lifecycle.ViewModel

class QuoteViewModel(context: Context) : ViewModel() {
    private val quoteManager = QuoteManager()

    init {
        quoteManager.populateQuotesFromAssets(context, fileName = "quotes.json")
    }

    fun getQuote() = quoteManager.getCurrentQuote()

    fun nextQuote() = quoteManager.getNextQuote()

    fun previousQuote() = quoteManager.getPreviousQuote()
}