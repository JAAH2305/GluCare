package com.glucare.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.glucare.ui.theme.GlucoseColors as Palette

@Composable
fun ReadingDetailsRoute(
    reading: GlucoseReading,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var confirmDelete by rememberSaveable(reading.id) { mutableStateOf(false) }
    ReadingDetailsScreen(reading, onBack, onEdit, onDelete, modifier, confirmDelete, { confirmDelete = it })
}

@Composable
fun ReadingDetailsScreen(
    reading: GlucoseReading,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
    confirmDelete: Boolean, onConfirmDeleteChange: (Boolean) -> Unit,
) {
    GlucosePage(modifier, "Reading Details", onBack) {
        GlucoseCard(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                    com.glucare.AccessibleText(reading.value.toString(), fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Palette.Ink)
                    SupportingText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_291))
                }
                GlucoseBadge(reading.status)
            }
            SupportingText(readingDateTime(reading.timestamp), Modifier.align(Alignment.CenterHorizontally).padding(top = 7.dp))
        }
        SectionLabel(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_145))
        GlucoseCard(Modifier.fillMaxWidth(), color = Color.White, outlined = true) {
            InformationRow(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_95), readingDateTime(reading.timestamp))
            InformationRow(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_164), reading.tag ?: "—")
            InformationRow(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_139), reading.notes.ifBlank { "—" })
            InformationRow(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_78), "Manual entry")
        }
        Spacer(Modifier.height(100.dp))
        PrimaryGlucoseButton(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_51), onEdit, Modifier.fillMaxWidth(0.75f).align(Alignment.CenterHorizontally))
        com.glucare.AccessibleOutlinedButton(
            onClick = { onConfirmDeleteChange(true) },
            modifier = Modifier.fillMaxWidth(0.75f).align(Alignment.CenterHorizontally).heightIn(min = 48.dp),
            shape = RoundedCornerShape(13.dp), border = BorderStroke(1.dp, Palette.Red),
        ) { com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_52)), color = Palette.Red, fontWeight = FontWeight.SemiBold) }
    }
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { onConfirmDeleteChange(false) },
            title = { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_98)) },
            text = { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_187)) },
            confirmButton = {
                com.glucare.AccessibleTextButton(onClick = {
                    onConfirmDeleteChange(false)
                    onDelete()
                }) { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_97), color = Palette.Red) }
            },
            dismissButton = { com.glucare.AccessibleTextButton(onClick = { onConfirmDeleteChange(false) }) { com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_54))) } },
        )
    }
}

@Composable
private fun InformationRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        com.glucare.AccessibleText(label, Modifier.weight(0.85f), color = Palette.Ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        SupportingText(value, Modifier.weight(1.15f))
    }
}
