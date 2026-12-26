package com.v2ray.ang.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay

/** Thin luminous glass divider replacing the old repeated ASCII rule. */
@Composable
fun TerminalRule(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.outlineVariant,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(
                Brush.horizontalGradient(
                    listOf(Color.Transparent, color, Color.Transparent)
                )
            )
    )
}

/** Blinking block cursor used after prompts and titles. */
@Composable
fun BlinkingCursor(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
) {
    // Toggle at human blink speed instead of running a 60 fps infinite transition: this keeps
    // the cursor alive without scheduling a frame on every vsync, and pauses in the background.
    val visible = remember { mutableStateOf(true) }
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            visible.value = true
            while (true) {
                delay(530)
                visible.value = !visible.value
            }
        }
    }
    val cursorWidth = with(LocalDensity.current) { 7.sp.toDp() }
    val cursorHeight = with(LocalDensity.current) { 13.sp.toDp() }
    Box(
        modifier = modifier
            .size(width = cursorWidth, height = cursorHeight)
            .drawBehind {
                // State is read in the draw phase so a blink only redraws this tiny node.
                if (visible.value) {
                    drawRoundRect(
                        color = color,
                        topLeft = Offset.Zero,
                        size = Size(size.width, size.height),
                        cornerRadius = CornerRadius(2.dp.toPx()),
                    )
                }
            }
    )
}

/** Prompt text like ">". */
@Composable
fun TerminalPrompt(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
) {
    Text(
        text = ">",
        modifier = modifier,
        color = color,
        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = TerminalMonoFontFamily),
        fontWeight = FontWeight.Bold,
        maxLines = 1,
    )
}

/** Glass pill toggle indicator. The owning row supplies switch/checkbox semantics. */
@Composable
fun TerminalToggleLabel(
    checked: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val glass = LocalGlassColors.current
    val shape = RoundedCornerShape(999.dp)
    val trackColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
        checked -> MaterialTheme.colorScheme.primary
        else -> glass.pillColor
    }
    val thumbColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        checked -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val borderColor = when {
        !enabled -> glass.panelBorder.copy(alpha = 0.5f)
        checked -> MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
        else -> glass.panelBorder
    }
    Box(
        modifier = modifier
            .size(width = 42.dp, height = 24.dp)
            .clearAndSetSemantics {}
            .clip(shape)
            .background(trackColor)
            .border(1.dp, borderColor, shape)
            .padding(horizontal = 3.dp),
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart,
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(thumbColor)
        )
    }
}

/**
 * Liquid Glass dialog with a luminous rounded frame, a "> " header prompt and a soft divider
 * above the action buttons.
 */
@Composable
fun TerminalAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    containerColor: Color = Color.Unspecified,
) {
    val glass = LocalGlassColors.current
    val shape = RoundedCornerShape(24.dp)
    val fillBrush = if (containerColor != Color.Unspecified && containerColor != Color.Transparent) {
        SolidColor(containerColor)
    } else {
        glass.dialogBrush
    }
    Dialog(onDismissRequest = onDismissRequest) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .imePadding()
                .shadow(
                    elevation = 24.dp,
                    shape = shape,
                    clip = false,
                    ambientColor = Color.Black.copy(alpha = if (glass.isDark) 0.5f else 0.25f),
                    spotColor = Color.Black.copy(alpha = if (glass.isDark) 0.5f else 0.25f),
                )
                .clip(shape)
                .background(fillBrush)
                .border(1.dp, glass.panelBorderStrong, shape)
        ) {
            CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
                Column(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(glass.headerBrush)
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TerminalPrompt()
                        Spacer(Modifier.width(6.dp))
                        Box(Modifier.weight(1f)) {
                            if (title != null) {
                                title()
                            } else {
                                Text(
                                    text = stringResourceSafeAppName(),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                        Spacer(Modifier.width(8.dp))
                        BlinkingCursor()
                    }
                    TerminalRule(color = glass.divider)
                    if (text != null) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 440.dp)
                                .padding(horizontal = 18.dp, vertical = 16.dp)
                        ) {
                            text()
                        }
                    }
                    TerminalRule(color = glass.divider)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (dismissButton != null) dismissButton()
                        confirmButton()
                    }
                }
            }
        }
    }
}

@Composable
private fun stringResourceSafeAppName(): String =
    androidx.compose.ui.res.stringResource(com.v2ray.ang.R.string.app_name)

/** Log-style message line: "> text". */
@Composable
fun TerminalLogLine(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        TerminalPrompt(Modifier.padding(end = 6.dp), color = MaterialTheme.colorScheme.primary)
        SelectionContainer(Modifier.weight(1f)) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = color,
            )
        }
    }
}
