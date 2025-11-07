package dev.rinav.myapplication.testingcoroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CoroutinesBasicsTestSettingMainDispatcher {
    // testDispatcher helps in testing by creating a single Thread and,
    // execute/schedule all the coroutines on the same thread making testing simpler
    val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        // if MainDispatcher is configured any where in our code,
        // we ask the system to swap it with testDispatcher
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun teardown() {
        // we also need to reset the dispatcher after each test
        Dispatchers.resetMain()
    }

    @Test
    fun test_getDataMainDispatcher() {
        runTest {
            val coroutinesBasics = CoroutinesBasics()
            val result = coroutinesBasics.getDataMainDispatcher()
            assertEquals("data using main dispatcher", result)
        }
    }
}