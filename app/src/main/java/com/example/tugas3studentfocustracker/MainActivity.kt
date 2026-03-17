package com.example.tugas3studentfocustracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugas3studentfocustracker.ui.theme.Tugas3StudentFocusTrackerTheme

data class FocusTask(
    val title: String,
    val description: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tugas3StudentFocusTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    FocusTrackerScreen()
                }
            }
        }
    }
}

@Composable
fun TaskItem(task: FocusTask) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = task.imageRes),
                    contentDescription = task.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    contentScale = ContentScale.Crop
                )

                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite Icon",
                        tint = if (isFavorite) Color.Red else Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = task.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = task.description, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = { }) {
                Text(text = "Tandai Selesai")
            }
        }
    }
}

@Composable
fun FocusTrackerScreen() {
    val taskList = listOf(
        FocusTask("Matematika", "Menyelesaikan 10 soal kalkulus", R.drawable.tugas1),
        FocusTask("Pemrograman", "Coding layout Jetpack Compose", R.drawable.tugas2),
        FocusTask("Bahasa Inggris", "Menulis essay 500 kata", R.drawable.tugas3),
        FocusTask("Struktur Data", "Memahami konsep Linked List", R.drawable.tugas4),
        FocusTask("Fisika", "Laporan praktikum modul 2", R.drawable.tugas5)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Student Focus Tracker", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(modifier = Modifier.height(16.dp))

        taskList.forEach { task ->
            TaskItem(task = task)
        }
    }
}