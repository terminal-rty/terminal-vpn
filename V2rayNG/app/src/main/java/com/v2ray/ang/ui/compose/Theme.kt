package com.v2ray.ang.ui.compose

import android.app.Activity
import android.graphics.drawable.ColorDrawable
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.v2ray.ang.AppConfig
import com.v2ray.ang.R
import com.v2ray.ang.handler.MmkvManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Shared monospace font with Persian glyph coverage (Vazir Code). */
val TerminalFontFamily = FontFamily(
    Font(R.font.vazir_code_hack, weight = FontWeight.Normal),
    Font(R.font.vazir_code_hack, weight = FontWeight.Medium),
    Font(R.font.vazir_code_hack, weight = FontWeight.SemiBold),
    Font(R.font.vazir_code_hack, weight = FontWeight.Bold),
)

private val DefaultTypography = Typography()

private fun terminalStyle(style: androidx.compose.ui.text.TextStyle) = style.copy(
    fontFamily = TerminalFontFamily,
    letterSpacing = 0.sp,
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

private val SharpShape = RoundedCornerShape(0.dp)

val TerminalShapes = Shapes(
    extraSmall = SharpShape,
    small = SharpShape,
    medium = SharpShape,
    large = SharpShape,
    extraLarge = SharpShape,
)

// Terminal light theme: white background, dark green text.
private val LightColor = lightColorScheme(
    primary = Color(0xFF007A2E),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6F5E0),
    onPrimaryContainer = Color(0xFF003314),
    inversePrimary = Color(0xFF7DFFAE),
    secondary = Color(0xFF008A3A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDF7E6),
    onSecondaryContainer = Color(0xFF003318),
    tertiary = Color(0xFF007A55),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD2F3E8),
    onTertiaryContainer = Color(0xFF00281A),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF006622),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF006622),
    surfaceVariant = Color(0xFFEAF6EE),
    onSurfaceVariant = Color(0xFF1E6B3B),
    surfaceTint = Color(0xFF008A3A),
    inverseSurface = Color(0xFF006622),
    inverseOnSurface = Color(0xFFFFFFFF),
    error = Color(0xFFB00020),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    outline = Color(0xFF2F8F55),
    outlineVariant = Color(0xFFA9D8BA),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFE6F4EA),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF7FCF8),
    surfaceContainer = Color(0xFFF2FAF4),
    surfaceContainerHigh = Color(0xFFECF7F0),
    surfaceContainerHighest = Color(0xFFE4F3EA),
)

// Terminal dark theme: black background, bright green text.
private val DarkColor = darkColorScheme(
    primary = Color(0xFF33FF66),
    onPrimary = Color(0xFF000000),
    primaryContainer = Color(0xFF0E3B1E),
    onPrimaryContainer = Color(0xFFB8FFD0),
    inversePrimary = Color(0xFF006622),
    secondary = Color(0xFF66FF99),
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF123822),
    onSecondaryContainer = Color(0xFFB8FFD0),
    tertiary = Color(0xFF66FFCC),
    onTertiary = Color(0xFF000000),
    tertiaryContainer = Color(0xFF0C3B2E),
    onTertiaryContainer = Color(0xFFB8FFE8),
    background = Color(0xFF000000),
    onBackground = Color(0xFF33FF66),
    surface = Color(0xFF000000),
    onSurface = Color(0xFF33FF66),
    surfaceVariant = Color(0xFF06180C),
    onSurfaceVariant = Color(0xFF7FE39A),
    surfaceTint = Color(0xFF33FF66),
    inverseSurface = Color(0xFF33FF66),
    inverseOnSurface = Color(0xFF000000),
    error = Color(0xFFFF5555),
    onError = Color(0xFF000000),
    errorContainer = Color(0xFF4A0F0F),
    onErrorContainer = Color(0xFFFFB3B3),
    outline = Color(0xFF2E9E4F),
    outlineVariant = Color(0xFF1B5C32),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF0A2413),
    surfaceDim = Color(0xFF000000),
    surfaceContainerLowest = Color(0xFF000000),
    surfaceContainerLow = Color(0xFF030A05),
    surfaceContainer = Color(0xFF06120A),
    surfaceContainerHigh = Color(0xFF08180D),
    surfaceContainerHighest = Color(0xFF0C2012),
)

// Semantic Colors (kept for existing call sites)
val colorPing = Color(0xFF00A040)
val colorPingRed = Color(0xFFCC2244)
val colorConfigType = Color(0xFF00994D)
val colorFabActive = Color(0xFF007A2E)
val colorFabInactiveLight = Color(0xFF4D8F68)
val colorFabInactiveDark = Color(0xFF1B5C32)
val dividerColorLight = Color(0xFFA9D8BA)
val dividerColorDark = Color(0xFF1B5C32)

// Toast Colors
val toastNormalBgLight = Color(0xFF000000)
val toastNormalBgDark = Color(0xFF000000)
val toastSuccessBg = Color(0xFF000000)
val toastErrorBg = Color(0xFF000000)
val toastInfoBg = Color(0xFF000000)
val toastIconCircleBg = Color(0x00000000)
val toastTextColor = Color(0xFF33FF66)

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
        // Dynamic color is intentionally disabled: Terminal always uses its green/black or
        // green/white terminal palette.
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
    val snackbarController = rememberAppSnackbarController()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            // Keep the platform window behind Compose and dialogs matched to the in-app theme,
            // even when it differs from the system DayNight mode.
            window.setBackgroundDrawable(
                ColorDrawable(if (darkTheme) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            )
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalAppSnackbar provides snackbarController
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = TerminalTypography,
            shapes = TerminalShapes
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorScheme.background)
            ) {
                AppSnackbarBridge(controller = snackbarController)
                content()
                AppSnackbarHost(hostState = snackbarController.hostState)
            }
        }
    }
}
