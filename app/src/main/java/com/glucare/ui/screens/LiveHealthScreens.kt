package com.glucare.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.glucare.*
import com.glucare.data.*
import java.util.Calendar
import java.util.Date
import java.text.DateFormat
import kotlinx.coroutines.launch

@Composable private fun LivePage(title: String, back: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AccessibleTextButton(onClick = back) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_265)) }
        AccessibleText(title, style = MaterialTheme.typography.headlineMedium)
        content()
    }
}
@Composable private fun LiveCard(content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp), content = content) }
}
private fun dayKey(time: Long): Long = Calendar.getInstance().apply { timeInMillis = time; set(Calendar.HOUR_OF_DAY,0); set(Calendar.MINUTE,0); set(Calendar.SECOND,0); set(Calendar.MILLISECOND,0) }.timeInMillis
@Composable fun LiveMeals(items: List<MealEntity>, history: Boolean, back: () -> Unit, add: () -> Unit, details: (Long) -> Unit, showHistory: () -> Unit) {
    val visible = if(history) items else items.filter { dayKey(it.loggedAt) == dayKey(System.currentTimeMillis()) }
    LivePage(if(history) "Meals History" else "Meals Tracking", back) {
        if(!history) { AccessibleText("${visible.map { it.mealCategory }.distinct().size} meal types logged today"); AccessibleTextButton(onClick = showHistory) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_50)) } }
        if(visible.isEmpty()) AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_266))
        visible.forEach { item -> LiveCard { AccessibleText(item.mealCategory, style = MaterialTheme.typography.titleMedium); AccessibleText(item.foodDescription); AccessibleText("${item.portionSize} • ${DateFormat.getDateTimeInstance().format(Date(item.loggedAt))}"); AccessibleTextButton(onClick = { details(item.mealId) }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_267)) } } }
        AccessibleButton(onClick = add, modifier = Modifier.fillMaxWidth()) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_268)) }
    }
}
@Composable fun LiveMealDetails(item: MealEntity?, back: () -> Unit, edit: () -> Unit, delete: () -> Unit, done: () -> Unit) {
    LivePage("Meal Details", back) {
        if(item == null) AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_269)) else {
            LiveCard { AccessibleText(item.foodDescription, style = MaterialTheme.typography.titleLarge); AccessibleText(item.mealCategory); AccessibleText("Portion: ${item.portionSize}"); AccessibleText(DateFormat.getDateTimeInstance().format(Date(item.loggedAt))); AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_270)) }
            AccessibleButton(onClick = edit) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_103)) }; ConfirmDelete("Meal", delete); AccessibleTextButton(onClick = done) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_49)) }
        }
    }
}
@Composable private fun ConfirmDelete(label: String, delete: () -> Unit) {
    var confirm by remember { mutableStateOf(false) }
    AccessibleTextButton(onClick = { confirm = true }) { AccessibleText("Delete $label") }
    if(confirm) AlertDialog(onDismissRequest = { confirm = false }, title = { AccessibleText("Delete $label?") }, confirmButton = { AccessibleTextButton(onClick = { confirm = false; delete() }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_97)) } }, dismissButton = { AccessibleTextButton(onClick = { confirm = false }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_54)) } })
}
@Composable fun LiveMeds(items: List<MedicationEntity>, back: () -> Unit, add: () -> Unit, details: (Long) -> Unit, schedule: () -> Unit) {
    var search by remember { mutableStateOf("") }
    LivePage("My Medications", back) {
        OutlinedTextField(search, { search = it }, label = { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_160)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        if(items.isEmpty()) AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_271))
        items.filter { it.medicationName.contains(search,true) }.forEach { item -> LiveCard { AccessibleText(item.medicationName, style = MaterialTheme.typography.titleMedium); AccessibleText("${item.dosageAmount} • ${item.medicationType}"); AccessibleText("${item.intakeFrequency} • ${item.instructions.orEmpty()}"); AccessibleTextButton(onClick = { details(item.medicationId) }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_267)) } } }
        AccessibleButton(onClick = add, modifier = Modifier.fillMaxWidth()) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_272)) }
        AccessibleTextButton(onClick = schedule) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_26)) }
    }
}
@Composable fun LiveMedDetails(item: MedicationEntity?, back: () -> Unit, edit: () -> Unit, delete: () -> Unit) {
    LivePage("Medication Details", back) { if(item == null) AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_273)) else { LiveCard { AccessibleText(item.medicationName, style = MaterialTheme.typography.titleLarge); AccessibleText(item.medicationType); AccessibleText(item.dosageAmount); AccessibleText(item.intakeFrequency); AccessibleText(item.instructions.orEmpty()) }; AccessibleButton(onClick = edit) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_274)) }; ConfirmDelete("Medication",delete) } }
}
@Composable fun LiveSchedule(items: List<MedicationEntity>, doses: List<DoseEntity>, back: () -> Unit, toggle: (Long,Long) -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var date by remember { mutableLongStateOf(dayKey(System.currentTimeMillis())) }
    val scheduled = items.flatMap { item ->
        val hours = when { item.intakeFrequency.contains("four",true) -> listOf(8,12,16,20); item.intakeFrequency.contains("three",true) -> listOf(8,13,19); item.intakeFrequency.contains("twice",true) -> listOf(8,19); item.intakeFrequency.contains("needed",true) -> emptyList(); else -> listOf(when(item.instructions) { "Evening" -> 19; "Afternoon" -> 13; "Night" -> 21; else -> 8 }) }
        hours.map { hour -> item to Calendar.getInstance().apply { timeInMillis=date; set(Calendar.HOUR_OF_DAY,hour) }.timeInMillis }
    }
    val green = Color(0xFF365F50)
    val pale = Color(0xFFEDF2E8)
    val ink = Color(0xFF30372E)
    val gray = Color(0xFF505C55)
    fun shift(days: Int): Long = Calendar.getInstance().apply { timeInMillis = date; add(Calendar.DAY_OF_MONTH, days) }.timeInMillis
    val week = Calendar.getInstance().apply { timeInMillis = date; add(Calendar.DAY_OF_MONTH, 1 - get(Calendar.DAY_OF_WEEK)) }.timeInMillis
    val days = (0..6).map { offset -> Calendar.getInstance().apply { timeInMillis = week; add(Calendar.DAY_OF_MONTH, offset) }.timeInMillis }
    val takenCount = scheduled.count { (m,t) -> doses.any { it.medicationId == m.medicationId && it.scheduledTime == t } }
    Column(Modifier.fillMaxSize().background(Color(0xFFFAFBF9)).verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AccessibleTextButton(onClick = back) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_265), color = green) }
            Column(Modifier.weight(1f)) {
                AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_26), fontSize = 20.sp, fontWeight = FontWeight.Bold, color = ink)
                AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_254), fontSize = 14.sp, color = gray)
            }
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                AccessibleText(SimpleDateFormat("MMMM yyyy", Locale.US).format(Date(date)), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ink)
                AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_256), fontSize = 14.sp, color = gray)
            }
            AccessibleTextButton(onClick = { val c = Calendar.getInstance().apply { timeInMillis = date }; android.app.DatePickerDialog(context, { _,y,m,d -> date = Calendar.getInstance().apply { clear(); set(y,m,d) }.timeInMillis }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show() }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_257), fontSize = 25.sp, color = green) }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            AccessibleTextButton(onClick = { date = shift(-7) }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_275), color = green) }
            AccessibleTextButton(onClick = { date = shift(7) }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_276), color = green) }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            items(days) { day ->
                val selected = day == date
                Column(Modifier.width(43.dp).clip(RoundedCornerShape(15.dp)).background(if(selected) green else Color.White).clickable { date = day }.padding(vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    AccessibleText(SimpleDateFormat("EEE", Locale.US).format(Date(day)), color = if(selected) Color.White else gray, fontSize = 13.sp)
                    Spacer(Modifier.height(8.dp))
                    AccessibleText(SimpleDateFormat("d", Locale.US).format(Date(day)), color = if(selected) Color.White else ink, fontWeight = FontWeight.Bold)
                }
            }
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                AccessibleText(if(date == dayKey(System.currentTimeMillis())) "Today's Plan" else SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date(date)), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ink)
                AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_258), fontSize = 14.sp, color = gray)
            }
            Box(Modifier.clip(RoundedCornerShape(10.dp)).background(pale).padding(10.dp)) { AccessibleText("$takenCount/${scheduled.size} Taken", color = green) }
        }
        if(scheduled.isEmpty()) Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = pale)) {
            Column(Modifier.padding(20.dp)) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_277), fontWeight = FontWeight.Bold, color = green); AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_278), color = gray) }
        }
        listOf("Morning", "Afternoon", "Evening").forEach { period ->
            val group = scheduled.filter { (_,time) -> val h = Calendar.getInstance().apply { timeInMillis = time }.get(Calendar.HOUR_OF_DAY); when(period) { "Morning" -> h < 12; "Afternoon" -> h in 12..17; else -> h >= 18 } }
            if(group.isNotEmpty()) {
                AccessibleText((when(period) { "Morning" -> "☀"; "Afternoon" -> "◉"; else -> "☾" }) + "  " + period, fontWeight = FontWeight.Bold, color = green)
                group.forEach { (item,time) ->
                    val taken = doses.any { it.medicationId == item.medicationId && it.scheduledTime == time }
                    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.clip(RoundedCornerShape(12.dp)).background(pale).padding(10.dp)) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_259), fontSize = 22.sp) }
                            Column(Modifier.weight(1f).padding(horizontal = 10.dp)) {
                                AccessibleText(item.medicationName, fontWeight = FontWeight.Bold, color = ink)
                                AccessibleText("${item.dosageAmount} • ${item.medicationType}", color = gray)
                                AccessibleText(DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(time)), color = green)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Checkbox(checked = taken, onCheckedChange = { toggle(item.medicationId,time) }, colors = CheckboxDefaults.colors(checkedColor = green))
                                AccessibleText(if(taken) "Taken" else "Mark taken", fontSize = 12.sp, color = gray)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable fun LiveMedicationReminder(items: List<MedicationEntity>, store: GluCareDataStore, back: () -> Unit) {
    val reminders by store.reminders.collectAsState(initial=emptyList())
    val scope=rememberCoroutineScope()
    val context=androidx.compose.ui.platform.LocalContext.current
    var selected by remember { mutableLongStateOf(-1L) }
    val item=items.find { it.medicationId==selected }
    if (item == null) {
        LivePage("Medication Reminder",back) {
            if(items.isEmpty()) AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_278))
            items.forEach { med -> LiveCard {
                AccessibleText(med.medicationName, style = MaterialTheme.typography.titleMedium)
                AccessibleText("${med.dosageAmount} • ${med.medicationType}")
                AccessibleTextButton(onClick={ selected=med.medicationId }) { AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_279)) }
            } }
        }
    } else key(item.medicationId) {
        val id = item.medicationId.toInt() xor Int.MIN_VALUE
        val old = reminders.find { it.id == id }
        val frequency = when(old?.days) { "Mon,Tue,Wed,Thu,Fri" -> "Weekdays"; "Sat,Sun" -> "Weekends"; else -> "Every day" }
        MedicationReminderScreen(onBack = { selected = -1L }, medicationName = item.medicationName,
            medicationDetails = "${item.dosageAmount} • ${item.medicationType}", initialTime = old?.time ?: "08:00 AM",
            initialFrequency = frequency, initialEnabled = old?.enabled ?: true,
            onSave = { time, repeat, enabled -> scope.launch {
                val days = when(repeat) { "Weekdays" -> "Mon,Tue,Wed,Thu,Fri"; "Weekends" -> "Sat,Sun"; else -> "" }
                store.saveReminders(reminders.filterNot { it.id == id } + ReminderItem(id,"💊",item.medicationName,time,if(days.isEmpty()) "Every day" else "Every week",days=days,enabled=enabled))
                selected = -1L
            } })
    }
}
