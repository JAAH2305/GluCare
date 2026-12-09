package com.glucare.ui.screens

import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.background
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
fun Settings(dataStore: GluCareDataStore, onLogout: () -> Unit = {}) {

    var page by remember { mutableStateOf("Home") }
    var showLogout by remember { mutableStateOf(false) }
    if (page == "Home") {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(18.dp)
        ) {

            com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_0)), fontSize = 24.sp, fontWeight = FontWeight.Bold)

            com.glucare.AccessibleText(
                com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_1)),
                fontSize = 14.sp,
                color = Color(0xFF505C55)
            )

            Spacer(Modifier.height(20.dp))

            SectionTitle("Account")

            SettingItem("♙", "Profile") { page = "Profile" }
            SettingItem("🔒", "Privacy & Security") {
                page = "Privacy"
            }

            SectionTitle("Preferences")

            SettingItem("🔔", "Notification") {
                page = "Notification"
            }

            SectionTitle("Accessibility")

            SettingItem("◉", "Accessibility Settings") {
                page = "Accessibility"
            }

            SectionTitle("Other")

            SettingItem("ⓘ", "About GluCare") {
                page = "About"
            }

            SettingItem("↪", "Log Out") {
                showLogout = true
            }
        }

        if (showLogout) {
            AlertDialog(
                onDismissRequest = { showLogout = false },
                title = { com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_13))) },
                text = { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_180)) },
                confirmButton = {
                    com.glucare.AccessibleTextButton(onClick = { showLogout = false; onLogout() }) {
                        com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_55)), color = green)
                    }
                },
                dismissButton = {
                    com.glucare.AccessibleTextButton(onClick = { showLogout = false }) {
                        com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_54)))
                    }
                }
            )
        }

    } else {

        when (page) {

            "Profile" -> ProfilePage(dataStore) { page = "Home" }

            "Privacy" -> PrivacyPage(dataStore) { page = "Home" }

            "Notification" -> NotificationPage(dataStore) { page = "Home" }

            "Accessibility" -> AccessibilitySettings(dataStore) {
                page = "Home"
            }

            "About" -> AboutPage { page = "Home" }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    com.glucare.AccessibleText(
        title,
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        color = dark,
        modifier = Modifier.padding(top = 15.dp, bottom = 7.dp)
    )
}

@Composable
fun SettingItem(
    icon: String,
    title: String,
    value: String = "",
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .background(pale, RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        com.glucare.AccessibleText(icon, fontSize = 17.sp)
        Spacer(Modifier.width(12.dp))

        com.glucare.AccessibleText(com.glucare.tr(title), fontSize = 15.sp, modifier = Modifier.weight(1f))

        if (value.isNotEmpty()) {
            com.glucare.AccessibleText(value, fontSize = 14.sp, color = Color(0xFF505C55))
        }

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_218), fontSize = 20.sp)
    }
}

@Composable
fun PageTitle(title: String, onBack: () -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onBack() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        com.glucare.AccessibleText(
            androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_219),
            fontSize = 28.sp,
            color = dark
        )

        Spacer(Modifier.width(15.dp))

        com.glucare.AccessibleText(
            title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfilePage(
    dataStore: GluCareDataStore,
    onBack: () -> Unit
) {
    val savedName by dataStore.userName.collectAsState(initial = "")
    val savedEmail by dataStore.userEmail.collectAsState(initial = "")

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    LaunchedEffect(savedName) {
        name = savedName
    }

    LaunchedEffect(savedEmail) {
        email = savedEmail
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {
        PageTitle("Profile", onBack)

        com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_14)), fontSize = 15.sp)

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(15.dp))

        com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_15)), fontSize = 15.sp)

        OutlinedTextField(
            value = email,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        MainButton("Save Changes") {
            scope.launch {
                dataStore.saveProfile(name, email)
                onBack()
            }
        }
    }
}

@Composable
fun PrivacyPage(
    dataStore: GluCareDataStore,
    onBack: () -> Unit
) {
    val biometric by dataStore.biometricLogin.collectAsState(initial = false)
    val data by dataStore.shareUsageData.collectAsState(initial = true)

    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {
        PageTitle("Privacy & Security", onBack)

        ToggleItem("Biometric Login", biometric) {
            scope.launch {
                dataStore.savePrivacy(it, data)
            }
        }

        ToggleItem("Share Usage Data", data) {
            scope.launch {
                dataStore.savePrivacy(biometric, it)
            }
        }
    }
}
@Composable
fun NotificationPage(
    dataStore: GluCareDataStore,
    onBack: () -> Unit
) {
    val glucose by dataStore.glucoseNotification.collectAsState(initial = true)
    val medication by dataStore.medicationNotification.collectAsState(initial = true)
    val meals by dataStore.mealsNotification.collectAsState(initial = true)
    val activity by dataStore.activityNotification.collectAsState(initial = false)

    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {
        PageTitle("Notifications", onBack)

        ToggleItem("Blood Glucose Reminders", glucose) {
            scope.launch {
                dataStore.saveNotifications(
                    it, medication, meals, activity
                )
            }
        }

        ToggleItem("Medication Reminders", medication) {
            scope.launch {
                dataStore.saveNotifications(
                    glucose, it, meals, activity
                )
            }
        }

        ToggleItem("Meal Reminders", meals) {
            scope.launch {
                dataStore.saveNotifications(
                    glucose, medication, it, activity
                )
            }
        }

        ToggleItem("Activity Reminders", activity) {
            scope.launch {
                dataStore.saveNotifications(
                    glucose, medication, meals, it
                )
            }
        }
    }
}
@Composable
fun AboutPage(onBack: () -> Unit) {

    Column(Modifier.fillMaxSize().background(Color.White).verticalScroll(rememberScrollState()).padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(14.dp)) {
        PageTitle("About GluCare", onBack)
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = pale)) {
            Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_220), fontSize = 40.sp)
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.app_name), fontSize = 30.sp, fontWeight = FontWeight.Bold, color = green)
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_175), color = dark)
                com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_177), modifier = Modifier.padding(top = 10.dp), color = dark)
            }
        }
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_176), fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_178))
        listOf("💧 Glucose tracking", "💊 Medication", "🍴 Meals", "🏃 Activity").forEach { item ->
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = pale)) { com.glucare.AccessibleText(item, Modifier.padding(14.dp), color = dark) }
        }
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_179), color = dark, fontSize = 13.sp)
    }
}

@Composable
fun AccessibilitySettings(
    dataStore: GluCareDataStore,
    onBack: () -> Unit
) {
    val savedTextSize by dataStore.textSize.collectAsState(initial = "Medium")
    val contrast by dataStore.highContrast.collectAsState(initial = false)
    val buttons by dataStore.largeButtons.collectAsState(initial = true)
    val voice by dataStore.voiceAssistance.collectAsState(initial = false)
    val motion by dataStore.reduceMotion.collectAsState(initial = false)

    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {
        PageTitle("Accessibility Settings", onBack)

        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_123), color = Color(0xFF505C55))

        Spacer(Modifier.height(20.dp))

        com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_30)), fontWeight = FontWeight.Bold)

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            listOf("Small", "Medium", "Large").forEach {
                com.glucare.AccessibleButton(
                    onClick = {
                        scope.launch {
                            dataStore.saveAccessibility(
                                it, contrast, buttons, voice, motion
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (savedTextSize == it) green else pale,
                        contentColor = if (savedTextSize == it) Color.White else dark
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    com.glucare.AccessibleText(com.glucare.tr(it), fontSize = 14.sp)
                }
            }
        }

        Spacer(Modifier.height(15.dp))

        ToggleItem("High Contrast", contrast) {
            scope.launch {
                dataStore.saveAccessibility(
                    savedTextSize, it, buttons, voice, motion
                )
            }
        }

        ToggleItem("Large Buttons", buttons) {
            scope.launch {
                dataStore.saveAccessibility(
                    savedTextSize, contrast, it, voice, motion
                )
            }
        }

        ToggleItem("Voice Assistance", voice) {
            scope.launch {
                dataStore.saveAccessibility(
                    savedTextSize, contrast, buttons, it, motion
                )
            }
        }

        ToggleItem("Reduce Motion", motion) {
            scope.launch {
                dataStore.saveAccessibility(
                    savedTextSize, contrast, buttons, voice, it
                )
            }
        }

        val speak = com.glucare.LocalSpeech.current
        val announcement = com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_10))
        if (voice) MainButton("Read screen aloud") { speak(announcement) }
        Spacer(Modifier.height(15.dp))

        MainButton("Reset to Default") {
            scope.launch {
                dataStore.saveAccessibility(
                    "Medium", false, true, false, false
                )
            }
        }
    }
}
@Composable
fun ToggleItem(
    title: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 9.dp)
            .background(pale, RoundedCornerShape(10.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        com.glucare.AccessibleText(com.glucare.tr(title), modifier = Modifier.weight(1f), fontSize = 15.sp)

        Switch(
            checked = checked,
            onCheckedChange = onChange
        )
    }
}

@Composable
fun MainButton(title: String, onClick: () -> Unit) {
    com.glucare.AccessibleButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = if (com.glucare.LocalLargeButtons.current) 60.dp else 48.dp),
        colors = ButtonDefaults.buttonColors(containerColor = green),
        shape = RoundedCornerShape(10.dp)
    ) {
        com.glucare.AccessibleText(com.glucare.tr(title))
    }
}

