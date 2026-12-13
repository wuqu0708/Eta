package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults as M3ButtonDefaults
import androidx.compose.material3.TextButton as M3TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * miuix `TextButton` 的 Material 3 同签名替代（二改）。
 *
 * miuix 的 TextButton 以 `text: String` 为首参，并带 minWidth / minHeight /
 * insideMargin / cornerRadius / textStyle 等参数；M3 的 TextButton 是 content lambda 形式。
 * 这里按 miuix 签名转发到 M3，调用点一行都不用改。
 */
@Composable
internal fun TextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = M3ButtonDefaults.textButtonColors(),
    minWidth: Dp = M3ButtonDefaults.MinWidth,
    minHeight: Dp = M3ButtonDefaults.MinHeight,
    insideMargin: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
    cornerRadius: Dp = 8.dp,
    textStyle: TextStyle = TextStyle.Default,
) {
    M3TextButton(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minWidth = minWidth, minHeight = minHeight),
        enabled = enabled,
        shape = RoundedCornerShape(cornerRadius),
        colors = colors,
        contentPadding = insideMargin,
    ) {
        Text(text = text, style = textStyle)
    }
}
