package com.glucare

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import android.speech.tts.TextToSpeech
import java.util.Locale

val LocalVoice = compositionLocalOf { false }
val LocalSpeech = compositionLocalOf<(String) -> Unit> { {} }

@Composable fun SpeechProvider(enabled: Boolean, arabic: Boolean, content: @Composable () -> Unit) {
    val context = LocalContext.current
    var engine by remember { mutableStateOf<TextToSpeech?>(null) }
    var ready by remember { mutableStateOf(false) }
    DisposableEffect(context, enabled) {
        ready = false
        val tts = if (enabled) TextToSpeech(context.applicationContext) { status -> ready = status == TextToSpeech.SUCCESS } else null
        engine = tts
        onDispose { tts?.stop(); tts?.shutdown(); engine = null; ready = false }
    }
    val speak: (String) -> Unit = { value ->
        if (enabled && ready) engine?.let { tts ->
            tts.language = if (arabic) Locale("ar") else Locale.ENGLISH
            tts.speak(value, TextToSpeech.QUEUE_FLUSH, null, "glucare")
        }
    }
    CompositionLocalProvider(LocalVoice provides enabled, LocalSpeech provides speak, content = content)
}

@Composable fun AccessibleText(text: String, modifier: Modifier = Modifier, color: Color = Color.Unspecified,
 fontSize: TextUnit = TextUnit.Unspecified, fontStyle: FontStyle? = null, fontWeight: FontWeight? = null,
 fontFamily: FontFamily? = null, letterSpacing: TextUnit = TextUnit.Unspecified, textDecoration: TextDecoration? = null,
 textAlign: TextAlign? = null, lineHeight: TextUnit = TextUnit.Unspecified, overflow: TextOverflow = TextOverflow.Clip,
 softWrap: Boolean = true, maxLines: Int = Int.MAX_VALUE, minLines: Int = 1, style: TextStyle = LocalTextStyle.current) {
    val actual = tr(text)
    val contrast = if (LocalHighContrast.current && color != Color.Unspecified && color.luminance() < 0.55f) Color.Black else color
    Text(text = actual, modifier = modifier, color = contrast, fontSize = fontSize, fontStyle = fontStyle, fontWeight = fontWeight,
        fontFamily = fontFamily, letterSpacing = letterSpacing, textDecoration = textDecoration, textAlign = textAlign,
        lineHeight = lineHeight, overflow = overflow, softWrap = softWrap, maxLines = maxLines, minLines = minLines, style = style)
}
@Composable fun AccessibleButton(onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
 shape: Shape = ButtonDefaults.shape, colors: ButtonColors = ButtonDefaults.buttonColors(), elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
 border: BorderStroke? = null, contentPadding: PaddingValues = ButtonDefaults.ContentPadding, content: @Composable RowScope.() -> Unit) {
 Button(onClick, Modifier.heightIn(min = if (LocalLargeButtons.current) 64.dp else 48.dp).then(modifier), enabled, shape, colors, elevation, border, contentPadding, content = content)
}
@Composable fun AccessibleOutlinedButton(onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
 shape: Shape = ButtonDefaults.shape, colors: ButtonColors = ButtonDefaults.outlinedButtonColors(), elevation: ButtonElevation? = null,
 border: BorderStroke? = ButtonDefaults.outlinedButtonBorder, contentPadding: PaddingValues = ButtonDefaults.ContentPadding, content: @Composable RowScope.() -> Unit) {
 OutlinedButton(onClick, Modifier.heightIn(min = if (LocalLargeButtons.current) 64.dp else 48.dp).then(modifier), enabled, shape, colors, elevation, border, contentPadding, content = content)
}
@Composable fun AccessibleTextButton(onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
 shape: Shape = ButtonDefaults.shape, colors: ButtonColors = ButtonDefaults.textButtonColors(), elevation: ButtonElevation? = null,
 border: BorderStroke? = null, contentPadding: PaddingValues = ButtonDefaults.TextButtonContentPadding, content: @Composable RowScope.() -> Unit) {
 TextButton(onClick, Modifier.heightIn(min = if (LocalLargeButtons.current) 56.dp else 48.dp).then(modifier), enabled, shape, colors, elevation, border, contentPadding, content = content)
}
