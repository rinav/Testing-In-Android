package dev.rinav.myapplication.testingcoroutines

import dev.rinav.myapplication.MainCoroutineRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class InjectDispatcherExampleTest {

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private lateinit var sut: InjectDispatcherExample

    @Before
    fun setup() {
        sut = InjectDispatcherExample(ioDispatcher = mainCoroutineRule.testDispatcher)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun test_initialized_expected_correct_value() = runTest {
        sut.initialize()
        advanceUntilIdle()
        assertEquals(true, sut.initialized.get())

        sut.initializeData().await()
        assertEquals(true, sut.initialized.get())

        val result = sut.fetchData()
        assertEquals("Hello World", result)
    }
}