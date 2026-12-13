package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon as M3Icon
import androidx.compose.material3.IconButton as M3IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageVector
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * miuix `Icon` 的 Material 3 替代（二改）。
 *
 * miuix 版本接收 `ImageVector` / `Painter` / `ImageBitmap`；这里统一转发到 M3 Icon。
 * 53 处调用点只需换 import。
 */
@Composable
internal fun Icon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
) {
    M3Icon(
        imageVector = imageVector,
        contentDescription = contentDescription,
        modifier = modifier,
        tint = if (tint == Color.Unspecified) LocalContentColor.current else tint,
    )
}

/** Painter 版本，对应 miuix `Icon(painter = ...)`。 */
@Composable
internal fun Icon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
) {
    M3Icon(
        painter = painter,
        contentDescription = contentDescription,
        modifier = modifier,
        tint = if (tint == Color.Unspecified) LocalContentColor.current else tint,
    )
}

/**
 * miuix `IconButton` 的 Material 3 替代（二改）。
 *
 * miuix 图标按钮是超椭圆底 + 较大内边距；这里用 M3 的标准圆形/圆角点击区，
 * 默认 40dp，符合 Material 触控规范，也更接近 PiliPlus 的按钮密度。
 */
@Composable
internal fun IconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: Dp = 40.dp,
    backgroundColor: Color = Color.Transparent,
    contentDescription: String? = null,
    content: @Composable () -> Unit,
) {
    if (backgroundColor == Color.Transparent) {
        M3IconButton(
            onClick = onClick,
            modifier = modifier.size(size),
            enabled = enabled,
            content = content,
        )
    } else {
        M3IconButton(
            onClick = onClick,
            modifier = modifier
                .size(size)
                .then(
                    Modifier.background(
                        backgroundColor,
                        androidx.compose.foundation.shape.RoundedCornerShape(size / 2),
                    ),
                ),
            enabled = enabled,
            content = content,
        )
    }
}

private fun Modifier.background(color: Color, shape: androidx.compose.ui.graphics.Shape): Modifier =
    androidx.compose.foundation.background(this, color, shape)
