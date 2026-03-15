package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface {
                    Text("Coroutine App Running")
                }
            }
        }

        CoroutineScope(Dispatchers.IO).launch {
            Log.d("CoroutineDemo", "Loading...")
            val userData = fetchUserData()
            Log.d("CoroutineDemo", "User data retrieved: $userData")
        }
    }
}

suspend fun fetchUserData(): String {
    Log.d("CoroutineDemo", "Fetching user data...")
    delay(2000)
    return "John Doe"
}