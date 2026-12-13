package io.github.mangi.eta.ui.components

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.mangi.eta.ui.layout.BottomBarBackdropLayout
import io.github.mangi.eta.ui.layout.TopBarBackdropLayout

/**
 * 顶栏/底栏底衬（二改，扁平版）。
 *
 * 原实现依赖 miuix 的 `progressiveTextureBlur` 做渐进模糊采样；
 * 扁平版直接使用调用方给的纯色渐变 brush 一次性绘制，不再构造任何采样节点。
 */
internal val BarBackdropOverhang = 20.dp

@Composable
internal fun progressiveTopBarBackdrop(
    @Suppress("UNUSED_PARAMETER") backdrop: Any?,
): Nothing? = null

@Composable
internal fun TopBarBackdrop(
    @Suppress("UNUSED_PARAMETER") progressiveBackdrop: Any?,
    @Suppress("UNUSED_PARAMETER") backgroundColor: Color,
    fallbackBrush: Brush,
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") captureModifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") backdropAlpha: (() -> Float)? = null,
    content: @Composable () -> Unit,
) {
    TopBarBackdropLayout(
        modifier = modifier,
        backgroundHeight = { height -> height + BarBackdropOverhang.roundToPx() },
        backgroundModifier = Modifier.background(fallbackBrush),
        content = content,
    )
}

@Composable
internal fun BottomBarBackdrop(
    @Suppress("UNUSED_PARAMETER") progressiveBackdrop: Any?,
    @Suppress("UNUSED_PARAMETER") backgroundColor: Color,
    fallbackBrush: Brush,
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") captureModifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") backdropAlpha: (() -> Float)? = null,
    content: @Composable () -> Unit,
) {
    BottomBarBackdropLayout(
        modifier = modifier,
        backgroundHeight = { height -> height + BarBackdropOverhang.roundToPx() },
        backgroundModifier = Modifier.background(fallbackBrush),
        content = content,
    )
}