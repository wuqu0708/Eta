package io.github.mangi.eta.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

/**
 * 玻璃链路占位（二改，扁平版）。
 *
 * 原实现依赖 miuix 的 `LayerBackdrop` / `RuntimeShader` 做离屏折射采样；
 * 扁平版把这整条链路删掉，只保留同名 API 让约 30 处调用点继续编译，运行时零成本：
 *
 * - 不再申请 `CompositingStrategy.Offscreen` 离屏纹理；
 * - 不再每帧对整屏内容做折射采样；
 * - 顶栏、侧栏、输入栏、弹层全部回落到调用方给的纯色填充。
 *
 * 这些函数都直接返回常量，Compose 不会为其建立任何绘制节点或重组作用域。
 */
@Composable
internal fun rememberGlassBackdrop(
    @Suppress("UNUSED_PARAMETER") containerColor: Color = Color.Transparent,
): Nothing? = null

internal fun Modifier.captureGlassBackdrop(
    @Suppress("UNUSED_PARAMETER") backdrop: Any?,
): Modifier = this

@Composable
internal fun rememberCompositeGlassBackdrop(
    @Suppress("UNUSED_PARAMETER") baseBackdrop: Any?,
    @Suppress("UNUSED_PARAMETER") fallbackColor: Color = Color.Transparent,
): Pair<Nothing?, Modifier> = null to Modifier

/**
 * 场景 Backdrop 占位：`isActive` 恒为 false，调用方不会启用任何模糊分支。
 */
internal class DemandSceneBackdrop(
    @Suppress("UNUSED_PARAMETER") delegate: Any?,
    val fallbackColor: Color = Color.Transparent,
) {
    val isActive: Boolean get() = false

    fun setDelegateAttached(@Suppress("UNUSED_PARAMETER") attached: Boolean) = Unit

    fun refreshIdleState(@Suppress("UNUSED_PARAMETER") nowNanos: Long = System.nanoTime()) = Unit
}

@Composable
internal fun currentGlassOverlayBackdrop(): Nothing? = null

/**
 * 弹窗内输入框底色（二改）：不透明的 Material 纯色卡片底。
 */
@Composable
internal fun glassOverlayFieldBackgroundColor(): Color =
    MaterialTheme.colorScheme.surfaceContainerHigh

/**
 * 弹窗内输入框配色（二改）：底色纯色不透明，不透出下层内容。
 */
@Composable
internal fun glassOverlayTextFieldColors(): TextFieldColors =
    OutlinedTextFieldDefaults.colors(
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
    )