package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties

/**
 * miuix 弹层体系（GlassPopup / GlassTransformPopup / GlassPopupItem 等）的 Material 3 替代（二改）。
 *
 * 原实现依赖 miuix 的锚点管理器、尺寸策略与 RuntimeShader 折射；扁平版统一换成
 * Compose 原生 [Popup] + `Surface`（实色 + 圆角 + 描边），彻底去掉玻璃与模糊。
 */

/** miuix `Backdrop` 的类型别名：扁平版没有真实 backdrop，统一用 Any? 承载。 */
internal typealias Backdrop = Any

/** 与 miuix 同名的超椭圆开关：扁平版恒为 false。 */
internal val LocalSquircleEnabled = compositionLocalOf { false }

/** 与 miuix 同名，扁平版无 layer backdrop，直接返回 null。 */
@Composable
internal fun rememberLayerBackdrop(
    @Suppress("UNUSED_PARAMETER") block: Any? = null,
): Backdrop? = null

/** miuix `GlassPopupDefaults` 的尺寸默认值。 */
internal object GlassPopupDefaults {
    val ContainerPadding: Dp = 8.dp
    val CornerRadius: Dp = 16.dp
    val MaxWidth: Dp = 320.dp
    val MaxHeight: Dp = 420.dp
}

/** miuix `GlassPopupSizing` 的替代：保留同样的构造形态。 */
internal data class GlassPopupSizing(
    val minWidth: Dp = 0.dp,
    val maxWidth: Dp = GlassPopupDefaults.MaxWidth,
    val maxHeight: Dp = GlassPopupDefaults.MaxHeight,
)

/** miuix `GlassTopAppBarDefaults` 的尺寸默认值。 */
internal object GlassTopAppBarDefaults {
    val BandOverhang: Dp = 0.dp
    val ButtonSize: Dp = 40.dp
    val ProgressiveBlurRadius = 0.dp
}

/** miuix 弹层锚点管理器的空实现。 */
internal object GlassPopupAnchorDefaults {
    val None: Any? = null
}

/** 锚点占位：扁平版不需要锚点管理，直接返回 null。 */
@Composable
internal fun rememberGlassPopupAnchor(): Any? = null

/** 锚点内容的空占位。 */
@Composable
internal fun glassPopupAnchorContent(
    @Suppress("UNUSED_PARAMETER") anchor: Any? = null,
    content: (@Composable () -> Unit)? = null,
) = Unit

/** 按压效果占位：扁平版用 M3 的默认水波纹，不再做玻璃按压。 */
internal fun Modifier.glassPress(): Modifier = this

/**
 * 弹出层主体，对应 miuix `GlassTransformPopup` / `GlassPopup`。
 *
 * 用原生 [Popup] 承载一块实色 Surface，圆角与描边跟随 M3 主题，无任何模糊。
 */
@Composable
internal fun GlassTransformPopup(
    show: Boolean,
    onDismissRequest: () -> Unit,
    anchor: Any? = null,
    modifier: Modifier = Modifier,
    sizing: GlassPopupSizing = GlassPopupSizing(),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    @Suppress("UNUSED_PARAMETER") backdrop: Any? = null,
    anchorContent: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    if (!show) return
    Popup(
        onDismissRequest = onDismissRequest,
        properties = PopupProperties(focusable = true),
    ) {
        Surface(
            modifier = modifier
                .widthIn(min = sizing.minWidth, max = sizing.maxWidth)
                .heightIn(max = sizing.maxHeight),
            shape = RoundedCornerShape(GlassPopupDefaults.CornerRadius),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp,
            border = androidx.compose.foundation.BorderStroke(
                0.5.dp,
                MaterialTheme.colorScheme.outlineVariant,
            ),
        ) {
            Column(
                modifier = Modifier.padding(GlassPopupDefaults.ContainerPadding),
                horizontalAlignment = horizontalAlignment,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                anchorContent?.invoke()
                content()
            }
        }
    }
}

/** 与 `GlassTransformPopup` 同义的别名。 */
@Composable
internal fun GlassPopup(
    show: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    anchor: Any? = null,
    sizing: GlassPopupSizing = GlassPopupSizing(),
    content: @Composable ColumnScope.() -> Unit = {},
) = GlassTransformPopup(
    show = show,
    onDismissRequest = onDismissRequest,
    modifier = modifier,
    anchor = anchor,
    sizing = sizing,
    content = content,
)

/** 弹出层里的一个菜单项，对应 miuix `GlassPopupItem`。 */
@Composable
internal fun GlassPopupItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(0.dp),
            )
        }
        Text(
            text = text,
            color = if (enabled) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            },
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

/** 图标按钮，对应 miuix `GlassIconButton`。 */
@Composable
internal fun GlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .clickable(enabled = enabled, onClick = onClick)
            .background(Color.Transparent),
        contentAlignment = Alignment.Center,
    ) {
        CompositionLocalProvider(LocalSquircleEnabled provides false) {
            content()
        }
    }
}

/** 面板容器，对应 miuix `glassPanel`。 */
@Composable
internal fun glassPanel(
    @Suppress("UNUSED_PARAMETER") backdrop: Any? = null,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
    ) {
        Column(content = content)
    }
}

/** miuix `GlassSegmentedTabRow` 的简化替代：一行等宽标签。 */
@Composable
internal fun GlassSegmentedTabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        tabs.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        if (selected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHigh
                        },
                        RoundedCornerShape(10.dp),
                    )
                    .clickable { onSelectedIndexChange(index) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    color = if (selected) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}