package dev.rinav.myapplication.quote

import android.content.Intent
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.activityScenarioRule
import dev.rinav.myapplication.R
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test


class QuoteActivityTest {

    @get:Rule
    val activityScenarioRule = activityScenarioRule<QuoteActivity>()

    @Test
    fun test_nextButton_expected_correctQuote() {
        onView(withId(R.id.btnNext)).perform(click())
        onView(withId(R.id.btnNext)).perform(click())

        onView(withId(R.id.quoteText))
            .check(matches(withText("Strive not to be a success, but rather to be of value.")))

        onView(withId(R.id.quoteAuthor))
            .check(matches(withText("Albert Einstein")))
    }

    @Test
    fun test_fabShare_button_expectedIntentChooser() {
        Intents.init()
        val expected = allOf(hasAction(Intent.ACTION_SEND))
        onView(withId(R.id.fabShare)).perform(click())
        intended(expected)
        Intents.release()
    }
}