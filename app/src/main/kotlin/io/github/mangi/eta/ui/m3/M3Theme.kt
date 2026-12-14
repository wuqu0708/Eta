package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * miuix 主题体系的 Material 3 替代（二改）。
 *
 * 原项目 249 处 `MiuixTheme.textStyles.xxx`、98 处 `MiuixTheme.colorScheme.xxx`。
 * 这里提供**同名同结构**的 [MiuixTheme] 对象，内部全部映射到 Material 3：
 *
 * - `textStyles`  → [Typography] 的字号/字重阶梯（保持原有名字，避免改调用点）
 * - `colorScheme` → M3 [androidx.compose.material3.ColorScheme] 同名字段
 *
 * 这样把 import 从 `top.yukonga.miuix.kmp.theme.MiuixTheme` 换成
 * `io.github.mangi.eta.ui.m3.MiuixTheme` 即可，**调用点一行都不用动**。
 */
internal object MiuixTheme {

    /** 文字阶梯：名字与 miuix 对齐，取值改成 Material 3 的语义字号。 */
    val textStyles: MiuixTextStyles
        @Composable @ReadOnlyComposable
        get() = MiuixTextStyles

    /** 颜色：直接转发到 Material 3 ColorScheme 的同名字段。 */
    val colorScheme: MiuixColorScheme
        @Composable @ReadOnlyComposable
        get() {
            val c = MaterialTheme.colorScheme
            return MiuixColorScheme(
                primary = c.primary,
                onPrimary = c.onPrimary,
                primaryContainer = c.primaryContainer,
                onPrimaryContainer = c.onPrimaryContainer,
                secondary = c.secondary,
                onSecondary = c.onSecondary,
                tertiary = c.tertiary,
                onTertiary = c.onTertiary,
                background = c.background,
                onBackground = c.onBackground,
                surface = c.surface,
                onSurface = c.onSurface,
                surfaceVariant = c.surfaceVariant,
                onSurfaceVariant = c.onSurfaceVariant,
                surfaceVariantSummary = c.onSurfaceVariant,
                onSurfaceVariantSummary = c.onSurfaceVariant,
                onSurfaceVariantActions = c.onSurfaceVariant,
                surfaceContainer = c.surfaceContainer,
                surfaceContainerHigh = c.surfaceContainerHigh,
                surfaceContainerHighest = c.surfaceContainerHighest,
                surfaceContainerLow = c.surfaceContainerLow,
                onSurfaceContainer = c.onSurface,
                outline = c.outline,
                outlineVariant = c.outlineVariant,
                error = c.error,
                onError = c.onError,
                errorContainer = c.errorContainer,
                onErrorContainer = c.onErrorContainer,
                inverseSurface = c.inverseSurface,
                inverseOnSurface = c.inverseOnSurface,
                scrim = c.scrim,
                disabledOnSecondaryVariant = c.onSurface.copy(alpha = 0.38f),
                dividerLine = c.outlineVariant,
            )
        }
}

/** 与 miuix 同名的文字阶梯。 */
internal object MiuixTextStyles {
    val title1 = TextStyle(fontSize = 26.sp, lineHeight = 34.sp, fontWeight = FontWeight.SemiBold)
    val title2 = TextStyle(fontSize = 22.sp, lineHeight = 30.sp, fontWeight = FontWeight.SemiBold)
    val title3 = TextStyle(fontSize = 19.sp, lineHeight = 26.sp, fontWeight = FontWeight.Medium)
    val headline1 = TextStyle(fontSize = 18.sp, lineHeight = 26.sp, fontWeight = FontWeight.Medium)
    val subtitle = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Medium)
    val body1 = TextStyle(fontSize = 16.sp, lineHeight = 24.sp)
    val body2 = TextStyle(fontSize = 14.sp, lineHeight = 21.sp)
    val footnote1 = TextStyle(fontSize = 13.sp, lineHeight = 19.sp)
    val footnote2 = TextStyle(fontSize = 12.sp, lineHeight = 17.sp)
    val button = TextStyle(fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium)
}

/** 与 miuix 同名同结构的颜色容器，字段全部转发自 Material 3。 */
internal data class MiuixColorScheme(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    /** miuix 旧字段别名，转发到 onSurfaceVariant。 */
    val surfaceVariantSummary: Color,
    val onSurfaceVariantSummary: Color,
    val onSurfaceVariantActions: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val surfaceContainerLow: Color,
    val onSurfaceContainer: Color,
    val outline: Color,
    val outlineVariant: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val inverseSurface: Color,
    val inverseOnSurface: Color,
    val scrim: Color,
    /** miuix 旧字段：禁用态次级配色。 */
    val disabledOnSecondaryVariant: Color,
    /** miuix 旧字段：分割线颜色，转发到 outlineVariant。 */
    val dividerLine: Color,
)

/** Material 3 圆角阶梯，替代 miuix 的超椭圆默认值。 */
internal object M3Shapes {
    val small = RoundedCornerShape(8.dp)
    val medium = RoundedCornerShape(12.dp)
    val large = RoundedCornerShape(16.dp)
    val extraLarge = RoundedCornerShape(20.dp)
}
