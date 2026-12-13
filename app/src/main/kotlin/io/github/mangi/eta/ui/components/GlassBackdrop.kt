package io.github.mangi.eta.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import io.github.mangi.eta.ui.app.FLAT_UI
import io.github.mangi.eta.ui.app.LocalGlassPageBackdrop
import io.github.mangi.eta.ui.app.LocalGlassSceneBackdrop
import top.yukonga.miuix.kmp.basic.TextFieldColors
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.LayerBackdrop
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import top.yukonga.miuix.kmp.glass.GlassTextFieldDefaults
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.material.GlassColorBlendMode
import top.yukonga.miuix.kmp.material.GlassColorLayer
import top.yukonga.miuix.kmp.material.GlassMaterial
import top.yukonga.miuix.kmp.material.isRuntimeShaderSupported
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 扁平模式（[FLAT_UI]）下整条玻璃链路短路：
 *
 * - [rememberGlassBackdrop] 不申请 `CompositingStrategy.Offscreen` 离屏纹理；
 * - [captureGlassBackdrop] 退化为空 Modifier，页面不再每帧重绘整屏做折射采样；
 * - [DemandSceneBackdrop] 的 `isActive` 恒为 false，弹层不再启用渐进模糊分支。
 *
 * 直接收益是去掉 `RuntimeShader` 采样与两层全屏重绘，滚动时 GPU 与内存带宽占用显著下降。
 */
@Composable
internal fun rememberGlassBackdrop(
    containerColor: Color = MiuixTheme.colorScheme.surface,
): LayerBackdrop? {
    if (FLAT_UI) return null
    if (!isRuntimeShaderSupported()) return null
    return rememberLayerBackdrop {
        drawRect(containerColor)
        drawContent()
    }
}

internal fun Modifier.captureGlassBackdrop(backdrop: LayerBackdrop?): Modifier =
    if (backdrop == null || FLAT_UI) this else layerBackdrop(backdrop)

/**
 * 按需录制根场景的 Backdrop 代理：仅当弹窗、底部抽屉或气泡菜单实际采样时才将根容器
 * 挂载到 `layerBackdrop`，避免常态列表滚动与页面转场每帧额外重绘整屏离屏纹理。
 *
 * 扁平模式下恒为非活跃，只保留兜底实色。
 */
@Stable
internal class DemandSceneBackdrop(
    private val delegate: Backdrop,
    @Volatile
    var fallbackColor: Color = Color.Transparent,
) : Backdrop {

    val isActive: Boolean get() = false

    override val isCoordinatesDependent: Boolean
        get() = delegate.isCoordinatesDependent

    override val offsetResidualX: Float
        get() = delegate.offsetResidualX

    override val offsetResidualY: Float
        get() = delegate.offsetResidualY

    fun setDelegateAttached(@Suppress("UNUSED_PARAMETER") attached: Boolean) = Unit

    fun refreshIdleState(@Suppress("UNUSED_PARAMETER") nowNanos: Long = System.nanoTime()) = Unit

    override fun DrawScope.drawBackdrop(
        @Suppress("UNUSED_PARAMETER") density: Density,
        @Suppress("UNUSED_PARAMETER") coordinates: LayoutCoordinates?,
        @Suppress("UNUSED_PARAMETER") layerBlock: (GraphicsLayerScope.() -> Unit)?,
        @Suppress("UNUSED_PARAMETER") downscaleFactor: Float,
    ) {
        // 扁平模式没有折射采样；仅在给了兜底色时铺一层实色。
        if (fallbackColor.alpha > 0f) drawRect(fallbackColor)
    }
}

@Composable
internal fun currentGlassOverlayBackdrop(): Backdrop? =
    LocalGlassSceneBackdrop.current ?: LocalGlassPageBackdrop.current

/**
 * 弹窗内输入框底色（二改）。
 *
 * 原实现直接复用 `GlassTextFieldDefaults` 的半透明通透底色，扁平模式下会透出下层内容。
 * 这里改为不透明的 Material 纯色卡片底，观感对齐 PiliPlus 的输入框。
 */
@Composable
internal fun glassOverlayFieldBackgroundColor(): Color =
    MiuixTheme.colorScheme.surfaceContainerHigh

/**
 * 弹窗内输入框配色（二改）：底色纯色不透明，不透出下层内容。
 */
@Composable
internal fun glassOverlayTextFieldColors(): TextFieldColors =
    GlassTextFieldDefaults.textFieldColors().copy(
        backgroundColor = MiuixTheme.colorScheme.surfaceContainerHigh,
    )


/**
 * 扁平材质（二改）：把 miuix 玻璃组件的 `blurRadius` 压到 0，只保留纯色叠加层。
 *
 * `GlassDialog` / `GlassBottomSheet` 这类库组件即使 `backdrop` 传 null，
 * 自身仍会用 [top.yukonga.miuix.kmp.material.GlassMaterials] 的默认材质做模糊。
 * 传这个材质可以彻底去掉那层模糊，视觉收敛为「实色 + 描边」。
 *
 * 颜色层全部置透明，由调用方的 containerColor / fillColor 决定最终底色。
 */
@Composable
internal fun flatGlassMaterial(): GlassMaterial {
    // 三层颜色全透明 + blurRadius=0：miuix 组件不再做任何模糊与混色，
    // 底色完全由调用方的 containerColor / fillColor 决定。
    val transparentLayer = GlassColorLayer(Color.Transparent, GlassColorBlendMode.SrcOver)
    return GlassMaterial(
        blurRadius = 0.dp,
        first = transparentLayer,
        second = transparentLayer,
        third = transparentLayer,
    )
}
