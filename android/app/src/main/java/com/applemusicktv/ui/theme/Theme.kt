package com.applemusicktv.ui.theme

import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Typography
import androidx.tv.material3.darkColorScheme
import com.applemusicktv.R

val AppleRed    = Color(0xFFFA233B)
val DeepBlack   = Color(0xFF000000)
val SurfaceDark = Color(0xFF111111)
val OnSurface   = Color(0xFFE5E5E7)
val SubtleGray  = Color(0xFF8E8E93)

val SfPro = FontFamily(
    Font(R.font.sf_pro_text_regular, FontWeight.Normal),
    Font(R.font.sf_pro_text_medium, FontWeight.Medium),
    Font(R.font.sf_pro_text_semibold, FontWeight.SemiBold),
    Font(R.font.sf_pro_display_bold, FontWeight.Bold),
)

private val defaultTvTypo = Typography()
private val AppleTvTypography = Typography(
    displayLarge = defaultTvTypo.displayLarge.copy(fontFamily = SfPro),
    displayMedium = defaultTvTypo.displayMedium.copy(fontFamily = SfPro),
    displaySmall = defaultTvTypo.displaySmall.copy(fontFamily = SfPro),
    headlineLarge = defaultTvTypo.headlineLarge.copy(fontFamily = SfPro),
    headlineMedium = defaultTvTypo.headlineMedium.copy(fontFamily = SfPro),
    headlineSmall = defaultTvTypo.headlineSmall.copy(fontFamily = SfPro),
    titleLarge = defaultTvTypo.titleLarge.copy(fontFamily = SfPro),
    titleMedium = defaultTvTypo.titleMedium.copy(fontFamily = SfPro),
    titleSmall = defaultTvTypo.titleSmall.copy(fontFamily = SfPro),
    bodyLarge = defaultTvTypo.bodyLarge.copy(fontFamily = SfPro),
    bodyMedium = defaultTvTypo.bodyMedium.copy(fontFamily = SfPro),
    bodySmall = defaultTvTypo.bodySmall.copy(fontFamily = SfPro),
    labelLarge = defaultTvTypo.labelLarge.copy(fontFamily = SfPro),
    labelMedium = defaultTvTypo.labelMedium.copy(fontFamily = SfPro),
    labelSmall = defaultTvTypo.labelSmall.copy(fontFamily = SfPro),
)

@Composable
fun AppleMusicTVTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary          = AppleRed,
            onPrimary        = Color.White,
            primaryContainer = AppleRed.copy(alpha = 0.15f),
            secondary        = Color(0xFF1D1D1F),
            onSecondary      = OnSurface,
            background       = DeepBlack,
            surface          = SurfaceDark,
            onSurface        = OnSurface,
            onSurfaceVariant = SubtleGray,
            error            = Color(0xFFFF453A),
        ),
        typography = AppleTvTypography,
    ) {
        CompositionLocalProvider(LocalTextStyle provides TextStyle(fontFamily = SfPro)) {
            content()
        }
    }
}
