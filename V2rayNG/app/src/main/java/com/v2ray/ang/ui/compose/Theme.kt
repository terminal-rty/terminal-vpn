package com.v2ray.ang.ui.compose

import android.app.Activity
import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.v2ray.ang.AppConfig
import com.v2ray.ang.R
import com.v2ray.ang.handler.MmkvManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Shared UI font with Persian glyph coverage (Vazirmatn). */
val TerminalFontFamily = FontFamily(
    Font(R.font.vazirmatn_regular, weight = FontWeight.Normal),
    Font(R.font.vazirmatn_medium, weight = FontWeight.Medium),
    Font(R.font.vazirmatn_semibold, weight = FontWeight.SemiBold),
    Font(R.font.vazirmatn_semibold, weight = FontWeight.Bold),
)

/** Monospace font for terminal prompts, status lines and brand accents (Vazir Code). */
val TerminalMonoFontFamily = FontFamily(
    Font(R.font.vazir_code_hack, weight = FontWeight.Normal),
    Font(R.font.vazir_code_hack, weight = FontWeight.Medium),
    Font(R.font.vazir_code_hack, weight = FontWeight.SemiBold),
    Font(R.font.vazir_code_hack, weight = FontWeight.Bold),
)

private val DefaultTypography = Typography()

private fun terminalStyle(style: androidx.compose.ui.text.TextStyle) = style.copy(
    fontFamily = TerminalFontFamily,
)

val TerminalTypography = Typography(
    displayLarge = terminalStyle(DefaultTypography.displayLarge),
    displayMedium = terminalStyle(DefaultTypography.displayMedium),
    displaySmall = terminalStyle(DefaultTypography.displaySmall),
    headlineLarge = terminalStyle(DefaultTypography.headlineLarge),
    headlineMedium = terminalStyle(DefaultTypography.headlineMedium),
    headlineSmall = terminalStyle(DefaultTypography.headlineSmall),
    titleLarge = terminalStyle(DefaultTypography.titleLarge),
    titleMedium = terminalStyle(DefaultTypography.titleMedium),
    titleSmall = terminalStyle(DefaultTypography.titleSmall),
    bodyLarge = terminalStyle(DefaultTypography.bodyLarge),
    bodyMedium = terminalStyle(DefaultTypography.bodyMedium),
    bodySmall = terminalStyle(DefaultTypography.bodySmall),
    labelLarge = terminalStyle(DefaultTypography.labelLarge),
    labelMedium = terminalStyle(DefaultTypography.labelMedium),
    labelSmall = terminalStyle(DefaultTypography.labelSmall),
)

val TerminalShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

// Liquid Glass dark theme: deep blue/violet backdrop with mint/cyan accents.
private val DarkColor = darkColorScheme(
    primary = Color(0xFF63E6BE),
    onPrimary = Color(0xFF041A16),
    primaryContainer = Color(0xFF173B36),
    onPrimaryContainer = Color(0xFFC8FFF1),
    inversePrimary = Color(0xFF0B8F7A),
    secondary = Color(0xFF6CB8FF),
    onSecondary = Color(0xFF051A2E),
    secondaryContainer = Color(0xFF17344D),
    onSecondaryContainer = Color(0xFFD6EEFF),
    tertiary = Color(0xFFA78BFF),
    onTertiary = Color(0xFF100A24),
    tertiaryContainer = Color(0xFF29224D),
    onTertiaryContainer = Color(0xFFE8E0FF),
    background = Color.Transparent,
    onBackground = Color(0xFFF2F8FF),
    surface = Color(0xF20F1B2D),
    onSurface = Color(0xFFF2F8FF),
    surfaceVariant = Color(0x332B4050),
    onSurfaceVariant = Color(0xFF9DB4CA),
    surfaceTint = Color(0xFF63E6BE),
    inverseSurface = Color(0xFFE6F4FF),
    inverseOnSurface = Color(0xFF0A1220),
    error = Color(0xFFFF7A8A),
    onError = Color(0xFF2B070C),
    errorContainer = Color(0xFF4A1B24),
    onErrorContainer = Color(0xFFFFD9DF),
    outline = Color(0x59C7E8FF),
    outlineVariant = Color(0x2EC7E8FF),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF14253D),
    surfaceDim = Color(0xFF070E1A),
    surfaceContainerLowest = Color(0xFF0A1220),
    surfaceContainerLow = Color(0xE60C182A),
    surfaceContainer = Color(0xE6102036),
    surfaceContainerHigh = Color(0xE6142540),
    surfaceContainerHighest = Color(0xE6192E4C),
)

// Liquid Glass light theme: cool white/blue backdrop with teal/blue accents.
private val LightColor = lightColorScheme(
    primary = Color(0xFF0B8F7A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFC8F5EA),
    onPrimaryContainer = Color(0xFF043B32),
    inversePrimary = Color(0xFF63E6BE),
    secondary = Color(0xFF3B82F6),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD9E8FF),
    onSecondaryContainer = Color(0xFF0F2B55),
    tertiary = Color(0xFF7C5CE6),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE9E2FF),
    onTertiaryContainer = Color(0xFF24165A),
    background = Color.Transparent,
    onBackground = Color(0xFF10263A),
    surface = Color(0xF7FFFFFF),
    onSurface = Color(0xFF10263A),
    surfaceVariant = Color(0xCCE4F0FA),
    onSurfaceVariant = Color(0xFF46657E),
    surfaceTint = Color(0xFF0B8F7A),
    inverseSurface = Color(0xFF10263A),
    inverseOnSurface = Color(0xFFF6FAFF),
    error = Color(0xFFC93A52),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFE0E5),
    onErrorContainer = Color(0xFF4A0B18),
    outline = Color(0x66347EA6),
    outlineVariant = Color(0x33347EA6),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFDDE9F5),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xF2FFFFFF),
    surfaceContainer = Color(0xE6FFFFFF),
    surfaceContainerHigh = Color(0xD9FFFFFF),
    surfaceContainerHighest = Color(0xCCFFFFFF),
)

// Semantic Colors (kept for existing call sites)
val colorPing = Color(0xFF2DBA95)
val colorPingRed = Color(0xFFD94A63)
val colorConfigType = Color(0xFF3D9BE9)

/** Liquid Glass surface tokens shared by the app shell and components. */
data class GlassColors(
    val isDark: Boolean,
    val windowBase: Color,
    val backdropColors: List<Color>,
    val panelBrush: Brush,
    val panelColor: Color,
    val panelBorder: Color,
    val panelBorderStrong: Color,
    val headerBrush: Brush,
    val dialogBrush: Brush,
    val dialogColor: Color,
    val inputColor: Color,
    val inputBorder: Color,
    val pillColor: Color,
    val pillBorder: Color,
    val toolbarColor: Color,
    val divider: Color,
    val glowPrimary: Color,
    val glowSecondary: Color,
    val glowAccent: Color,
)

private val DarkGlassColors = GlassColors(
    isDark = true,
    windowBase = Color(0xFF0A1220),
    backdropColors = listOf(Color(0xFF0A1220), Color(0xFF0E1C30), Color(0xFF161B3D)),
    panelBrush = Brush.verticalGradient(
        listOf(Color(0x4DFFFFFF), Color(0x26FFFFFF), Color(0x14FFFFFF))
    ),
    panelColor = Color(0xCC102036),
    panelBorder = Color(0x38C7E8FF),
    panelBorderStrong = Color(0x59C7E8FF),
    headerBrush = Brush.linearGradient(
        listOf(Color(0x33BDEBFF), Color(0x1AFFFFFF), Color(0x1463E6BE))
    ),
    dialogBrush = Brush.linearGradient(listOf(Color(0xF2162944), Color(0xF20B1626))),
    dialogColor = Color(0xF2102038),
    inputColor = Color(0x1FFFFFFF),
    inputBorder = Color(0x38C7E8FF),
    pillColor = Color(0x24FFFFFF),
    pillBorder = Color(0x45FFFFFF),
    toolbarColor = Color(0x26101D31),
    divider = Color(0x2EC7E8FF),
    glowPrimary = Color(0x665CE1C0),
    glowSecondary = Color(0x665A9BFF),
    glowAccent = Color(0x55A78BFF),
)

private val LightGlassColors = GlassColors(
    isDark = false,
    windowBase = Color(0xFFF6FAFF),
    backdropColors = listOf(Color(0xFFF6FAFF), Color(0xFFECF4FC), Color(0xFFF2F6FF)),
    panelBrush = Brush.verticalGradient(
        listOf(Color(0xB8FFFFFF), Color(0x8CFFFFFF), Color(0x66FFFFFF))
    ),
    panelColor = Color(0xCCFFFFFF),
    panelBorder = Color(0x4D347EA6),
    panelBorderStrong = Color(0x66347EA6),
    headerBrush = Brush.linearGradient(
        listOf(Color(0xE6FFFFFF), Color(0xB8FFFFFF), Color(0x99E3F7F2))
    ),
    dialogBrush = Brush.linearGradient(listOf(Color(0xFAFFFFFF), Color(0xF2ECF6FC))),
    dialogColor = Color(0xFAFFFFFF),
    inputColor = Color(0xCCFFFFFF),
    inputBorder = Color(0x4D347EA6),
    pillColor = Color(0x99FFFFFF),
    pillBorder = Color(0x66347EA6),
    toolbarColor = Color(0xCCFFFFFF),
    divider = Color(0x33347EA6),
    glowPrimary = Color(0x5552D6B1),
    glowSecondary = Color(0x5563A8FF),
    glowAccent = Color(0x44A78BFF),
)

val LocalGlassColors = compositionLocalOf { DarkGlassColors }

/** Layered glass gradient background with soft radial glow accents. */
@Composable
fun GlassBackdrop(modifier: Modifier = Modifier) {
    val glass = LocalGlassColors.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                val width = size.width
                val height = size.height
                val minDimension = minOf(width, height).coerceAtLeast(1f)
                drawRect(
                    brush = Brush.linearGradient(
                        colors = glass.backdropColors,
                        start = Offset(0f, 0f),
                        end = Offset(width, height),
                    )
                )
                drawGlow(glass.glowPrimary, Offset(width * 0.05f, height * 0.02f), minDimension * 0.88f)
                drawGlow(glass.glowSecondary, Offset(width * 0.98f, height * 0.18f), minDimension * 0.82f)
                drawGlow(glass.glowAccent, Offset(width * 0.08f, height * 0.98f), minDimension * 0.92f)
            }
    )
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawGlow(
    color: Color,
    center: Offset,
    radius: Float,
) {
    if (radius <= 0f) return
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(color, Color.Transparent),
            center = center,
            radius = radius,
        ),
        radius = radius,
        center = center,
    )
}

/**
 * Rounded translucent panel with a luminous border and optional soft shadow.
 * Fill priority: [brush] > [color] (when specified) > theme glass panel gradient.
 */
@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(18.dp),
    brush: Brush? = null,
    color: Color = Color.Unspecified,
    borderColor: Color? = null,
    borderWidth: Dp = 1.dp,
    shadowElevation: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    val glass = LocalGlassColors.current
    var panelModifier = modifier
    if (shadowElevation > 0.dp) {
        panelModifier = panelModifier.shadow(
            elevation = shadowElevation,
            shape = shape,
            clip = false,
            ambientColor = Color.Black.copy(alpha = if (glass.isDark) 0.35f else 0.18f),
            spotColor = Color.Black.copy(alpha = if (glass.isDark) 0.35f else 0.18f),
        )
    }
    panelModifier = panelModifier.clip(shape)
    panelModifier = when {
        brush != null -> panelModifier.background(brush)
        color != Color.Unspecified -> panelModifier.background(color)
        else -> panelModifier
            .background(glass.panelColor)
            .background(glass.panelBrush)
    }
    if (borderWidth > 0.dp) {
        panelModifier = panelModifier.border(
            width = borderWidth,
            color = borderColor ?: glass.panelBorder,
            shape = shape,
        )
    }
    Box(modifier = panelModifier) {
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
            content()
        }
    }
}

object ThemeManager {
    private val _themeMode = MutableStateFlow(
        MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "2") ?: "2"
    )
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _dynamicColorEnabled = MutableStateFlow(false)
    val dynamicColorEnabled: StateFlow<Boolean> = _dynamicColorEnabled.asStateFlow()

    fun setThemeMode(mode: String) {
        MmkvManager.encodeSettings(AppConfig.PREF_UI_MODE_NIGHT, mode)
        _themeMode.value = mode
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        // Dynamic color is intentionally disabled: Terminal always uses its Liquid Glass
        // dark or light palette.
        _dynamicColorEnabled.value = false
    }

    fun refresh() {
        _themeMode.value =
            MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "2") ?: "2"
        _dynamicColorEnabled.value = false
    }
}

@Composable
fun resolveDarkTheme(): Boolean {
    val mode by ThemeManager.themeMode.collectAsStateWithLifecycle()
    return when (mode) {
        "1" -> false
        "2" -> true
        else -> isSystemInDarkTheme()
    }
}

val LocalDarkTheme = compositionLocalOf { true }

@Composable
fun AppTheme(
    darkTheme: Boolean = resolveDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColor else LightColor
    val glass = if (darkTheme) DarkGlassColors else LightGlassColors
    val snackbarController = rememberAppSnackbarController()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            // Keep the platform window behind Compose and dialogs matched to the in-app
            // Liquid Glass backdrop, even when it differs from the system DayNight mode.
            window.setBackgroundDrawable(
                ColorDrawable(glass.windowBase.toArgb())
            )
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalGlassColors provides glass,
        LocalAppSnackbar provides snackbarController,
        LocalContentColor provides colorScheme.onBackground
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = TerminalTypography,
            shapes = TerminalShapes
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                GlassBackdrop(Modifier.fillMaxSize())
                AppSnackbarBridge(controller = snackbarController)
                content()
                AppSnackbarHost(hostState = snackbarController.hostState)
            }
        }
    }
}
