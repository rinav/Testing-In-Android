package dev.rinav.myapplication.testingcoroutines

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

// Example class demonstrating dispatcher use cases
class InjectDispatcherExample(
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    private val scope = CoroutineScope(ioDispatcher)
    val initialized = AtomicBoolean(false)
    val initializedData = AtomicBoolean(false)

    // A function that starts a new coroutine on the IO dispatcher
    fun initialize() {
        scope.launch {
            initialized.set(true)
        }
    }

    // Better than `initialize()` as now async/await can predict data more accurately,
    // and we do not need to use `advanceUntilIdle`
    fun initializeData() = scope.async {
        initializedData.set(true)
    }

    // A suspending function that switches to the IO dispatcher
    suspend fun fetchData(): String = withContext(ioDispatcher) {
        require(initialized.get()) { "InjectDispatcherExample should be initialized first" }
        require(initializedData.get()) { "InjectDispatcherExample should be initialized first" }
        delay(500L)
        "Hello World"
    }
}