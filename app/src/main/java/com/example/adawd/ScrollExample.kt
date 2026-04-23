package com.example.adawd

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adawd.ui.theme.AdAWDTheme

class ScrollExample : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdAWDTheme {
//                SimpleScrollExample()
//                  NestedScrollExample()
                    GridExample()
            }
        }
    }
}

@Composable
fun SimpleScrollExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color.White)
            .padding(20.dp)
    ) {
        repeat(25) {
            Text(
                text = "Item ${it + 1}",
                fontSize = 26.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth().padding(5.dp).background(Color.Gray, shape = RoundedCornerShape(6.dp)).padding(20.dp)
            )
        }
    }
}

@Composable
fun NestedScrollExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Header Section",
            fontSize = 26.sp,
            color = Color.White,
            modifier = Modifier.fillMaxWidth().padding(10.dp).background(Color.Red).padding(20.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .height(600.dp)
        ) {
            items(20) {
                Text(
                    text = "Item ${it + 1}",
                    fontSize = 26.sp,
                    modifier = Modifier
                        .fillMaxWidth().padding(10.dp).background(Color.LightGray).padding(17.dp)
                )
            }
        }
        LazyRow(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(20){
                Text("Item ${it + 1}",
                    fontSize = 26.sp,
                    modifier = Modifier.fillMaxWidth().padding(10.dp).background(Color.LightGray).padding(17.dp)
                )
            }

        }
        Text(
            text = "Footer Section",
            fontSize = 26.sp,
            modifier = Modifier.fillMaxWidth().fillMaxWidth().padding(10.dp).background(Color.Green).padding(20.dp)
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GridExample() {

    val itemsG = (1..5).map { "Sem ${it}" }
    val lang = listOf("C","C++","Java","Python","Kotlin")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Text(
            text = "List Of Courses",
            fontSize = 26.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            textAlign = TextAlign.Center,
            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
            color = Color.Black
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {

            items(itemsG.size) { item ->

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .height(120.dp),
                    elevation = CardDefaults.cardElevation(20.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Red),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = itemsG[item],
                            fontSize = 20.sp,
                            color = Color.White
                        )

                        Text(
                            text = lang[item],
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    AdAWDTheme {
//        SimpleScrollExample()
//        NestedScrollExample()
        GridExample()
    }

}