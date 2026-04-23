package com.example.adawd

import android.app.job.JobParameters
import android.app.job.JobService
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.adawd.ui.theme.AdAWDTheme

class MyJobService : JobService() {
    override fun onStartJob(params: JobParameters): Boolean {
        Toast.makeText(this,"Job Started", Toast.LENGTH_SHORT).show()
       jobFinished(params, false)
        return true
    }
    override fun onStopJob(params: JobParameters): Boolean {
        Toast.makeText(this,"Job Cancelled", Toast.LENGTH_SHORT).show()
        return true
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview9() {
    AdAWDTheme {

    }
}