package com.glucare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glucare.ui.components.GlucoGuideLogoCircle
import com.glucare.ui.theme.AppBackground
import com.glucare.ui.theme.GlucoGuideLogInTheme
import com.glucare.ui.theme.InputBorder
import com.glucare.ui.theme.OlivePrimary
import com.glucare.ui.theme.TextMuted
import com.glucare.ui.theme.TextPrimary
import com.glucare.ui.theme.TextSecondary

@Composable
fun SplashScreen(
    onNavigateNext: () -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize().background(AppBackground)
            .verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Spacer(Modifier.height(48.dp))
        GlucoGuideLogoCircle(size = 130.dp)
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.app_name), color = TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_289), color = TextSecondary, textAlign = TextAlign.Center)
        Spacer(Modifier.height(40.dp))
        com.glucare.AccessibleButton(onClick = onNavigateNext, modifier = Modifier.fillMaxWidth()) { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_113)) }
        com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_290), color = TextMuted, textAlign = TextAlign.Center)
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    GlucoGuideLogInTheme {
        SplashScreen()
    }
}
