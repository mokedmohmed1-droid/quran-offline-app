package com.doyoai.quranapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val IslamicGold = Color(0xFFD4AF37)
val DarkGreen = Color(0xFF1B5E20)
val Cream = Color(0xFFFFF8E7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = Cream, modifier = Modifier.fillMaxSize()) {
                    QuranApp()
                }
            }
        }
    }
}

@Composable
fun QuranApp() {
    var selected by remember { mutableStateOf<Int?>(null) }
    val surahs = listOf("الفاتحة", "البقرة", "آل عمران", "النساء", "المائدة")

    if (selected == null) {
        LazyColumn {
            item { Text("القرآن الكريم", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkGreen, modifier = Modifier.padding(16.dp)) }
            items(surahs.size) { i ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { selected = i }) {
                    Text("${i+1}. ${surahs[i]}", modifier = Modifier.padding(16.dp), fontSize = 18.sp)
                }
            }
        }
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { selected = null }, colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)) { Text("رجوع") }
            Text(surahs[selected!!], fontSize = 22.sp, color = IslamicGold, modifier = Modifier.padding(top = 16.dp))
        }
    }
}
