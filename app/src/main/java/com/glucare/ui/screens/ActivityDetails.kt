package com.glucare.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DetailsGreen = Color(0xFF365F50)
private val DetailsLight = Color(0xFFE7EEE8)
private val DetailsBg = Color(0xFFF8FAF8)
private val DetailsDarkText = Color(0xFF26332C)

@Composable
fun ActivityDetailsScreen(
    activity: ActivityItem,
    onBackClick: () -> Unit = {},
    onEditClick: (ActivityItem) -> Unit = {},
    onDeleteClick: (ActivityItem) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailsBg)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_221),
                color = DetailsDarkText,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(end = 16.dp, top = 8.dp, bottom = 8.dp, start = 4.dp)
                    .clickable { onBackClick() }
            )

            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_70),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = DetailsDarkText
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Center Icon & Title
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFDDE3DF)),
                contentAlignment = Alignment.Center
            ) {
                com.glucare.AccessibleText(text = activity.icon, fontSize = 34.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))

            com.glucare.AccessibleText(
                text = activity.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = DetailsDarkText
            )

            com.glucare.AccessibleText(
                text = "${activity.durationMinutes} min",
                fontSize = 15.sp,
                color = Color(0xFF505C55)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Summary 3-column Card (Calories, Steps, Heart Rate)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DetailsLight)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp, horizontal = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SummaryStatColumn(
                    icon = "🔥",
                    value = "${activity.calories}",
                    unit = "kcal",
                    label = "Calories Burned",
                    modifier = Modifier.weight(1f)
                )

                SummaryStatColumn(
                    icon = "👣",
                    value = "%,d".format(activity.steps),
                    unit = "",
                    label = "Steps\n(approx.)",
                    modifier = Modifier.weight(1f)
                )

                SummaryStatColumn(
                    icon = "💚",
                    value = activity.heartRate?.toString() ?: "-",
                    unit = "",
                    label = "Heart Rate\n(approx.)",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Date & Time
        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_292),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = DetailsDarkText
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            com.glucare.AccessibleText(
                text = activity.dateLabel,
                fontSize = 14.sp,
                color = DetailsDarkText
            )
            com.glucare.AccessibleText(
                text = activity.time,
                fontSize = 14.sp,
                color = Color(0xFF505C55)
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(top = 10.dp),
            color = Color(0xFFE5E5E5)
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Notes
        com.glucare.AccessibleText(
            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_293),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = DetailsDarkText
        )
        Spacer(modifier = Modifier.height(6.dp))
        com.glucare.AccessibleText(
            text = activity.notes.ifEmpty { "No notes added." },
            fontSize = 14.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Edit Activity Button
        com.glucare.AccessibleButton(
            onClick = { onEditClick(activity) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DetailsGreen,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_102),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Delete Activity Outlined Button
        com.glucare.AccessibleOutlinedButton(
            onClick = { onDeleteClick(activity) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            border = BorderStroke(1.dp, Color(0xFFD5DBD7)),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = DetailsDarkText
            )
        ) {
            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_294),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun SummaryStatColumn(
    icon: String,
    value: String,
    unit: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        com.glucare.AccessibleText(text = icon, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(4.dp))
        com.glucare.AccessibleText(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = DetailsDarkText
        )
        if (unit.isNotEmpty()) {
            com.glucare.AccessibleText(
                text = unit,
                fontSize = 14.sp,
                color = Color(0xFF505C55)
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        com.glucare.AccessibleText(
            text = label,
            fontSize = 14.sp,
            color = Color(0xFF505C55),
            lineHeight = 13.sp
        )
    }
}