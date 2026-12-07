package com.heptdi.camerax.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val ExpressiveDarkColorScheme = darkColorScheme(
    primary = ExpPrimary,
    onPrimary = ExpOnPrimary,
    primaryContainer = ExpPrimaryContainer,
    onPrimaryContainer = ExpOnPrimaryContainer,
    secondary = ExpSecondary,
    onSecondary = ExpOnSecondary,
    secondaryContainer = ExpSecondaryContainer,
    onSecondaryContainer = ExpOnSecondaryContainer,
    tertiary = ExpTertiary,
    onTertiary = ExpOnTertiary,
    tertiaryContainer = ExpTertiaryContainer,
    onTertiaryContainer = ExpOnTertiaryContainer,
    error = ExpError,
    onError = ExpOnError,
    errorContainer = ExpErrorContainer,
    onErrorContainer = ExpOnErrorContainer,
    background = ExpBackground,
    onBackground = ExpOnBackground,
    surface = ExpSurface,
    onSurface = ExpOnSurface,
    // Eski yarı saydam kontrol rengi korunuyor (kamera kontrolleri için)
    surfaceVariant = CameraControlBg,
    onSurfaceVariant = ExpOnSurfaceVariant,
    surfaceContainerLowest = ExpSurfaceContainerLowest,
    surfaceContainerLow = ExpSurfaceContainerLow,
    surfaceContainer = ExpSurfaceContainer,
    surfaceContainerHigh = ExpSurfaceContainerHigh,
    surfaceContainerHighest = ExpSurfaceContainerHighest,
    outline = ExpOutline,
    outlineVariant = ExpOutlineVariant
)

private val ExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(40.dp)
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CameraXTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialExpressiveTheme(
        colorScheme = ExpressiveDarkColorScheme,
        motionScheme = MotionScheme.expressive(),
        shapes = ExpressiveShapes,
        typography = Typography,
        content = content
    )
}
