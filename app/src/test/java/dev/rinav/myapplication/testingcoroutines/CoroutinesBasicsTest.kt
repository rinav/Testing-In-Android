package dev.rinav.myapplication.testingcoroutines

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CoroutinesBasicsTest {
    lateinit var coroutinesBasics: CoroutinesBasics

    @Before
    fun setup() {
        coroutinesBasics = CoroutinesBasics()
    }

    @Test
    fun test_getData_with_runBlocking() {
        // we can use runBlocking to test coroutines,
        // however in tests, we do not want to coroutines to wait for any delays that we have configured
        // in our code, it should skip the waiting time and execute as soon as possible
        runBlocking {
            val result = coroutinesBasics.getData()
            assertEquals("Awesome", result)
        }
    }

    @Test
    fun test_getData_with_runTest() {
        // runTes{} the code that { it } runs will skip delays.
        // This allows to use delay in tests without causing them to take more time than necessary
        runTest {
            val result = coroutinesBasics.getData()
            assertEquals("Awesome", result)
        }
    }

    @Test
    fun test_getDataAsyncAwait_with_runTest() {
        // runTes{} the code that { it } runs will skip delays.
        // This allows to use delay in tests without causing them to take more time than necessary
        runTest {
            val result = coroutinesBasics.getDataAsyncAwait()
            assertEquals("so cool, not so cool", result)
        }
    }
}
