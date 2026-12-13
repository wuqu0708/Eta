package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults as M3ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.TopAppBarState
import androidx.compose.material3.rememberTopAppBarState as m3RememberTopAppBarState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * 其余 miuix `basic` 组件的 Material 3 兼容层（二改）。
 *
 * 覆盖 ButtonDefaults / ScrollBehavior / DropdownItem / InputField / SearchBar /
 * Tooltip / NumberPicker 等在项目里用得不多但会阻塞编译的组件。
 */

/** miuix `ButtonDefaults` → M3 ButtonDefaults 转出。 */
internal object ButtonDefaults {
    val MinHeight: Dp = M3ButtonDefaults.MinHeight
    val MinWidth: Dp = M3ButtonDefaults.MinWidth
    val ContentPadding = M3ButtonDefaults.ContentPadding

    @Composable
    fun textButtonColors() = M3ButtonDefaults.textButtonColors()

    @Composable
    fun buttonColors() = M3ButtonDefaults.buttonColors()

    /** miuix `textButtonColorsPrimary`：主色文字按钮配色。 */
    @Composable
    fun textButtonColorsPrimary() = M3ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.primary)
}

/** miuix `ScrollBehavior` → M3 TopAppBarScrollBehavior。 */
internal typealias ScrollBehavior = TopAppBarScrollBehavior

/** miuix `MiuixScrollBehavior` → 同 M3。 */
internal typealias MiuixScrollBehavior = TopAppBarScrollBehavior

/** miuix `rememberTopAppBarState` → M3 同名。 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun rememberTopAppBarStateCompat() = m3RememberTopAppBarState()

/** miuix `DropdownItem` → M3 DropdownMenuItem。 */
@Composable
internal fun DropdownItem(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    DropdownMenuItem(
        text = { Text(text = text) },
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    )
}

/** miuix `InputField` → M3 OutlinedTextField（字符串版）。 */
@Composable
internal fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    enabled: Boolean = true,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = if (label.isNotEmpty()) {
            { Text(text = label) }
        } else {
            null
        },
        enabled = enabled,
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
    )
}

/** miuix `NumberPicker` → 简化为只读文本展示，避免引入额外依赖。 */
@Composable
internal fun NumberPicker(
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    range: IntRange = 0..100,
) {
    Text(
        text = value.toString(),
        modifier = modifier,
        style = MaterialTheme.typography.bodyLarge,
    )
}

/** miuix `DropdownArrowEndAction` → 尾部箭头占位。 */
@Composable
internal fun DropdownArrowEndAction() {
    Text(text = "▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
}