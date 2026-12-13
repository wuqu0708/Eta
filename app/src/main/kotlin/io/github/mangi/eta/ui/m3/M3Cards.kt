package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * miuix `Card` 的 Material 3 替代（二改）。
 *
 * miuix 的 Card 默认带超椭圆与大内边距；这里换成 M3 的 OutlinedCard：
 * 直角感更克制、靠描边而非阴影分层，符合 PiliPlus 的扁平观感。
 */
@Composable
internal fun Card(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    colors: CardColors = CardDefaults.cardColors(),
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit,
) {
    OutlinedCard(
        modifier = modifier,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(cornerRadius),
        colors = colors,
        border = androidx.compose.foundation.BorderStroke(
            width = 0.5.dp,
            color = MaterialTheme.colorScheme.outlineVariant,
        ),
        content = content,
    )
}

/** 提供给调用方的 Card 默认值入口，字段映射到 M3。 */
internal object CardDefaults {
    val CornerRadius: Dp = 16.dp

    @Composable
    fun cardColors(
        containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
        contentColor: Color = MaterialTheme.colorScheme.onSurface,
    ) = androidx.compose.material3.CardDefaults.outlinedCardColors(
        containerColor = containerColor,
        contentColor = contentColor,
    )
}

/** miuix `CardColors` 的类型别名，避免调用点改动。 */
internal typealias CardColors = androidx.compose.material3.CardColors

/** M3 分隔线，对应 miuix `HorizontalDivider`。 */
@Composable
internal fun HorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = 0.5.dp,
    color: Color = Color.Unspecified,
) {
    androidx.compose.material3.HorizontalDivider(
        modifier = modifier,
        thickness = thickness,
        color = if (color == Color.Unspecified) MaterialTheme.colorScheme.outlineVariant else color,
    )
}

/** 线性进度条，对应 miuix `InfiniteProgressIndicator`（不确定态）。 */
@Composable
internal fun InfiniteProgressIndicator(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    strokeWidth: Dp = 3.dp,
) {
    androidx.compose.material3.LinearProgressIndicator(
        modifier = modifier,
        color = if (color == Color.Unspecified) MaterialTheme.colorScheme.primary else color,
        strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
        gapSize = 0.dp,
        drawStopIndicator = {},
    )
}
