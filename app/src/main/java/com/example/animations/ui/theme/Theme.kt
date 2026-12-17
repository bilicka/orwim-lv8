package com.example.animations.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Indigo40,
    onPrimary = Color.White,
    primaryContainer = Indigo90,
    onPrimaryContainer = Indigo10,
    background = Neutral99,
    onBackground = Neutral10,
    surface = Neutral99,
    onSurface = Neutral10,
    surfaceVariant = NeutralVariant90,
    onSurfaceVariant = NeutralVariant30
)

private val DarkColorScheme = darkColorScheme(
    primary = Indigo80,
    onPrimary = Indigo20,
    primaryContainer = Indigo30,
    onPrimaryContainer = Indigo90,
    background = Neutral6,
    onBackground = Neutral90,
    surface = Neutral6,
    onSurface = Neutral90,
    surfaceVariant = NeutralVariant25,
    onSurfaceVariant = NeutralVariant80
)

@Immutable
data class TaskColors(
    val summaryHeaderBackground: Color,
    val taskBackground: Color,
    val completedTaskBackground: Color,
    val completedLabel: Color
)

private val LightTaskColors = TaskColors(
    summaryHeaderBackground = SummaryHeaderLight,
    taskBackground = TaskPendingLight,
    completedTaskBackground = TaskCompletedLight,
    completedLabel = CompletedLabelLight
)

private val DarkTaskColors = TaskColors(
    summaryHeaderBackground = SummaryHeaderDark,
    taskBackground = TaskPendingDark,
    completedTaskBackground = TaskCompletedDark,
    completedLabel = CompletedLabelDark
)

private val LocalTaskColors = staticCompositionLocalOf { LightTaskColors }

val MaterialTheme.taskColors: TaskColors
    @Composable
    @ReadOnlyComposable
    get() = LocalTaskColors.current

@Composable
fun AnimationsTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalTaskColors provides if (darkTheme) DarkTaskColors else LightTaskColors
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
