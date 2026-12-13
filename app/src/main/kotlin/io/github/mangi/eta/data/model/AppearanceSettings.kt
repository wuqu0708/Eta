package io.github.mangi.eta.data.model

import kotlinx.serialization.Serializable
import kotlin.math.roundToInt

const val MIN_APPEARANCE_DENSITY_SCALE = 0.8f
const val MAX_APPEARANCE_DENSITY_SCALE = 1.1f
const val DEFAULT_APPEARANCE_DENSITY_SCALE = 1f

fun normalizeAppearanceDensityScale(value: Float): Float {
    if (!value.isFinite()) return DEFAULT_APPEARANCE_DENSITY_SCALE
    val clamped = value.coerceIn(MIN_APPEARANCE_DENSITY_SCALE, MAX_APPEARANCE_DENSITY_SCALE)
    return (clamped * 100f).roundToInt() / 100f
}

@Serializable
data class AppearanceSettings(
    val themeMode: AppearanceThemeMode = AppearanceThemeMode.SYSTEM,
    val monetEnabled: Boolean = false,
    val paletteStyle: AppearancePaletteStyle = AppearancePaletteStyle.TONAL_SPOT,
    val accentColor: AppearanceAccentColor = AppearanceAccentColor.SYSTEM,
    val pureBlackEnabled: Boolean = false,
    val swipeDismissEnabled: Boolean = true,
    val predictiveBackEnabled: Boolean = true,
    val densityScale: Float = DEFAULT_APPEARANCE_DENSITY_SCALE,
)

@Serializable
enum class AppearanceThemeMode(val persistedValue: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromPersistedValue(value: String?): AppearanceThemeMode =
            entries.firstOrNull { it.persistedValue == value } ?: SYSTEM
    }
}

@Serializable
enum class AppearancePaletteStyle(val persistedValue: String) {
    TONAL_SPOT("tonal_spot"),
    NEUTRAL("neutral"),
    VIBRANT("vibrant"),
    EXPRESSIVE("expressive"),
    RAINBOW("rainbow"),
    FRUIT_SALAD("fruit_salad"),
    MONOCHROME("monochrome"),
    FIDELITY("fidelity"),
    CONTENT("content"),
    CMF("cmf");

    companion object {
        fun fromPersistedValue(value: String?): AppearancePaletteStyle =
            entries.firstOrNull { it.persistedValue == value } ?: TONAL_SPOT
    }
}

@Serializable
/**
 * 强调色（二改）。
 *
 * 色板与取值对齐 PiliPlus 的 `colorThemeTypes`：默认绿 5CB67B 起，共 19 个预设，
 * 顺序与色值与 PiliPlus 保持一致，便于两边切换时观感统一。
 */
enum class AppearanceAccentColor(val persistedValue: String) {
    SYSTEM("system"),
    DEFAULT_GREEN("default_green"),
    PINK_ROSE("pink_rose"),
    RED("red"),
    ORANGE("orange"),
    AMBER("amber"),
    YELLOW("yellow"),
    LIME("lime"),
    LIGHT_GREEN("light_green"),
    GREEN("green"),
    TEAL("teal"),
    CYAN("cyan"),
    LIGHT_BLUE("light_blue"),
    BLUE("blue"),
    INDIGO("indigo"),
    PURPLE("purple"),
    DEEP_PURPLE("deep_purple"),
    BLUE_GREY("blue_grey"),
    BROWN("brown"),
    GREY("grey");

    companion object {
        fun fromPersistedValue(value: String?): AppearanceAccentColor =
            entries.firstOrNull { it.persistedValue == value } ?: SYSTEM
    }
}
