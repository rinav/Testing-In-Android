package dev.rinav.myapplication.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.rinav.myapplication.ui.theme.TestingInAndroidTheme
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

data class User(val id: String)

class FlowOnRepository {
    fun fetchUsers(): Flow<User> = flow {
        println("Testing:: repository emitting on: ${currentCoroutineContext()[CoroutineDispatcher]}")
        repeat(
            times = 3,
            action = { i ->
                val user = User(id = "User $i :: ${this.hashCode()}")
                println("Testing:: repository emitting: $user")
                emit(user)
                delay(2000)
            }
        )
    }.flowOn(Dispatchers.IO)
}

class FlowOnViewModel : ViewModel() {
    private val repository = FlowOnRepository()
    val usersFlow = repository.fetchUsers()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            println("Testing:: viewmodel collecting on: ${this.coroutineContext[CoroutineDispatcher]}")
            usersFlow.collect { user ->
                println("Testing:: viewmodel received: $user")
                delay(2000)
            }
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TestingInAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val viewModel: FlowOnViewModel = viewModel()
    LaunchedEffect(key1 = Unit) {
        println("Testing:: UI collecting on ${this.coroutineContext[CoroutineDispatcher]}")
        viewModel.usersFlow
            .collect { user ->
                println("Testing:: UI received: $user")
                delay(2000)
            }
    }
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestingInAndroidTheme {
        Greeting("Android")
    }
}