package com.example.adawd

import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.adawd.ui.theme.AdAWDTheme

class JobSchedularProjectAndroid : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdAWDTheme {
                JobApp()
            }
        }
    }
}

@Composable
fun JobApp() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {
                scheduleJob(context)
            }
        ){
            Text("Schedule Job")
        }
    }
}

fun scheduleJob(context: Context) {
    val componentName = ComponentName(context, MyJobService::class.java)
    val jobInfo = JobInfo.Builder(1, componentName)
        .setMinimumLatency(5000) // 5 seconds
        .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
        .build()
    val jobScheduler = context.getSystemService(Context.JOB_SCHEDULER_SERVICE) as JobScheduler
    jobScheduler.schedule(jobInfo)
}

@Preview(showBackground = true)
@Composable
fun JobAppPreview() {
    AdAWDTheme {
        JobApp()
    }
}
