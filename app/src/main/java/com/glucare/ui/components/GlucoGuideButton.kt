package com.glucare.ui.components
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable fun GlucoGuideButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
 com.glucare.AccessibleButton(onClick=onClick, modifier=modifier.fillMaxWidth().heightIn(min = if (com.glucare.LocalLargeButtons.current) 64.dp else 48.dp), shape=RoundedCornerShape(12.dp)) { com.glucare.AccessibleText(com.glucare.tr(text)) }
}
