package com.example.adawd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adawd.ui.theme.AdAWDTheme

class T20Teams : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdAWDTheme {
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
    val teams = listOf("India", "Australia", "England", "New Zealand", "South Africa", "Pakistan", "West Indies", "Sri Lanka", "Bangladesh", "Afghanistan");
    val teamFlags = listOf("\uD83C\uDDEE\uD83C\uDDF3","\uD83C\uDDE6\uD83C\uDDFA","\uD83C\uDFF4","\uD83C\uDDF3\uD83C\uDDFF","\uD83C\uDDFF\uD83C\uDDE6","\uD83C\uDDF5\uD83C\uDDF0","\uD83C\uDDFC\uD83C\uDDF8","\uD83C\uDDF1\uD83C\uDDF0","\uD83C\uDDE7\uD83C\uDDE9","\uD83C\uDDE6\uD83C\uDDEB");
    Row(
        modifier = Modifier.fillMaxSize().padding(10.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = "Top 10 T20 Teams", modifier = Modifier.padding(10.dp).background(color = Color.DarkGray, shape = RoundedCornerShape(10.dp)).padding(10.dp), fontSize = 25.sp,color = Color.White)
    }
    Spacer(modifier = Modifier.padding(5.dp))

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        itemsIndexed(teams) { index,team ->
            Spacer(modifier = Modifier.padding(5.dp))
            Row(
                modifier = modifier.fillMaxWidth().background(Color.LightGray, shape = RoundedCornerShape(10.dp)).padding(5.dp).focusable(true),
            ) {

                Text(text = "${index + 1}.",modifier = Modifier.padding(5.dp).width(30.dp), fontSize = 20.sp)
                Text(text = teamFlags[index],modifier = Modifier.padding(5.dp).width(60.dp), fontSize = 20.sp)
                Text(text = team,modifier = Modifier.padding(5.dp), fontSize = 20.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AdAWDTheme {
        Greeting("Android")
    }
}