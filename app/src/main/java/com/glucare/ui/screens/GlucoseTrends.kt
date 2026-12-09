package com.glucare.ui.screens
import androidx.compose.runtime.Composable
@Composable fun GlucoseTrends(readings: List<GlucoseReading> = emptyList()) { ReadingReport("Glucose Trends", readings, true) }
