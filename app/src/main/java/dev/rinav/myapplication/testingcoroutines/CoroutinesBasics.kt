package dev.rinav.myapplication.testingcoroutines

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CoroutinesBasics {

    suspend fun getData(): String {
        delay(5000)
        return "Awesome"
    }

    suspend fun getDataAsyncAwait(): String {
        delay(5000)
        val deferred = coroutineScope {
            val newData = async {
                delay(2000)
                "not so cool"
            }
            delay(3000)
            "so cool, ${newData.await()}"
        }
        return deferred
    }

    suspend fun getDataMainDispatcher(): String {
        CoroutineScope(Dispatchers.Main).launch {
            delay(2000)
        }
        return "data using main dispatcher"
    }
}