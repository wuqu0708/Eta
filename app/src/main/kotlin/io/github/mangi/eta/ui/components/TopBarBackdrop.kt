package io.github.mangi.eta.ui.components

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import io.github.mangi.eta.ui.app.FLAT_UI
import io.github.mangi.eta.ui.app.LocalAppearanceSettings
import io.github.mangi.eta.ui.layout.BottomBarBackdropLayout
import io.github.mangi.eta.ui.layout.TopBarBackdropLayout
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.glass.GlassTopAppBarDefaults
import top.yukonga.miuix.kmp.material.isRuntimeShaderSupported

internal val BarBackdropOverhang = 20.dp

/**
 * 渐进模糊在扁平模式下恒为关闭：顶栏/底栏退回调用方给的纯色刷子，
 * 不再构造 `progressiveTextureBlur` 采样节点，省掉每帧整屏折射。
 */
@Composable
internal fun progressiveTopBarBackdrop(backdrop: Backdrop?): Backdrop? =
    backdrop.takeIf { !FLAT_UI && LocalAppearanceSettings.current.progressiveBlurEnabled && isRuntimeShaderSupported() }

@Composable
internal fun TopBarBackdrop(
    progressiveBackdrop: Backdrop?,
    backgroundColor: Color,
    fallbackBrush: Brush,
    modifier: Modifier = Modifier,
    captureModifier: Modifier = Modifier,
    backdropAlpha: (() -> Float)? = null,
    content: @Composable () -> Unit,
) {
    val alphaModifier = if (backdropAlpha != null) {
        Modifier.graphicsLayer { alpha = backdropAlpha().coerceIn(0f, 1f) }
    } else {
        Modifier
    }
    // 扁平模式：始终走纯色刷子分支，progressiveBackdrop 不参与合成。
    val background = alphaModifier.background(fallbackBrush)
    TopBarBackdropLayout(
        modifier = modifier,
        backgroundHeight = { height -> height + GlassTopAppBarDefaults.BandOverhang.roundToPx() },
        backgroundModifier = background,
        content = content,
    )
}

@Composable
internal fun BottomBarBackdrop(
    progressiveBackdrop: Backdrop?,
    backgroundColor: Color,
    fallbackBrush: Brush,
    modifier: Modifier = Modifier,
    captureModifier: Modifier = Modifier,
    backdropAlpha: (() -> Float)? = null,
    content: @Composable () -> Unit,
) {
    val alphaModifier = if (backdropAlpha != null) {
        Modifier.graphicsLayer { alpha = backdropAlpha().coerceIn(0f, 1f) }
    } else {
        Modifier
    }
    // 扁平模式：始终走纯色刷子分支。
    val background = alphaModifier.background(fallbackBrush)
    BottomBarBackdropLayout(
        modifier = modifier,
        backgroundHeight = { height -> height + GlassTopAppBarDefaults.BandOverhang.roundToPx() },
        backgroundModifier = background,
        content = content,
    )
}
