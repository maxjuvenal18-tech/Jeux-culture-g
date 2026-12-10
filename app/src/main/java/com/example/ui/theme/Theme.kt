package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class QuizExtendedColors(
    val goldAccent: Color,
    val goldContainer: Color,
    val onGoldContainer: Color,
    val correct: Color,
    val correctContainer: Color,
    val onCorrectContainer: Color,
    val wrong: Color,
    val wrongContainer: Color,
    val onWrongContainer: Color,
    val cardBorder: Color,
    val heroScrimTop: Color,
    val heroScrimBottom: Color
)

private val DarkExtendedColors = QuizExtendedColors(
    goldAccent = RadiantGold,
    goldContainer = RadiantGoldContainer,
    onGoldContainer = OnRadiantGoldContainer,
    correct = EmeraldCorrectDark,
    correctContainer = EmeraldCorrectContainerDark,
    onCorrectContainer = OnEmeraldCorrectDark,
    wrong = CrimsonWrongDark,
    wrongContainer = CrimsonWrongContainerDark,
    onWrongContainer = OnCrimsonWrongDark,
    cardBorder = MidnightOutline,
    heroScrimTop = MidnightBg.copy(alpha = 0.15f),
    heroScrimBottom = MidnightBg
)

private val LightExtendedColors = QuizExtendedColors(
    goldAccent = RichGoldLight,
    goldContainer = RichGoldLightContainer,
    onGoldContainer = OnRichGoldLightContainer,
    correct = EmeraldCorrectLight,
    correctContainer = EmeraldCorrectContainerLight,
    onCorrectContainer = OnEmeraldCorrectLight,
    wrong = CrimsonWrongLight,
    wrongContainer = CrimsonWrongContainerLight,
    onWrongContainer = OnCrimsonWrongLight,
    cardBorder = IceOutline,
    heroScrimTop = MidnightBg.copy(alpha = 0.25f),
    heroScrimBottom = IceBg
)

val LocalQuizColors = staticCompositionLocalOf { DarkExtendedColors }

private val CulturaDarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueContainer,
    onPrimaryContainer = OnElectricBlueContainer,
    secondary = RadiantGold,
    onSecondary = MidnightBg,
    secondaryContainer = RadiantGoldContainer,
    onSecondaryContainer = OnRadiantGoldContainer,
    tertiary = ElectricBlueBright,
    onTertiary = MidnightBg,
    background = MidnightBg,
    onBackground = LightIceText,
    surface = MidnightSurface,
    onSurface = LightIceText,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = MutedSlateText,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = MidnightCard,
    surfaceContainerHigh = MidnightSurfaceVariant,
    outline = MidnightOutline,
    error = CrimsonWrongDark,
    onError = Color.White
)

private val CulturaLightColorScheme = lightColorScheme(
    primary = ElectricBlueLight,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueLightContainer,
    onPrimaryContainer = OnElectricBlueLightContainer,
    secondary = RichGoldLight,
    onSecondary = Color.White,
    secondaryContainer = RichGoldLightContainer,
    onSecondaryContainer = OnRichGoldLightContainer,
    tertiary = ElectricBlue,
    onTertiary = Color.White,
    background = IceBg,
    onBackground = DeepInkText,
    surface = PureCardSurface,
    onSurface = DeepInkText,
    surfaceVariant = IceSurfaceVariant,
    onSurfaceVariant = SlateBodyText,
    surfaceContainerLow = PureCardSurface,
    surfaceContainer = PureCardSurface,
    surfaceContainerHigh = IceSurfaceVariant,
    outline = IceOutline,
    error = CrimsonWrongLight,
    onError = Color.White
)

val CulturaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

object CulturaTheme {
    val colors: QuizExtendedColors
        @Composable
        get() = LocalQuizColors.current
}

@Composable
fun CulturaQuizTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CulturaDarkColorScheme else CulturaLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalQuizColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = CulturaTypography,
            shapes = CulturaShapes,
            content = content
        )
    }
}
