package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SlideshowApp() }
    }
}

@Composable
fun SlideshowApp() {
    // Your 5 images in res/drawable
    val images: List<Int> = listOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3,
        R.drawable.img4,
        R.drawable.img5
    )

    val captions: List<String> = listOf(
        "Beach", "Mountains", "City", "Forest", "Desert"
    )

    var index by remember { mutableStateOf(0) }
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(images[index]),
            contentDescription = captions[index],
            modifier = Modifier.size(300.dp)
        )

        Spacer(Modifier.height(8.dp))

        Text(text = captions[index], style = MaterialTheme.typography.bodyLarge)

        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                index = if (index == 0) images.lastIndex else index - 1
            }) { Text("Back") }

            Button(onClick = {
                index = if (index == images.lastIndex) 0 else index + 1
            }) { Text("Next") }
        }

        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Image # (1-${images.size})") },
                modifier = Modifier.width(160.dp)
            )
            Button(onClick = {
                val i = input.toIntOrNull()
                if (i != null && i in 1..images.size) index = i - 1
            }) { Text("Go") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSlideshow() {
    SlideshowApp()
}
