package com.glucare.ui.screens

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

private val ActivityGreen = Color(0xFF365F50)
private val ActivityDarkText = Color(0xFF263B33)
private val ActivityLight = Color(0xFFE7EEE8)
private val ActivityBg = Color(0xFFFAFBF9)

@Composable
fun ActivityHomeScreen(
    activities: List<ActivityItem>,
    greeting: String = "Welcome!",
    totalSteps: Int,
    totalDurationMin: Int,
    totalCalories: Int,
    selectedBottomTab: Int = 0,
    onSelectBottomTab: (Int) -> Unit = {},
    onViewHistoryClick: () -> Unit = {},
    onActivityClick: (ActivityItem) -> Unit = {},
    onAddActivityClick: () -> Unit = {}
) {
    Scaffold(
        containerColor = ActivityBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(ActivityBg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(ActivityLight),
                contentAlignment = Alignment.Center
            ) {
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_227), fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))

            com.glucare.AccessibleText(
                text = greeting,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = ActivityDarkText
            )

            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_228),
                fontSize = 15.sp,
                color = Color(0xFF505C55)
            )

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        com.glucare.AccessibleText(
                            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_169),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = ActivityDarkText
                        )

                        com.glucare.AccessibleText(
                            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_229),
                            color = ActivityGreen,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onViewHistoryClick() }
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ActivityStat(
                            emoji = "👣",
                            value = "%,d".format(totalSteps),
                            label = "Steps",
                            modifier = Modifier.weight(1f)
                        )
                        ActivityStat(
                            emoji = "🕒",
                            value = "$totalDurationMin min",
                            label = "Duration",
                            modifier = Modifier.weight(1f)
                        )
                        ActivityStat(
                            emoji = "🔥",
                            value = "$totalCalories",
                            label = "kcal Burned",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_146),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = ActivityDarkText
            )

            Spacer(modifier = Modifier.height(10.dp))

            activities.take(3).forEach { item ->
                ActivityRow(
                    item = item,
                    onClick = { onActivityClick(item) }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            com.glucare.AccessibleButton(
                onClick = onAddActivityClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ActivityGreen,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                com.glucare.AccessibleText(
                    text = androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_209),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = ActivityLight),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFCBDAD0)),
                        contentAlignment = Alignment.Center
                    ) {
                        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_230), fontSize = 18.sp, color = ActivityDarkText)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        com.glucare.AccessibleText(
                            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_231),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = ActivityDarkText
                        )
                        com.glucare.AccessibleText(
                            text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_232),
                            fontSize = 14.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ActivityStat(
    emoji: String,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(105.dp),
        colors = CardDefaults.cardColors(containerColor = ActivityLight),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            com.glucare.AccessibleText(emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(4.dp))
            com.glucare.AccessibleText(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = ActivityDarkText
            )
            com.glucare.AccessibleText(
                text = label,
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
private fun ActivityRow(
    item: ActivityItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(13.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(ActivityLight),
                contentAlignment = Alignment.Center
            ) {
                com.glucare.AccessibleText(item.icon, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                com.glucare.AccessibleText(
                    text = item.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = ActivityDarkText
                )
                com.glucare.AccessibleText(
                    text = "${item.durationMinutes} min  •  ${item.calories} kcal",
                    fontSize = 14.sp,
                    color = Color(0xFF505C55)
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                com.glucare.AccessibleText(
                    text = item.time,
                    fontSize = 14.sp,
                    color = Color(0xFF505C55)
                )
                com.glucare.AccessibleText(
                    text = item.dateLabel,
                    fontSize = 14.sp,
                    color = ActivityGreen
                )
            }

            com.glucare.AccessibleText(
                text = androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_233),
                color = ActivityGreen,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun GluCareBottomBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    data class NavItem(val label: String, val symbol: String)

    val items = listOf(
        NavItem("Home", "🏠"),
        NavItem("Glucose", "🩸"),
        NavItem("Medication", "💊"),
        NavItem("Meals", "🍽"),
        NavItem("More", "•••")
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 2.dp
    ) {
        items.forEachIndexed { index, item ->
            val selected = selectedIndex == index
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(index) },
                icon = {
                    com.glucare.AccessibleText(
                        text = item.symbol,
                        fontSize = 16.sp
                    )
                },
                label = {
                    com.glucare.AccessibleText(
                        text = item.label,
                        fontSize = 14.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ActivityDarkText,
                    selectedTextColor = ActivityDarkText,
                    unselectedIconColor = Color(0xFF505C55),
                    unselectedTextColor = Color(0xFF505C55),
                    indicatorColor = ActivityLight
                )
            )
        }
    }
}