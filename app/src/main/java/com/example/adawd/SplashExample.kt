package com.example.adawd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adawd.ui.theme.AdAWDTheme
import kotlinx.coroutines.delay

class SplashExample : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdAWDTheme {
                SplashApp()
            }
        }
    }
}

@Composable
fun SplashApp() {
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen {
            showSplash = false
        }
    } else {
        HomeScreen()
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Welcome to Home Screen",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun HomeScreen() {

    val teams = listOf(
        "India", "Australia", "England", "New Zealand", "South Africa",
        "Pakistan", "West Indies", "Sri Lanka", "Bangladesh", "Afghanistan"
    )

    val teamFlags = listOf(
        "\uD83C\uDDEE\uD83C\uDDF3", // India
        "\uD83C\uDDE6\uD83C\uDDFA", // Australia
        "\uD83C\uDDEC\uD83C\uDDE7", // England
        "\uD83C\uDDF3\uD83C\uDDFF", // New Zealand
        "\uD83C\uDDFF\uD83C\uDDE6", // South Africa
        "\uD83C\uDDF5\uD83C\uDDF0", // Pakistan
        "\uD83C\uDDFC\uD83C\uDDF8", // West Indies
        "\uD83C\uDDF1\uD83C\uDDF0", // Sri Lanka
        "\uD83C\uDDE7\uD83C\uDDE9", // Bangladesh
        "\uD83C\uDDE6\uD83C\uDDEB"  // Afghanistan
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Title
        Text(
            text = "Top 10 T20 Teams",
            modifier = Modifier
                .padding(10.dp)
                .background(Color.DarkGray, RoundedCornerShape(10.dp))
                .padding(10.dp),
            fontSize = 25.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(10.dp))

        // List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            itemsIndexed(teams) { index, team ->

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray, RoundedCornerShape(10.dp))
                        .padding(10.dp)
                        .focusable(true),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${index + 1}.",
                        modifier = Modifier.width(30.dp),
                        fontSize = 20.sp
                    )

                    Text(
                        text = teamFlags[index],
                        modifier = Modifier.width(50.dp),
                        fontSize = 20.sp
                    )

                    Text(
                        text = team,
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    AdAWDTheme {
        SplashApp()
    }
}