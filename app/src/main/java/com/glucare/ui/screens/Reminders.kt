package com.glucare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val green = Color(0xFF365F50)
private val pale = Color(0xFFE7EEE8)
private val dark = Color(0xFF26332E)

@Composable
fun Reminders(dataStore: GluCareDataStore) {

    var showAddScreen by remember { mutableStateOf(false) }

    val reminders by dataStore.reminders.collectAsState(
        initial = emptyList()
    )

    val scope = rememberCoroutineScope()

    if (showAddScreen) {

        AddGlucoseReminder(
            onBack = { showAddScreen = false },
            onSave = { newReminder ->

                scope.launch {
                    val updatedReminders = reminders + newReminder
                    dataStore.saveReminders(updatedReminders)
                    showAddScreen = false
                }
            }
        )

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            com.glucare.AccessibleText(
                com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_25)),
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = dark
            )

            Spacer(Modifier.height(8.dp))

            com.glucare.AccessibleText(
                androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_303),
                fontSize = 15.sp,
                color = Color(0xFF505C55)
            )

            Spacer(Modifier.height(25.dp))

            reminders.forEach { reminder ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .background(pale, RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    com.glucare.AccessibleText(reminder.icon, fontSize = 24.sp)

                    Spacer(Modifier.width(12.dp))

                    Column(Modifier.weight(1f)) {

                        com.glucare.AccessibleText(
                            reminder.name,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )

                        com.glucare.AccessibleText(
                            reminder.time,
                            fontSize = 14.sp,
                            color = Color(0xFF505C55)
                        )

                        com.glucare.AccessibleText(
                            if (reminder.repeat == "Every week" &&
                                reminder.days.isNotBlank()
                            ) reminder.days else reminder.repeat,
                            fontSize = 14.sp,
                            color = Color(0xFF505C55)
                        )
                    }

                    Switch(
                        checked = reminder.enabled,
                        onCheckedChange = { isEnabled ->

                            scope.launch {
                                val updated = reminders.map {
                                    if (it.id == reminder.id) {
                                        it.copy(enabled = isEnabled)
                                    } else {
                                        it
                                    }
                                }

                                dataStore.saveReminders(updated)
                            }
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = green,
                            uncheckedTrackColor = Color(0xFF626B66),
                            uncheckedThumbColor = Color.White,
                            uncheckedBorderColor = Color(0xFF424A46)
                        )
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            com.glucare.AccessibleButton(
                onClick = { showAddScreen = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = green
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_208), fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun AddGlucoseReminder(
    onBack: () -> Unit,
    onSave: (ReminderItem) -> Unit
) {

    var reminderName by remember {
        mutableStateOf("Check Blood Glucose")
    }

    var selectedTime by remember {
        mutableStateOf("12:00 PM")
    }

    var repeat by remember {
        mutableStateOf("Every day")
    }

    var selectedDays by remember {
        mutableStateOf(setOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"))
    }

    var reminderBefore by remember {
        mutableStateOf("10 minutes before")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clickable { onBack() },
                contentAlignment = Alignment.Center
            ) {
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_219), fontSize = 30.sp, color = dark)
            }

            Spacer(Modifier.width(12.dp))

            com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_225), fontSize = 22.sp)

            Spacer(Modifier.width(8.dp))

            com.glucare.AccessibleText(
                androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_304),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(5.dp))

        com.glucare.AccessibleText(
            androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_305),
            fontSize = 14.sp,
            color = Color(0xFF505C55)
        )

        Spacer(Modifier.height(18.dp))

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_149), fontSize = 14.sp)

        Spacer(Modifier.height(6.dp))

        OutlinedTextField(
            value = reminderName,
            onValueChange = { reminderName = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(Modifier.height(14.dp))

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_167), fontSize = 14.sp)

        val context = androidx.compose.ui.platform.LocalContext.current
        com.glucare.AccessibleOutlinedButton(onClick = {
            val now = java.util.Calendar.getInstance()
            android.app.TimePickerDialog(context, { _, hour, minute ->
                selectedTime = String.format(java.util.Locale.US, "%d:%02d %s", if (hour % 12 == 0) 12 else hour % 12, minute, if (hour < 12) "AM" else "PM")
            }, now.get(java.util.Calendar.HOUR_OF_DAY), now.get(java.util.Calendar.MINUTE), false).show()
        }, modifier = Modifier.fillMaxWidth()) { com.glucare.AccessibleText(selectedTime) }


        Spacer(Modifier.height(12.dp))

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_151), fontSize = 14.sp)

        ChoiceRow(
            value = repeat,
            options = listOf("Every day", "Every week", "Once"),
            onSelect = { repeat = it }
        )

        Spacer(Modifier.height(12.dp))

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_96), fontSize = 14.sp)

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                .forEach { day ->

                    val selected = selectedDays.contains(day)

                    Box(
                        modifier = Modifier
                            .size(35.dp)
                            .background(
                                if (selected) green else pale,
                                RoundedCornerShape(50)
                            )
                            .clickable {
                                selectedDays =
                                    if (selected) selectedDays - day
                                    else selectedDays + day
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        com.glucare.AccessibleText(
                            day.take(1),
                            fontSize = 14.sp,
                            color = if (selected) Color.White else dark
                        )
                    }
                }
        }

        Spacer(Modifier.height(14.dp))

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_148), fontSize = 14.sp)

        ChoiceRow(
            value = reminderBefore,
            options = listOf(
                "At time of reminder",
                "5 minutes before",
                "10 minutes before",
                "15 minutes before",
                "30 minutes before"
            ),
            onSelect = { reminderBefore = it }
        )

        Spacer(Modifier.height(18.dp))

        com.glucare.AccessibleButton(
            onClick = {

                if (reminderName.isNotBlank()) {

                    onSave(
                        ReminderItem(
                            id = System.currentTimeMillis().toInt(),
                            icon = "🔔",
                            name = reminderName,
                            time = selectedTime,
                            repeat = repeat,
                            days = selectedDays.sorted().joinToString(", "),
                            reminderBefore = reminderBefore,
                            enabled = true
                        )
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = green
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_158), fontSize = 14.sp)
        }
    }
}

@Composable
fun ChoiceRow(
    value: String,
    options: List<String>,
    onSelect: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Box {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp)
                .background(pale, RoundedCornerShape(10.dp))
                .clickable { expanded = true }
                .padding(13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_225), fontSize = 15.sp)

            Spacer(Modifier.width(10.dp))

            com.glucare.AccessibleText(
                value,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )

            com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_218), fontSize = 20.sp)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {

            options.forEach { option ->

                DropdownMenuItem(
                    text = { com.glucare.AccessibleText(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}