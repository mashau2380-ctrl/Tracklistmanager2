package com.example.tracklistmanager2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.tracklistmanager2.ui.theme.TracklistManager2Theme
import com.example.tracklistmanager2.ui.theme.TracklistManager2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TracklistManager2Theme {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Welcome to Travel Packing List Manager")

                    Button(onClick = {
                        val start = Intent(this@MainActivity, EnterItems::class.java)
                        startActivity(start)
                    }) {
                        Text("Start")
                    }
                }
            }
        }
    }
}

