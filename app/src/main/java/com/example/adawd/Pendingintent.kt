package com.example.adawd

import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

class Pendingintent : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val intent = Intent(this, Pendingintent2::class.java).apply{
                putExtra("number", 100)
            }
            // Use android.app.PendingIntent explicitly to avoid confusion with class name if they were same
            val pendingIntent = android.app.PendingIntent.getActivity(
                this,
                0,
                intent, 
                android.app.PendingIntent.FLAG_IMMUTABLE
            )
            MainScreen(pendingIntent)
        }
    }
}

@Composable
fun MainScreen(pendingIntent: android.app.PendingIntent){
    val context = LocalContext.current
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = {
                try {
                    pendingIntent.send()
                } catch (e: Exception) {
                    Toast.makeText(context, "error occured", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text("Send Pending Intent")
        }
    }
}
