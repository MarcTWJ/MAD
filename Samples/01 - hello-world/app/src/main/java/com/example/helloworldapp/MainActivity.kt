package com.example.helloworldapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

const val TAG = "HelloWorldActivity"

class MainActivity : ComponentActivity() {
    var consoleOutput = "Start of Console Output!"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        consoleOutput += "\n" + function1()
        //consoleOutput += "\n" + function2()
        //consoleOutput += "\n" + function3()
        val number: Int = 123
        enableEdgeToEdge()
        setContent {
            Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                Column() {
                    Greeting(
                        name = "World",
                        message = "Welcome to Jetpack Compose!",
                        modifier = Modifier.padding(innerPadding)
                    )
                    Console(message = consoleOutput)

                }
            }
        }
    }
}

fun function1(): String {
    return "returned from function 1!"
}

@Composable
fun Greeting(modifier: Modifier = Modifier, name: String, message: String = "") {
    Column(modifier = modifier) {
        Text(
            text = "Hello $name!"
        )
        if (message.isNotEmpty()) {
            Text(text = message)
        }
    }
}

@Composable
fun Console(modifier: Modifier = Modifier, message: String = "") {
    val outputConsole = remember(message) { message.split("\n") }
    Column(modifier =
        modifier
        .padding(start = 16.dp, top = 0.dp, end = 0.dp, bottom = 0.dp)
        .background(Color.LightGray)) {
        outputConsole.forEach { line ->
            Text(text = line)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Greeting(name = "Android")
}
