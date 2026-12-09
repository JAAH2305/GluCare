package com.glucare.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glucare.ui.theme.GlucoseColors as Palette

@Composable
fun HomeDashboardRoute(
    latestReading: GlucoseReading?,
    onLogGlucose: () -> Unit,
    onOpenReading: (Long) -> Unit,
    modifier: Modifier = Modifier,
    userName: String = "",
    onMedication: (() -> Unit)? = null,
    onMeals: (() -> Unit)? = null,
    onActivity: (() -> Unit)? = null,
    onReminders: (() -> Unit)? = null,
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val store = remember(context) { GluCareDataStore(context) }
    val reminders by store.reminders.collectAsState(initial = emptyList())
    HomeDashboardScreen(latestReading, onLogGlucose, onOpenReading, modifier, userName, onMedication, onMeals, onActivity, onReminders, reminders)
}

@Composable
fun HomeDashboardScreen(
    latestReading: GlucoseReading?,
    onLogGlucose: () -> Unit,
    onOpenReading: (Long) -> Unit,
    modifier: Modifier = Modifier,
    userName: String = "",
    onMedication: (() -> Unit)? = null,
    onMeals: (() -> Unit)? = null,
    onActivity: (() -> Unit)? = null,
    onReminders: (() -> Unit)? = null,
    reminders: List<ReminderItem>,
) {
    GlucosePage(modifier) {
        Spacer(Modifier.height(24.dp))
        com.glucare.AccessibleText(if (userName.isBlank()) "Welcome!" else "Welcome, $userName!", fontWeight = FontWeight.Bold, fontSize = 28.sp, color = Palette.Ink)
        SupportingText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_69))
        Spacer(Modifier.height(4.dp))
        GlucoseCard(
            Modifier.fillMaxWidth(),
            onClick = latestReading?.let { reading -> { onOpenReading(reading.id) } },
        ) {
            SectionLabel(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_64))
            Spacer(Modifier.height(10.dp))
            if (latestReading == null) {
                SupportingText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_45))
            } else {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    SectionLabel("${latestReading.value} mg/dL")
                    GlucoseBadge(latestReading.status)
                }
                SupportingText(
                    if (latestReading.timestamp >= cutoffDays(1)) "Today, ${readingTime(latestReading.timestamp)}"
                    else readingDateTime(latestReading.timestamp),
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            DashboardTile(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_65), Modifier.weight(1f), Palette.Blue, onLogGlucose)
            DashboardTile(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_66), Modifier.weight(1f), Palette.Sage, onMedication)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            DashboardTile(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_67), Modifier.weight(1f), Palette.Cream, onMeals)
            DashboardTile(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_68), Modifier.weight(1f), Palette.Blue, onActivity)
        }
        Spacer(Modifier.height(5.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) { SectionLabel(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_63)) }
            com.glucare.AccessibleTextButton(onClick = { onReminders?.invoke() }, enabled = onReminders != null) {
                com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_62)))
            }
        }
        if (reminders.none { it.enabled }) SupportingText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_301))
        reminders.filter { it.enabled }.forEach { reminder -> SupportingText("${reminder.name} • ${reminder.time}") }
    }
}

@Composable
private fun DashboardTile(
    label: String,
    modifier: Modifier,
    color: androidx.compose.ui.graphics.Color,
    onClick: (() -> Unit)?,
) {
    GlucoseCard(modifier.heightIn(min = 88.dp), color, onClick) {
        Box(Modifier.fillMaxWidth().heightIn(min = 60.dp), contentAlignment = Alignment.Center) {
            com.glucare.AccessibleText(label, color = Palette.Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun ReminderRow(label: String, time: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            com.glucare.AccessibleText(label, color = Palette.Ink, fontSize = 14.sp)
            SupportingText(time)
        }
        Checkbox(checked = checked, onCheckedChange = onChange)
    }
}
