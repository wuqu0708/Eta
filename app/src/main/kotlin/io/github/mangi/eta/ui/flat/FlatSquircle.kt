package io.github.mangi.eta.ui.flat

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CornerBasedShape

/**
 * 超椭圆（squircle）的 Material 圆角替代实现（二改）。
 *
 * miuix 的 `squircleSurface` / `squircleBackground` / `squircleBorder` 会走 RuntimeShader
 * 绘制真·超椭圆，是「米 UI 味」最明显的来源，而且 `LocalSquircleEnabled` 关不掉它们。
 *
 * 这里提供**同名同签名**的实现，内部改用 Compose 标准 [RoundedCornerShape]：
 * 只需把调用方的 import 从 `top.yukonga.miuix.kmp.squircle.*` 换成 `io.github.mangi.eta.ui.flat.*`，
 * 122 处调用点一个字都不用改，视觉立刻变成 PiliPlus 那种规整圆角。
 *
 * 相比超椭圆还有性能收益：不再每帧走 SDF shader 计算。
 */

/** 与 miuix 同名的圆角形状构造，供需要 Shape 的调用点使用。 */
internal fun flatRounded(cornerRadius: Dp): CornerBasedShape = RoundedCornerShape(cornerRadius)

private fun flatShape(radius: Dp) = RoundedCornerShape(radius)

/**
 * 纯色填充 + 圆角裁剪，对应 miuix `squircleSurface(color, cornerRadius)`。
 */
@Composable
internal fun Modifier.squircleSurface(
    color: Color,
    cornerRadius: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this
    .clip(flatShape(cornerRadius))
    .background(color)

/**
 * 纯色背景，对应 miuix `squircleBackground(color, cornerRadius)`。
 */
@Composable
internal fun Modifier.squircleBackground(
    color: Color,
    cornerRadius: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this
    .clip(flatShape(cornerRadius))
    .background(color)

/**
 * 描边，对应 miuix `squircleBorder(width, color, cornerRadius)`。
 */
@Composable
internal fun Modifier.squircleBorder(
    width: Dp,
    color: Color,
    cornerRadius: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this.border(width, color, flatShape(cornerRadius))

/**
 * 圆角裁剪，对应 miuix `squircleClip(cornerRadius)`。
 */
@Composable
internal fun Modifier.squircleClip(
    cornerRadius: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this.clip(flatShape(cornerRadius))

/**
 * 四角独立圆角的纯色填充，对应 miuix `squircleSurface(color, topStart, topEnd, bottomStart, bottomEnd)`。
 *
 * 设置项分组首/尾行常用它做「只有首行上圆角、末行下圆角」的连体卡片。
 */
@Composable
internal fun Modifier.squircleSurface(
    color: Color,
    topStart: Dp,
    topEnd: Dp,
    bottomStart: Dp,
    bottomEnd: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this
    .clip(RoundedCornerShape(topStart = topStart, topEnd = topEnd, bottomEnd = bottomEnd, bottomStart = bottomStart))
    .background(color)

/** 四角独立圆角的背景，对应 miuix `squircleBackground(color, topStart, ...)`。 */
@Composable
internal fun Modifier.squircleBackground(
    color: Color,
    topStart: Dp,
    topEnd: Dp,
    bottomStart: Dp,
    bottomEnd: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this
    .clip(RoundedCornerShape(topStart = topStart, topEnd = topEnd, bottomEnd = bottomEnd, bottomStart = bottomStart))
    .background(color)

/** 四角独立圆角的描边。 */
@Composable
internal fun Modifier.squircleBorder(
    width: Dp,
    color: Color,
    topStart: Dp,
    topEnd: Dp,
    bottomStart: Dp,
    bottomEnd: Dp,
    @Suppress("UNUSED_PARAMETER") smoothFactor: Float = 1f,
): Modifier = this.border(
    width,
    color,
    RoundedCornerShape(topStart = topStart, topEnd = topEnd, bottomEnd = bottomEnd, bottomStart = bottomStart),
)


/**
 * miuix `GlassShape` 的 Material 圆角替代（二改）。
 *
 * miuix 的 `GlassShape(radius)` 内部同样是超椭圆；输入框、胶囊按钮等直接用它在
 * `shape =` 参数上，绕过了 squircleXxx Modifier，所以必须一并替换。
 *
 * 这里直接返回标准 [RoundedCornerShape]，并**收窄半径**——miuix 习惯用大圆角/胶囊，
 * Material 3 用中小圆角，这也是「米味」最明显的来源之一。
 */
internal fun GlassShape(radius: Dp): CornerBasedShape =
    RoundedCornerShape((radius.value * 0.6f).dp)
