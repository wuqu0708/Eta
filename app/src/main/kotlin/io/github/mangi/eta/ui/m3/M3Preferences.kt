package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** miuix `BasicComponentColors` 的类型别名：扁平版直接用 Color 表达标题/摘要色。 */
internal typealias BasicComponentColors = Color

/**
 * miuix Preference 系列的 Material 3 替代（二改）。
 *
 * 原项目设置页大量使用 miuix 的 ArrowPreference / SwitchPreference / BasicComponent /
 * BasicComponentDefaults，它们自带超椭圆底、按压水波纹与特定行高，是「米 UI 设置页」的典型观感。
 *
 * 这里用 M3 的列表行语义重写：无超椭圆、无彩色按压态、标题/摘要两行结构，
 * 视觉上对齐 PiliPlus / 原生 Android 设置页。
 */

/** 可点击的设置行（右侧箭头 + 可选自定义尾部）。 */
@Composable
internal fun ArrowPreference(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    summary: String = "",
    enabled: Boolean = true,
    holdDownState: Boolean = false,
    endActions: (@Composable () -> Unit)? = null,
    startAction: (@Composable () -> Unit)? = null,
    bottomAction: (@Composable () -> Unit)? = null,
    titleColor: BasicComponentColors = BasicComponentDefaults.titleColor(),
    summaryColor: BasicComponentColors = BasicComponentDefaults.summaryColor(),
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = enabled, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (startAction != null) {
                startAction()
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = if (enabled) titleColor else titleColor.copy(alpha = 0.38f),
                    style = MaterialTheme.typography.bodyLarge,
                )
                if (summary.isNotEmpty()) {
                    Text(
                        text = summary,
                        color = summaryColor,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
            if (endActions != null) {
                endActions()
            } else {
                // 右侧箭头用简单字符表示，避免再引一个图标依赖
                Text(
                    text = "›",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.titleMedium,
                )
            }
        }
        if (bottomAction != null) {
            bottomAction()
        }
    }
}

/** 带开关的设置行。 */
@Composable
internal fun SwitchPreference(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    summary: String = "",
    enabled: Boolean = true,
    startAction: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (startAction != null) {
            startAction()
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = if (enabled) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                },
                style = MaterialTheme.typography.bodyLarge,
            )
            if (summary.isNotEmpty()) {
                Text(
                    text = summary,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            enabled = enabled,
        )
    }
}

/** 不可点击的说明行，对应 miuix `BasicComponent`。 */
@Composable
internal fun BasicComponent(
    title: String,
    modifier: Modifier = Modifier,
    summary: String = "",
    endActions: (@Composable () -> Unit)? = null,
    startAction: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    titleColor: BasicComponentColors = BasicComponentDefaults.titleColor(),
    summaryColor: BasicComponentColors = BasicComponentDefaults.summaryColor(),
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (startAction != null) {
            startAction()
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = titleColor,
                style = MaterialTheme.typography.bodyLarge,
            )
            if (summary.isNotEmpty()) {
                Text(
                    text = summary,
                    color = summaryColor,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
        if (endActions != null) {
            endActions()
        }
    }
}

/** miuix `BasicComponentDefaults` 的替代：行内边距等常量。 */
internal object BasicComponentDefaults {
    val InnerPaddingHorizontal = 16.dp
    val TitleFontSize = MaterialTheme.typography.bodyLarge.fontSize

    /** miuix `BasicComponentDefaults.titleColor()`：默认标题色，可覆盖。 */
    @Composable
    fun titleColor(color: Color = MaterialTheme.colorScheme.onSurface): Color = color

    /** miuix `BasicComponentDefaults.summaryColor()`：默认摘要色，可覆盖。 */
    @Composable
    fun summaryColor(color: Color = MaterialTheme.colorScheme.onSurfaceVariant): Color = color
}
