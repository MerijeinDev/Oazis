package tm.oazis.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val OazisDarkColors = darkColorScheme(
    primary = OazisColors.NeonCyan,
    onPrimary = OazisColors.BackgroundBottom,
    secondary = OazisColors.NeonMint,
    onSecondary = OazisColors.BackgroundBottom,
    tertiary = OazisColors.NeonAmber,
    background = OazisColors.BackgroundBottom,
    onBackground = OazisColors.TextPrimary,
    surface = OazisColors.Surface,
    onSurface = OazisColors.TextPrimary,
    surfaceVariant = OazisColors.SurfaceElevated,
    onSurfaceVariant = OazisColors.TextSecondary,
    outline = OazisColors.CardOutline,
    error = OazisColors.NeonRed,
    onError = OazisColors.TextPrimary,
)

@Composable
fun OazisTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = OazisDarkColors,
        typography = OazisTypography,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(OazisColors.BackgroundTop, OazisColors.BackgroundBottom),
                    ),
                ),
        ) {
            content()
        }
    }
}
