package dev.rinav.myapplication.quote

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.google.android.material.floatingactionbutton.FloatingActionButton
import dev.rinav.myapplication.R
import dev.rinav.myapplication.quote.data.domain.Quote


class QuoteActivity : AppCompatActivity(R.layout.activity_quote) {
    lateinit var quoteViewModel: QuoteViewModel

    private val quoteText: TextView
        get() = findViewById(R.id.quoteText)

    private val quoteAuthor: TextView
        get() = findViewById(R.id.quoteAuthor)

    private val btnPrevious: TextView
        get() = findViewById(R.id.btnPrevious)

    private val btnNext: TextView
        get() = findViewById(R.id.btnNext)

    private val fabShare: FloatingActionButton
        get() = findViewById(R.id.fabShare)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()

        btnPrevious.setOnClickListener(::onPrevious)
        btnNext.setOnClickListener(::onNext)
        fabShare.setOnClickListener(::onShare)

        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                QuoteViewModel(applicationContext)
            }
        }
        quoteViewModel = ViewModelProvider(this, factory)
            .get(QuoteViewModel::class.java)
        setQuote(quoteViewModel.getQuote())
    }

    private fun setQuote(quote: Quote) {
        quoteText.text = quote.quote
        quoteAuthor.text = quote.author
    }

    private fun onPrevious(view: View) {
        setQuote(quoteViewModel.previousQuote())
    }

    private fun onNext(view: View) {
        setQuote(quoteViewModel.nextQuote())
    }

    private fun onShare(view: View) {
        val intent = Intent(Intent.ACTION_SEND)
        intent.setType("text/plain")
        intent.putExtra(
            Intent.EXTRA_TEXT,
            quoteViewModel.getQuote().quote
        )
        startActivity(intent)
    }
}
