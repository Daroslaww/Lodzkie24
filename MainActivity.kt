package pl.lodzkie24.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val Panel = Color(0xFF1B2638)
private val Blue = Color(0xFF64A9FF)
private val Muted = Color(0xFFB7C3D3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Lodzkie24App() }
    }
}

@Composable
fun Lodzkie24App() {
    var dark by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf("Wszystkie") }
    val bg = if (dark) Navy else Color(0xFFF2F5F9)
    val panel = if (dark) Panel else Color.White
    val fg = if (dark) Color.White else Color(0xFF172235)
    val secondary = if (dark) Muted else Color(0xFF5E6B7C)
    val categories = listOf("Wszystkie", "Zagrożenia", "Wypadki", "Drogi", "Inwestycje", "Lokalne")

    MaterialTheme(colorScheme = if (dark) darkColorScheme(
        primary = Blue, background = bg, surface = panel, onSurface = fg
    ) else lightColorScheme(
        primary = Color(0xFF1769C2), background = bg, surface = panel, onSurface = fg
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = bg) {
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding()
                    .padding(horizontal = 18.dp)
            ) {
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("ŁÓDZKIE 24", color = Blue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("Wiadomości z regionu", color = fg, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                        Text("Łódź • powiat łódzki wschodni • całe województwo", color = secondary, fontSize = 12.sp)
                    }
                    TextButton(onClick = { dark = !dark }) {
                        Text(if (dark) "Jasny" else "Ciemny")
                    }
                }
                Spacer(Modifier.height(18.dp))
                Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("MONITORING REGIONU", color = Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(5.dp))
                        Text("Twój regionalny pulpit informacyjny", color = fg, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(5.dp))
                        Text("Priorytet: Łódź, Rzgów, Starowa Góra i Grodzisko", color = secondary, fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("Kategorie", color = fg, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.forEach { category ->
                        FilterChip(
                            selected = selected == category,
                            onClick = { selected = category },
                            label = { Text(category) }
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Najnowsze informacje", color = fg, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("WERSJA TESTOWA", color = secondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(15.dp)) {
                        Text("To jest ekran demonstracyjny", color = Blue, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text("Źródła wiadomości nie są jeszcze podłączone", color = fg, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(5.dp))
                        Text("Ta pierwsza kompilacja sprawdza wygląd i instalację aplikacji. Nie pokazuje bieżących wiadomości ani nie wysyła alertów.", color = secondary, fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.padding(15.dp)) {
                        Text("Co będzie dalej?", color = fg, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Spacer(Modifier.height(5.dp))
                        Text("Podłączenie regionalnych portali i źródeł urzędowych, grupowanie powtarzających się doniesień oraz pilne powiadomienia o zagrożeniach.", color = secondary, fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("Łódzkie 24 • wersja 0.1.0", color = secondary, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(vertical = 14.dp))
            }
        }
    }
}
