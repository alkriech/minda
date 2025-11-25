package id.antasari.myminda.ui.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen() {
    val currentMonth = remember { YearMonth.now() }
    val daysInMonth = currentMonth.lengthOfMonth()
    val firstDayOfMonth = currentMonth.atDay(1).dayOfWeek.value % 7 // 0 for Sunday

    // List tanggal: Pad kosong di awal + Angka tanggal
    val daysList = (1..firstDayOfMonth).map { "" } + (1..daysInMonth).map { it.toString() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Header Bulan
        Text(
            text = "${currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())} ${currentMonth.year}",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Grid Kalender
        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier.fillMaxWidth()
        ) {
            // Header Hari (Sun, Mon, Tue...)
            items(listOf("S", "M", "T", "W", "T", "F", "S")) { day ->
                Text(
                    text = day,
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            // Tanggal
            items(daysList) { dayString ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .padding(4.dp)
                        .aspectRatio(1f) // Agar kotak persegi
                        .background(
                            // Highlight hari ini (Contoh logika sederhana)
                            if (dayString == LocalDate.now().dayOfMonth.toString()) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                            shape = CircleShape
                        )
                ) {
                    if (dayString.isNotEmpty()) {
                        Text(text = dayString)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Contoh List Entri di tanggal terpilih (Placeholder)
        Text("Entries on this day:", style = MaterialTheme.typography.titleMedium)
        Card(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Malam Hening Jiwa Tenang", fontWeight = FontWeight.Bold)
                Text("Jeda sejenak, menatap layar...", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}