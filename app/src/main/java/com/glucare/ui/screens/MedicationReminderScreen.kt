
package com.glucare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glucare.ui.theme.GluCareTheme

private val ReminderBg = Color(0xFFFAFBF9)
private val ReminderGreen = Color(0xFF365F50)
private val ReminderText = Color(0xFF30372E)
private val ReminderGray = Color(0xFF505C55)
private val ReminderBorder = Color(0xFFE8EBE7)
private val ReminderLightGreen = Color(0xFFEDF2E8)

@Composable
fun MedicationReminderScreen(onBack: () -> Unit = {}, medicationName: String = "Medication", medicationDetails: String = "", initialTime: String = "08:00 AM", initialFrequency: String = "Every day", initialEnabled: Boolean = true, onSave: (String, String, Boolean) -> Unit = { _, _, _ -> }) {
    val context = androidx.compose.ui.platform.LocalContext.current

    var selectedTime by remember { mutableStateOf(initialTime) }
    var selectedFrequency by remember { mutableStateOf(initialFrequency) }
    var reminderEnabled by remember { mutableStateOf(initialEnabled) }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ReminderBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_221),
                modifier = Modifier.clickable(onClick = onBack),
                fontSize = 30.sp,
                color = ReminderGray
            )

            Spacer(modifier = Modifier.width(12.dp))

            com.glucare.AccessibleText(
                text = com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_27)),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = ReminderText
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(ReminderLightGreen)
                .padding(vertical = 25.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    com.glucare.AccessibleText(
                        text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_222),
                        fontSize = 30.sp
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                com.glucare.AccessibleText(
                    text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_223),
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = ReminderText
                )

                Spacer(modifier = Modifier.height(6.dp))

                com.glucare.AccessibleText(
                    text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_224),
                    fontSize = 15.sp,
                    color = ReminderGray
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_130),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = ReminderText
        )

        Spacer(modifier = Modifier.height(10.dp))

        ReminderCard {
            Column {
                com.glucare.AccessibleText(
                    text = medicationName,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ReminderText
                )

                Spacer(modifier = Modifier.height(5.dp))

                com.glucare.AccessibleText(
                    text = medicationDetails,
                    fontSize = 14.sp,
                    color = ReminderGray
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_150),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = ReminderText
        )

        Spacer(modifier = Modifier.height(10.dp))

        ReminderCard {
            Row(
                modifier = Modifier.fillMaxWidth().clickable {
                    val clock = java.util.Calendar.getInstance()
                    runCatching { java.text.SimpleDateFormat("hh:mm a", java.util.Locale.US).parse(selectedTime)?.let { clock.time = it } }
                    android.app.TimePickerDialog(context, { _, h, m ->
                        selectedTime = String.format(java.util.Locale.US, "%02d:%02d %s", if (h % 12 == 0) 12 else h % 12, m, if (h < 12) "AM" else "PM")
                    }, clock.get(java.util.Calendar.HOUR_OF_DAY), clock.get(java.util.Calendar.MINUTE), false).show()
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    com.glucare.AccessibleText(
                        text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_167),
                        fontSize = 14.sp,
                        color = ReminderGray
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    com.glucare.AccessibleText(
                        text = selectedTime,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ReminderGreen
                    )
                }

                com.glucare.AccessibleText(
                    text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_225),
                    fontSize = 27.sp,
                    color = ReminderGreen
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_151),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = ReminderText
        )

        Spacer(modifier = Modifier.height(10.dp))

        ReminderCard {
            Box {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = true },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    com.glucare.AccessibleText(
                        text = selectedFrequency,
                        fontSize = 14.sp,
                        color = ReminderText
                    )

                    com.glucare.AccessibleText(
                        text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_226),
                        fontSize = 20.sp,
                        color = ReminderGray
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    listOf(
                        "Every day",
                        "Weekdays",
                        "Weekends"
                    ).forEach { option ->
                        DropdownMenuItem(
                            text = { com.glucare.AccessibleText(option) },
                            onClick = {
                                selectedFrequency = option
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_141),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = ReminderText
        )

        Spacer(modifier = Modifier.height(10.dp))

        ReminderCard {
            Column {
                ReminderSwitchRow(
                    title = "Medication reminder",
                    subtitle = "Receive a notification at the selected time",
                    checked = reminderEnabled,
                    onCheckedChange = { reminderEnabled = it }
                )


            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        com.glucare.AccessibleButton(
            onClick = { onSave(selectedTime, selectedFrequency, reminderEnabled) },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ReminderGreen
            )
        ) {
            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_158),
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun ReminderCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(15.dp))
            .background(Color.White)
            .padding(16.dp),
        content = content
    )
}

@Composable
private fun ReminderSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            com.glucare.AccessibleText(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = ReminderText
            )

            Spacer(modifier = Modifier.height(4.dp))

            com.glucare.AccessibleText(
                text = subtitle,
                fontSize = 14.sp,
                color = ReminderGray
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = ReminderGreen
            )
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 393,
    heightDp = 852
)
@Composable
fun MedicationReminderScreenPreview() {
    GluCareTheme {
        MedicationReminderScreen()
    }
}
