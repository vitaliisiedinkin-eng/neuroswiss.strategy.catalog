package neuroswiss.strategy.catalog.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorError = Color(0xFFB3261E)

private val DarkColorScheme = darkColorScheme(
    primary = SVQEFAccent,
    onPrimary = SVQEFOnPrimary,
    secondary = SVQEFPrimary,
    background = SVQEFDarkBackground,
    onBackground = SVQEFOnPrimary,
    surface = SVQEFDarkSurface,
    onSurface = SVQEFOnPrimary,
    onSurfaceVariant = SVQEFBorder,
    outline = SVQEFMuted,
    tertiary = SVQEFWarning,
)

private val LightColorScheme = lightColorScheme(
    primary = SVQEFPrimary,
    onPrimary = SVQEFOnPrimary,
    secondary = SVQEFAccent,
    onSecondary = SVQEFOnPrimary,
    background = SVQEFBackground,
    onBackground = SVQEFOnSurface,
    surface = SVQEFSurface,
    onSurface = SVQEFOnSurface,
    onSurfaceVariant = SVQEFMuted,
    outline = SVQEFBorder,
    tertiary = SVQEFWarning,
    primaryContainer = SVQEFChipBackground,
    onPrimaryContainer = SVQEFChipContent,
    error = ColorError,
)

@Composable
fun ServiceSkeletonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
