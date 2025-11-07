package dev.rinav.myapplication.testingcoroutines

import dev.rinav.myapplication.MainCoroutineRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CoroutinesDispatchersBasicsTest {

    lateinit var sut: CoroutinesDispatchersBasics

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    @Before
    fun setup() {
        sut = CoroutinesDispatchersBasics(
            ioDispatcher = mainCoroutineRule.testDispatcher
        )
    }

    @Test
    fun test_getDataIODispatcher() = runTest {
        val result = sut.getDataIODispatcher()
        assertEquals("data using io dispatcher", result)
    }

    @Test
    fun test_getGlobalData() = runTest {
        sut.getGlobalData()

        // `testDispatcher` does not executes any coroutine until we ask it to do,
        // meaning testDispatcher only schedules all the coroutines on a Thread
        // we use `advanceUntilIdle()` to signal that we want to run all the coroutines in the queue
        // up to this moment and hold it
        mainCoroutineRule.testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(true, sut.globalArg)
    }
}