package id.antasari.myminda.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InsightsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Insights", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(16.dp))

        // Statistik Header
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(count = "6", label = "Entries")
                StatItem(count = "6", label = "Moods")
                StatItem(count = "6", label = "Streak")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Bagian Chart
        Text("Mood Trends", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Gambar Donut Chart
            Box(contentAlignment = Alignment.Center) {
                DonutChart(
                    modifier = Modifier.size(150.dp),
                    values = listOf(30f, 20f, 20f, 15f, 15f), // Contoh Data Persentase
                    colors = listOf(Color(0xFF4CAF50), Color(0xFF2196F3), Color(0xFFFFC107), Color(0xFFF44336), Color(0xFF9C27B0))
                )
            }

            Spacer(modifier = Modifier.width(24.dp))

            // Legend (Keterangan Warna)
            Column {
                LegendItem(color = Color(0xFF4CAF50), label = "Happy 30%")
                LegendItem(color = Color(0xFF2196F3), label = "Cool 20%")
                LegendItem(color = Color(0xFFFFC107), label = "Calm 20%")
                LegendItem(color = Color(0xFFF44336), label = "Sad 15%")
            }
        }
    }
}

@Composable
fun StatItem(count: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(count, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Canvas(modifier = Modifier.size(10.dp)) {
            drawCircle(color = color)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun DonutChart(
    modifier: Modifier = Modifier,
    values: List<Float>,
    colors: List<Color>
) {
    val total = values.sum()
    var startAngle = -90f // Mulai dari atas (jam 12)

    Canvas(modifier = modifier) {
        val strokeWidth = 40f

        values.forEachIndexed { index, value ->
            val sweepAngle = (value / total) * 360f
            drawArc(
                color = colors.getOrElse(index) { Color.Gray },
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
            startAngle += sweepAngle
        }
    }
}