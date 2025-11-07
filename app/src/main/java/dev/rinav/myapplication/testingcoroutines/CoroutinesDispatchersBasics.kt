package dev.rinav.myapplication.testingcoroutines

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CoroutinesDispatchersBasics(val ioDispatcher: CoroutineDispatcher) {

    suspend fun getDataIODispatcher(): String {
        withContext(ioDispatcher) {
            delay(2000)
        }
        return "data using io dispatcher"
    }

    var globalArg = false
    fun getGlobalData() {
        CoroutineScope(ioDispatcher).launch {
            delay(2000)
            globalArg = true
        }
    }
}