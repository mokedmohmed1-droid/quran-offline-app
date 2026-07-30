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
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

val IslamicGold = Color(0xFFD4AF37)
val DarkGreen = Color(0xFF1B5E20)
val Cream = Color(0xFFFFF8E7)

data class Ayah(val number: Int, val text: String, val tafsir: String)
data class Surah(val surah: Int, val name: String, val ayahs: List<Ayah>)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = Cream, modifier = Modifier.fillMaxSize()) {
                    QuranApp(loadQuranData())
                }
            }
        }
    }

    private fun loadQuranData(): List<Surah> {
        val inputStream = assets.open("quran_data.json")
        val reader = BufferedReader(InputStreamReader(inputStream))
        val jsonString = reader.readText()
        val jsonArray = JSONArray(jsonString)
        val surahs = mutableListOf<Surah>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val ayahsArray = obj.getJSONArray("ayahs")
            val ayahs = mutableListOf<Ayah>()
            for (j in 0 until ayahsArray.length()) {
                val ayahObj = ayahsArray.getJSONObject(j)
                ayahs.add(Ayah(ayahObj.getInt("number"), ayahObj.getString("text"), ayahObj.getString("tafsir")))
            }
            surahs.add(Surah(obj.getInt("surah"), obj.getString("name"), ayahs))
        }
        return surahs
    }
}

@Composable
fun QuranApp(surahs: List<Surah>) {
    var selectedSurah by remember { mutableStateOf<Surah?>(null) }
    var selectedAyah by remember { mutableStateOf<Ayah?>(null) }

    if (selectedSurah == null) {
        LazyColumn {
            item { Text("القرآن الكريم", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkGreen, modifier = Modifier.padding(16.dp)) }
            items(surahs.size) { i ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { selectedSurah = surahs[i] }) {
                    Text("${surahs[i].surah}. ${surahs[i].name}", modifier = Modifier.padding(16.dp), fontSize = 18.sp)
                }
            }
        }
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { selectedSurah = null }, colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)) { Text("رجوع") }
            Text(selectedSurah!!.name, fontSize = 22.sp, color = IslamicGold, modifier = Modifier.padding(16.dp))
            LazyColumn {
                items(selectedSurah!!.ayahs) { ayah ->
                    Text("${ayah.number}. ${ayah.text}", fontSize = 18.sp, modifier = Modifier.padding(8.dp).clickable { selectedAyah = ayah })
                    if (selectedAyah == ayah) {
                        Text("التفسير: ${ayah.tafsir}", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(start = 16.dp, bottom = 8.dp))
                    }
                }
            }
        }
    }
}
