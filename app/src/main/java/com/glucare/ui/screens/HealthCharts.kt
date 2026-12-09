package com.glucare.ui.screens
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
@Composable fun HealthCharts(readings: List<GlucoseReading> = emptyList()) { ReadingReport("Health Charts", readings, false) }
@Composable internal fun ReadingReport(title: String, readings: List<GlucoseReading>, filters: Boolean) {
    var days by remember { mutableStateOf(7) }
    val data = readings.filter { it.timestamp >= cutoffDays(days) }.sortedBy { it.timestamp }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        com.glucare.AccessibleText(title, style = MaterialTheme.typography.headlineMedium)
        if (filters) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(7,30,90).forEach { n -> FilterChip(selected = days == n, onClick = { days = n }, label = { com.glucare.AccessibleText("$n days") }) } }
        com.glucare.AccessibleText("Glucose readings • Last $days days")
        if (data.isEmpty()) com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_185)) else {
            Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                com.glucare.AccessibleText("Average: ${data.map { it.value }.average().roundToInt()} mg/dL")
                com.glucare.AccessibleText("Lowest: ${data.minOf { it.value }} mg/dL")
                com.glucare.AccessibleText("Highest: ${data.maxOf { it.value }} mg/dL")
                com.glucare.AccessibleText("${data.size} recorded readings")
            } }
            val low = data.minOf { it.value }.toFloat(); val high = data.maxOf { it.value }.toFloat(); val span = (high-low).coerceAtLeast(1f)
            com.glucare.AccessibleText("$high mg/dL")
            Canvas(Modifier.fillMaxWidth().height(200.dp).padding(8.dp)) {
                val pts = data.mapIndexed { i, v -> Offset(if(data.size == 1) size.width/2 else i*size.width/(data.size-1), if(high==low) size.height/2 else size.height*(1-(v.value-low)/span)) }
                pts.zipWithNext().forEach { (a,b) -> drawLine(Color(0xFF365F50),a,b,strokeWidth=4f) }
                pts.forEach { drawCircle(Color(0xFF365F50),radius=5f,center=it) }
            }
            com.glucare.AccessibleText("$low mg/dL • readings in chronological order")
            com.glucare.AccessibleText("${readingDate(data.first().timestamp)} – ${readingDate(data.last().timestamp)}")
        }
    }
}
