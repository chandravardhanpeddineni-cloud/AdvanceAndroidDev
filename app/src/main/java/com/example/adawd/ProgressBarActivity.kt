package com.example.adawd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.adawd.ui.theme.AdAWDTheme

class ProgressBarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            CircularProgressExample()
//            LinearProgressExample()
//            IndeterminateLinearProgress()
//            ProgressWithText()
            RatingApp()
//            MenuApp()
        }

    }
}

@Composable
fun CircularProgressExample() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        CircularProgressIndicator(
            modifier = Modifier.rotate(90f).size(50.dp),  //by default we are rotating it by 90 degree we don't need to write the rotate(90)
            strokeWidth = 7.dp,
        )
    }

}

@Composable
fun LinearProgressExample() {
    var progress by remember { mutableStateOf(0.0f) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ){
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            progress += 0.1f
            if(progress > 1f) progress = 0f
        }){
            Text("Increase Progress")
        }
    }
}
@Composable
fun IndeterminateLinearProgress() {
    LinearProgressIndicator(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .statusBarsPadding()
    )
}

@Composable
fun ProgressWithText() {
    var progress by remember {mutableStateOf(0.7f)}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "${(progress * 100).toInt()}%")
    }
}
@Composable
fun AnimatedProgressBar() {  //i thing this is the not a actual AnimatedProgressBar
    var progress by remember { mutableStateOf(0.0f) }
    Column(
        modifier = Modifier.
        fillMaxSize()
            .statusBarsPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        Text(text = "${(progress * 100).toInt()}%")
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {
            progress += 0.1f
            if (progress > 1f) progress = 0f
        }){
            Text("Increase Progress")
        }
    }
}

@Composable
fun RatingApp() {
    var rating by remember{ mutableStateOf(1.0) }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Rate This App",
            fontSize = 22.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomRatingBar(
            rating = rating,
            onRatingChanged = {
                rating = it.toDouble()
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Rating: $rating Stars",
            fontSize = 22.sp
        )
    }
}

@Composable
fun CustomRatingBar(
    maxRating: Int = 5,
    rating: Double,
    onRatingChanged: (Int) -> Unit
) {
    Row {
        for(i in 1..maxRating) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Star $i",
                tint = if(i <= rating) Color.Yellow else Color.Gray,
                modifier = Modifier
                    .size(40.dp)
                    .clickable{
                        onRatingChanged(i)
                    }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuApp() {
    var expanded by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf("None") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Menu Example") },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu"
                        )
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Settings") },
                            onClick = {
                                expanded = false
                                selectedItem = "Settings"
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Profile") },
                            onClick = {
                                expanded = false
                                selectedItem = "Profile"
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("About") },
                            onClick = {
                                expanded = false
                                selectedItem = "About"
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Logout") },
                            onClick = {
                                expanded = false
                                selectedItem = "Logout"
                            }
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Selected Menu Item:",
                fontSize = 18.sp,
                color = Color.Blue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = selectedItem,
                fontSize = 18.sp,
                color = Color.Green
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    AdAWDTheme {
//        CircularProgressExample()
//        LinearProgressExample()
//        IndeterminateLinearProgress()
//        ProgressWithText()
//        AnimatedProgressBar()
        RatingApp()
//        MenuApp()
    }
}
