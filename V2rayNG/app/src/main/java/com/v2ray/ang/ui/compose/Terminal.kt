package com.v2ray.ang.ui.compose

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay

private val TerminalRuleText = "─".repeat(240)

/** Repeated ASCII box-drawing line used as a terminal border. */
@Composable
fun TerminalRule(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.outlineVariant,
) {
    Text(
        text = TerminalRuleText,
        modifier = modifier.fillMaxWidth(),
        color = color,
        style = MaterialTheme.typography.bodySmall.copy(
            fontSize = 10.sp,
            lineHeight = 11.sp,
            letterSpacing = 0.sp,
        ),
        maxLines = 1,
        softWrap = false,
        overflow = TextOverflow.Clip,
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
    val cursorWidth = with(LocalDensity.current) { 8.sp.toDp() }
    val cursorHeight = with(LocalDensity.current) { 14.sp.toDp() }
    Box(
        modifier = modifier
            .size(width = cursorWidth, height = cursorHeight)
            .drawBehind {
                // State is read in the draw phase so a blink only redraws this tiny node.
                if (visible.value) drawRect(color)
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
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        maxLines = 1,
    )
}

/** Square terminal checkbox/toggle label: [x] or [ ]. */
@Composable
fun TerminalToggleLabel(
    checked: Boolean,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val color = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        checked -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Text(
        text = if (checked) "[x]" else "[ ]",
        modifier = modifier,
        color = color,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        maxLines = 1,
    )
}

/**
 * Sharp-cornered terminal dialog with an ASCII-like frame, a "> " header prompt and a horizontal
 * rule above the action buttons.
 */
@Composable
fun TerminalAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.background,
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .imePadding(),
            shape = TerminalShapes.extraLarge,
            color = containerColor,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            tonalElevation = 0.dp,
            shadowElevation = 0.dp,
        ) {
            Column(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                        .padding(horizontal = 14.dp, vertical = 10.dp),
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
                            )
                        }
                    }
                    BlinkingCursor()
                }
                TerminalRule()
                if (text != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 440.dp)
                            .padding(horizontal = 14.dp, vertical = 12.dp)
                    ) {
                        text()
                    }
                }
                TerminalRule()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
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

/** Square terminal toggle rendered as [ ON  ] / [ OFF ]. */
@Composable
fun TerminalSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Text(
        text = if (checked) "[ ON  ]" else "[ OFF ]",
        modifier = modifier
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange
            )
            .padding(horizontal = 6.dp, vertical = 8.dp),
        color = when {
            !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            checked -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.onSurfaceVariant
        },
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        maxLines = 1,
    )
}
