package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor as M3LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * miuix 工具函数与杂项的 Material 3 替代（二改）。
 *
 * 覆盖 utils 包（滚动触觉、过度滚动、动画）、material 包（阴影/描边/默认值）
 * 以及杂项，保证编译通过且不引入任何模糊/玻璃。
 */

/** miuix `scrollEndHaptic`：扁平版空实现，省电且无副作用。 */
internal fun Modifier.scrollEndHaptic(
    @Suppress("UNUSED_PARAMETER") boundary: Any? = null,
    @Suppress("UNUSED_PARAMETER") hapticEffect: Any? = null,
): Modifier = this

/** miuix `overScrollVertical`：扁平版关闭自定义过度滚动。 */
internal fun Modifier.overScrollVertical(
    @Suppress("UNUSED_PARAMETER") color: Color = Color.Transparent,
): Modifier = this

/** miuix `springAnimateToPage`（列表版）：转发到普通滚动。 */
internal suspend fun LazyListState.springAnimateToPage(
    page: Int,
    @Suppress("UNUSED_PARAMETER") pageSize: Int = 0,
) {
    runCatching { animateScrollToItem(page) }
}

/** miuix `springAnimateToPage`（网格版）。 */
internal suspend fun LazyGridState.springAnimateToPage(
    page: Int,
    @Suppress("UNUSED_PARAMETER") pageSize: Int = 0,
) {
    runCatching { animateScrollToItem(page) }
}

/** miuix `MiuixPopupUtils` 占位。 */
internal object MiuixPopupUtils

/** miuix `GlassShadows`：扁平版恒无阴影。 */
internal object GlassShadows {
    val None: Dp = 0.dp

    fun shadow(@Suppress("UNUSED_PARAMETER") elevation: Dp = 0.dp): Modifier = Modifier
}

/** miuix `GlassDefaults`：不启用玻璃。 */
internal object GlassDefaults {
    val enabled: Boolean = false
    val cornerRadius: Dp = 16.dp
}

/** miuix `GlassEdgeStrokes`：只用普通描边。 */
internal object GlassEdgeStrokes {
    fun stroke(
        @Suppress("UNUSED_PARAMETER") width: Dp = 0.5.dp,
        @Suppress("UNUSED_PARAMETER") color: Color = Color.Unspecified,
    ): Modifier = Modifier
}

/** miuix `GlassMaterials`：无玻璃材质。 */
internal object GlassMaterials {
    val None: Any? = null
}

/** miuix `isRuntimeShaderSupported`：扁平版不再使用 RuntimeShader。 */
internal fun isRuntimeShaderSupported(): Boolean = false

/** miuix `LocalContentColor`：转发到 M3。 */
internal val LocalContentColor: Color
    @Composable get() = M3LocalContentColor.current

/** miuix `GlassFloatingToolbar`：底部浮动操作条。 */
@Composable
internal fun GlassFloatingToolbar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
    }
}

/** miuix `GlassFloatingToolbarDefaults` 尺寸默认值。 */
internal object GlassFloatingToolbarDefaults {
    val Height: Dp = 48.dp
    val CornerRadius: Dp = 20.dp
}

/** miuix `PressFeedbackType`：按压反馈类型，扁平版只有默认。 */
internal enum class PressFeedbackType { Default, Sink, None }

/** miuix 弹层锚点占位。 */
@Composable
internal fun glassPopupAnchor(
    @Suppress("UNUSED_PARAMETER") content: (@Composable () -> Unit)? = null,
): Any? = null

/**
 * miuix `Modifier.glassPopupAnchor`：扁平版锚点无需定位逻辑，直接返回原 Modifier。
 * 保留迁移期调用方使用的全部命名参数。
 */
internal fun Modifier.glassPopupAnchor(
    @Suppress("UNUSED_PARAMETER") anchor: Any? = null,
    @Suppress("UNUSED_PARAMETER") cornerRadius: Dp = 0.dp,
    @Suppress("UNUSED_PARAMETER") floating: Boolean = false,
): Modifier = this

/**
 * miuix `Modifier.glassPopupAnchorContent`：扁平版锚点内容无需定位逻辑，直接返回原 Modifier。
 */
internal fun Modifier.glassPopupAnchorContent(
    @Suppress("UNUSED_PARAMETER") anchor: Any? = null,
): Modifier = this

/** miuix 弹层锚点行占位。 */
@Composable
internal fun glassPopupAnchorRow(
    @Suppress("UNUSED_PARAMETER") content: (@Composable () -> Unit)? = null,
): Any? = null

/** miuix 弹层锚点取值占位。 */
@Composable
internal fun glassPopupAnchorValue(): Any? = null

/** miuix `GlassTopAppBar`：扁平版用 M3 TopAppBar 语义，这里只做容器。 */
@Composable
internal fun GlassTopAppBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

/** miuix `SearchBar`：扁平版用 M3 搜索框语义的轻量实现。 */
@Composable
internal fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
) {
    androidx.compose.material3.OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = if (placeholder.isNotEmpty()) {
            { Text(text = placeholder) }
        } else {
            null
        },
        singleLine = true,
    )
}


/** miuix `textButtonColorsPrimary`：主色文字按钮配色。 */
@Composable
internal fun textButtonColorsPrimary() = androidx.compose.material3.ButtonDefaults.textButtonColors(
    contentColor = MaterialTheme.colorScheme.primary,
)

/** miuix `disabledOnSecondaryVariant`：禁用态次级配色。 */
@Composable
internal fun disabledOnSecondaryVariant(): Color =
    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)

/** miuix 弹层锚点（兼容旧调用）。 */
@Composable
internal fun glassPopupAnchorCompat(): Any? = null
