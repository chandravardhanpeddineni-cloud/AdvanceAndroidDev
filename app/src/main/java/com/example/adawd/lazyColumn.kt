package com.example.adawd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.adawd.ui.theme.AdAWDTheme

class LazyColumnActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdAWDTheme {
                MainNameList()
            }
        }
    }
}

@Composable
fun MainNameList(modifier: Modifier = Modifier) {

    val lists = listOf(
        "India",
        "New Zealand",
        "Australia",
        "England",
        "South Africa"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(25.dp)
            .background(Color.Red)
    ) {
        items(lists) { name ->
            Text(
                text = name,
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(10.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainGreetingPreview() {
    AdAWDTheme {
        MainNameList()
    }
}
