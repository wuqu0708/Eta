package io.github.mangi.eta.ui.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import io.github.mangi.eta.data.model.AppearanceAccentColor
import io.github.mangi.eta.data.model.AppearanceSettings
import io.github.mangi.eta.data.model.AppearanceThemeMode
import io.github.mangi.eta.data.model.DEFAULT_APPEARANCE_DENSITY_SCALE
import io.github.mangi.eta.data.model.normalizeAppearanceDensityScale
import io.github.mangi.eta.ui.m3.LocalSquircleEnabled
import io.github.mangi.eta.ui.m3.MiuixTheme
import io.github.mangi.eta.ui.m3.isRuntimeShaderSupported

/**
 * 应用主题（二改，纯 Material 3）。
 *
 * 原实现基于 miuix 的 ThemeController / Monet 动态取色 / RuntimeShader 超椭圆，
 * 现已全部换成 Material 3：用强调色种子手工构造 [ColorScheme]，不依赖任何 miuix 主题机。
 *
 * 视觉目标对齐 PiliPlus：M3 配色阶梯 + 规整圆角 + 无阴影无模糊。
 */
@Composable
fun AgentAppTheme(
    appearance: AppearanceSettings,
    provideGlassHost: Boolean = false,
    applyDensityScale: Boolean = true,
    onResolvedDarkModeChange: (Boolean) -> Unit = {},
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val isDark = when (appearance.themeMode) {
        AppearanceThemeMode.SYSTEM -> systemDark
        AppearanceThemeMode.LIGHT -> false
        AppearanceThemeMode.DARK -> true
    }

    var lastNotifiedDarkMode by remember { mutableStateOf<Boolean?>(null) }
    SideEffect {
        if (lastNotifiedDarkMode != isDark) {
            lastNotifiedDarkMode = isDark
            onResolvedDarkModeChange(isDark)
        }
    }

    val seed = remember(appearance.accentColor) { appearance.accentColor.seedColor() }
    val scheme = remember(seed, isDark, appearance.pureBlackEnabled) {
        buildM3Scheme(seed, isDark, appearance.pureBlackEnabled)
    }

    val baseDensity = LocalDensity.current
    val effectiveScale = if (applyDensityScale) {
        normalizeAppearanceDensityScale(appearance.densityScale)
    } else {
        DEFAULT_APPEARANCE_DENSITY_SCALE
    }
    val appDensity = remember(baseDensity, effectiveScale) {
        if (effectiveScale == DEFAULT_APPEARANCE_DENSITY_SCALE) {
            baseDensity
        } else {
            Density(
                density = baseDensity.density * effectiveScale,
                fontScale = baseDensity.fontScale,
            )
        }
    }

    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(
            LocalAppearanceSettings provides appearance,
            LocalResolvedDarkMode provides isDark,
            LocalPlatformDensity provides baseDensity,
            LocalDensity provides appDensity,
            // 扁平版不再使用超椭圆。
            LocalSquircleEnabled provides false,
        ) {
            content()
        }
    }
}

/**
 * 由种子色构造 M3 配色。
 *
 * 不引入 material-color-utilities，用固定明度阶梯近似 Material You 的 tonal palette：
 * 浅色主题用低明度 primary + 高明度 container，深色主题反过来。
 */
private fun buildM3Scheme(seed: Color, isDark: Boolean, pureBlack: Boolean): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    val surfaceBg = if (isDark) {
        if (pureBlack) Color.Black else Color(0xFF121212)
    } else {
        Color(0xFFFDFDFD)
    }
    val surfaceContainer = if (isDark) Color(0xFF1E1F22) else Color(0xFFF4F4F6)
    val surfaceContainerHigh = if (isDark) Color(0xFF26272B) else Color(0xFFEDEDEF)
    val surfaceContainerHighest = if (isDark) Color(0xFF2E2F33) else Color(0xFFE5E5E8)
    val surfaceContainerLow = if (isDark) Color(0xFF18191C) else Color(0xFFFAFAFB)

    val primary = if (isDark) seed.lighten(0.25f) else seed.darken(0.1f)
    val onPrimary = if (isDark) Color(0xFF0D0D0D) else Color.White
    val primaryContainer = if (isDark) seed.darken(0.45f) else seed.lighten(0.72f)
    val onPrimaryContainer = if (isDark) seed.lighten(0.6f) else seed.darken(0.5f)

    val onSurface = if (isDark) Color(0xFFF2F2F2) else Color(0xFF1A1A1A)
    val onSurfaceVariant = if (isDark) Color(0xFF9A9AA6) else Color(0xFF6E6E80)
    val outline = if (isDark) Color(0xFF4A4A52) else Color(0xFFC4C4CC)
    val outlineVariant = if (isDark) Color(0xFF33333A) else Color(0xFFE0E0E5)

    return base.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        secondary = primary,
        onSecondary = onPrimary,
        tertiary = seed,
        background = surfaceBg,
        onBackground = onSurface,
        surface = surfaceBg,
        onSurface = onSurface,
        surfaceVariant = surfaceContainer,
        onSurfaceVariant = onSurfaceVariant,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainerHigh,
        surfaceContainerHighest = surfaceContainerHighest,
        surfaceContainerLow = surfaceContainerLow,
        outline = outline,
        outlineVariant = outlineVariant,
    )
}

private fun Color.darken(factor: Float): Color = Color(
    red = (red * (1f - factor)).coerceIn(0f, 1f),
    green = (green * (1f - factor)).coerceIn(0f, 1f),
    blue = (blue * (1f - factor)).coerceIn(0f, 1f),
    alpha = alpha,
)

private fun Color.lighten(factor: Float): Color = Color(
    red = (red + (1f - red) * factor).coerceIn(0f, 1f),
    green = (green + (1f - green) * factor).coerceIn(0f, 1f),
    blue = (blue + (1f - blue) * factor).coerceIn(0f, 1f),
    alpha = alpha,
)

/**
 * 强调色种子（二改）：色值与 PiliPlus `colorThemeTypes` 逐项对齐。
 */
private fun AppearanceAccentColor.seedColor(): Color = when (this) {
    AppearanceAccentColor.SYSTEM -> Color(0xFF5CB67B)
    AppearanceAccentColor.DEFAULT_GREEN -> Color(0xFF5CB67B)
    AppearanceAccentColor.PINK_ROSE -> Color(0xFFFF7299)
    AppearanceAccentColor.RED -> Color(0xFFF44336)
    AppearanceAccentColor.ORANGE -> Color(0xFFFF9800)
    AppearanceAccentColor.AMBER -> Color(0xFFFFC107)
    AppearanceAccentColor.YELLOW -> Color(0xFFFFEB3B)
    AppearanceAccentColor.LIME -> Color(0xFFCDDC39)
    AppearanceAccentColor.LIGHT_GREEN -> Color(0xFF8BC34A)
    AppearanceAccentColor.GREEN -> Color(0xFF4CAF50)
    AppearanceAccentColor.TEAL -> Color(0xFF009688)
    AppearanceAccentColor.CYAN -> Color(0xFF00BCD4)
    AppearanceAccentColor.LIGHT_BLUE -> Color(0xFF03A9F4)
    AppearanceAccentColor.BLUE -> Color(0xFF2196F3)
    AppearanceAccentColor.INDIGO -> Color(0xFF3F51B5)
    AppearanceAccentColor.PURPLE -> Color(0xFF9C27B0)
    AppearanceAccentColor.DEEP_PURPLE -> Color(0xFF673AB7)
    AppearanceAccentColor.BLUE_GREY -> Color(0xFF607D8B)
    AppearanceAccentColor.BROWN -> Color(0xFF795548)
    AppearanceAccentColor.GREY -> Color(0xFF9E9E9E)
}