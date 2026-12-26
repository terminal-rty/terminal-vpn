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

// Terminal Glass dark theme: near-black backdrop with muted green accents.
private val DarkColor = darkColorScheme(
    primary = Color(0xFF7BB392),
    onPrimary = Color(0xFF08140C),
    primaryContainer = Color(0xFF1D3325),
    onPrimaryContainer = Color(0xFFCDE5D4),
    inversePrimary = Color(0xFF4F8062),
    secondary = Color(0xFF719480),
    onSecondary = Color(0xFF08140C),
    secondaryContainer = Color(0xFF22362B),
    onSecondaryContainer = Color(0xFFD2E5D9),
    tertiary = Color(0xFF9CAE95),
    onTertiary = Color(0xFF0D150E),
    tertiaryContainer = Color(0xFF2C3A2B),
    onTertiaryContainer = Color(0xFFDDE9D8),
    background = Color.Transparent,
    onBackground = Color(0xFFE0E9E4),
    surface = Color(0xF20C130F),
    onSurface = Color(0xFFE0E9E4),
    surfaceVariant = Color(0x3326362D),
    onSurfaceVariant = Color(0xFF9AAFA1),
    surfaceTint = Color(0xFF7BB392),
    inverseSurface = Color(0xFFE0E9E4),
    inverseOnSurface = Color(0xFF07100A),
    error = Color(0xFFD6949D),
    onError = Color(0xFF2A0B0F),
    errorContainer = Color(0xFF45222A),
    onErrorContainer = Color(0xFFF4D7DB),
    outline = Color(0x597BB392),
    outlineVariant = Color(0x337BB392),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF17251D),
    surfaceDim = Color(0xFF060A07),
    surfaceContainerLowest = Color(0xFF060A07),
    surfaceContainerLow = Color(0xFF08100B),
    surfaceContainer = Color(0xFF0B1510),
    surfaceContainerHigh = Color(0xFF101C15),
    surfaceContainerHighest = Color(0xFF15241B),
)

// Terminal Glass light theme: soft off-white/green backdrop with muted green accents.
private val LightColor = lightColorScheme(
    primary = Color(0xFF3A6B4E),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD5E8D9),
    onPrimaryContainer = Color(0xFF14281B),
    inversePrimary = Color(0xFF9CC4A8),
    secondary = Color(0xFF547A61),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCE9DF),
    onSecondaryContainer = Color(0xFF1C2E22),
    tertiary = Color(0xFF5C7E60),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE0EBDF),
    onTertiaryContainer = Color(0xFF1A2B1D),
    background = Color.Transparent,
    onBackground = Color(0xFF17221C),
    surface = Color(0xF7FFFFFF),
    onSurface = Color(0xFF17221C),
    surfaceVariant = Color(0xCCE1EBE4),
    onSurfaceVariant = Color(0xFF4B6153),
    surfaceTint = Color(0xFF3A6B4E),
    inverseSurface = Color(0xFF17221C),
    inverseOnSurface = Color(0xFFF3F6F4),
    error = Color(0xFFAB535F),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF5DADA),
    onErrorContainer = Color(0xFF3E1212),
    outline = Color(0x66547A61),
    outlineVariant = Color(0x33547A61),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFDDE8DF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xF2FFFFFF),
    surfaceContainer = Color(0xE6FFFFFF),
    surfaceContainerHigh = Color(0xD9FFFFFF),
    surfaceContainerHighest = Color(0xCCFFFFFF),
)

// Semantic Colors (kept for existing call sites)
val colorPing = Color(0xFF7BB392)
val colorPingRed = Color(0xFFD6949D)
val colorConfigType = Color(0xFF8FB09A)

/** Terminal Glass surface tokens shared by the app shell and components. */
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
    windowBase = Color(0xFF060A07),
    backdropColors = listOf(Color(0xFF050805), Color(0xFF080D09), Color(0xFF0B120D)),
    panelBrush = Brush.verticalGradient(
        listOf(Color(0x26E3ECE6), Color(0x14E3ECE6), Color(0x0AE3ECE6))
    ),
    panelColor = Color(0xCC0B130E),
    panelBorder = Color(0x387BB392),
    panelBorderStrong = Color(0x597BB392),
    headerBrush = Brush.linearGradient(
        listOf(Color(0x267BB392), Color(0x14FFFFFF), Color(0x0F7BB392))
    ),
    dialogBrush = Brush.linearGradient(listOf(Color(0xF2111C15), Color(0xF2090F0B))),
    dialogColor = Color(0xF20E1611),
    inputColor = Color(0x1FE3ECE6),
    inputBorder = Color(0x387BB392),
    pillColor = Color(0x1FE3ECE6),
    pillBorder = Color(0x3D7BB392),
    toolbarColor = Color(0x1A070B08),
    divider = Color(0x267BB392),
    glowPrimary = Color(0x2E5E8F6E),
    glowSecondary = Color(0x265E8F6E),
    glowAccent = Color(0x1F4E7A5D),
)

private val LightGlassColors = GlassColors(
    isDark = false,
    windowBase = Color(0xFFF3F6F4),
    backdropColors = listOf(Color(0xFFF4F7F4), Color(0xFFEDF3EE), Color(0xFFF0F5F1)),
    panelBrush = Brush.verticalGradient(
        listOf(Color(0xB8FFFFFF), Color(0x8CFFFFFF), Color(0x66FFFFFF))
    ),
    panelColor = Color(0xCCFFFFFF),
    panelBorder = Color(0x4D547A61),
    panelBorderStrong = Color(0x66547A61),
    headerBrush = Brush.linearGradient(
        listOf(Color(0xE6FFFFFF), Color(0xB8FFFFFF), Color(0x99E3F0E7))
    ),
    dialogBrush = Brush.linearGradient(listOf(Color(0xFAFFFFFF), Color(0xF2EEF5EF))),
    dialogColor = Color(0xFAFFFFFF),
    inputColor = Color(0xCCFFFFFF),
    inputBorder = Color(0x4D547A61),
    pillColor = Color(0x99FFFFFF),
    pillBorder = Color(0x66547A61),
    toolbarColor = Color(0xCCFFFFFF),
    divider = Color(0x33547A61),
    glowPrimary = Color(0x335E9C7A),
    glowSecondary = Color(0x2E6E9C80),
    glowAccent = Color(0x26547A61),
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
        // Dynamic color is intentionally disabled: Terminal always uses its muted
        // green/black glass dark palette or muted green light palette.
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
            // Terminal Glass backdrop, even when it differs from the system DayNight mode.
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
