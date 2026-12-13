package io.github.mangi.eta.ui.m3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text as M3Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties

/**
 * miuix Glass 弹层组件的 Material 3 替代（二改）。
 *
 * 原项目用 miuix 的 GlassDialog / GlassBottomSheet / GlassDropdownPreference 等，
 * 它们内部走 RuntimeShader 折射与超椭圆裁剪，是「米 UI」观感最重的一块。
 *
 * 这里逐一对齐成 M3 组件：Dialog → AlertDialog、BottomSheet → ModalBottomSheet、
 * Dropdown → ExposedDropdownMenu。已尽可能复用原参数名，减少调用点改动。
 */

/** 弹窗按钮的语义角色，对应 miuix `GlassDialogButtonRole`。 */
internal enum class GlassDialogButtonRole {
    Primary,
    Normal,
    Destructive,
}

/**
 * 弹窗，对应 miuix `GlassDialog`。
 *
 * `material` / `backdrop` 等玻璃专用参数保留但忽略，避免调用点报错。
 */
@Composable
internal fun GlassDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    @Suppress("UNUSED_PARAMETER") material: Any? = null,
    @Suppress("UNUSED_PARAMETER") backdrop: Any? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!show) return
    AlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        title = title?.let { { M3Text(text = it, style = MaterialTheme.typography.titleLarge) } },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                content()
            }
        },
        confirmButton = {},
        properties = DialogProperties(usePlatformDefaultWidth = true),
    )
}

/** 弹窗按钮，对应 miuix `GlassDialogButton`。 */
@Composable
internal fun GlassDialogButton(
    onClick: () -> Unit,
    role: GlassDialogButtonRole = GlassDialogButtonRole.Normal,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable () -> Unit,
) {
    TextButton(onClick = onClick, modifier = modifier, enabled = enabled) {
        content()
    }
}

/**
 * 底部抽屉，对应 miuix `GlassBottomSheet`。
 *
 * `progressiveBlur` 等玻璃参数保留但忽略。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun GlassBottomSheet(
    show: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    @Suppress("UNUSED_PARAMETER") backdrop: Any? = null,
    @Suppress("UNUSED_PARAMETER") progressiveBlur: Boolean = false,
    sheetState: androidx.compose.material3.SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    content: @Composable (androidx.compose.foundation.layout.PaddingValues) -> Unit,
) {
    if (!show) return
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            if (title != null) {
                M3Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }
            content(androidx.compose.foundation.layout.PaddingValues(16.dp))
        }
    }
}

/**
 * 下拉选项，对应 miuix `GlassDropdownPreference`。
 *
 * 用 M3 的 ExposedDropdownMenu 实现，圆角与描边跟随 M3 主题。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun GlassDropdownPreference(
    title: String,
    items: List<String>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") backdrop: Any? = null,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier.fillMaxWidth(),
    ) {
        OutlinedTextField(
            value = items.getOrNull(selectedIndex) ?: "",
            onValueChange = {},
            readOnly = true,
            label = { M3Text(text = title) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            items.forEachIndexed { index, label ->
                DropdownMenuItem(
                    text = { M3Text(text = label) },
                    onClick = {
                        onSelectedIndexChange(index)
                        expanded = false
                    },
                )
            }
        }
    }
}

/**
 * 文本输入框，对应 miuix `GlassTextField`。
 */
@Composable
internal fun GlassTextField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    label: String = "",
    enabled: Boolean = true,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    @Suppress("UNUSED_PARAMETER") colors: Any? = null,
) {
    OutlinedTextField(
        state = state,
        modifier = modifier,
        label = if (label.isNotEmpty()) {
            { M3Text(text = label) }
        } else {
            null
        },
        enabled = enabled,
        lineLimits = lineLimits,
        keyboardOptions = keyboardOptions,
    )
}

/**
 * 扁平材质占位（二改）。
 *
 * 原实现返回 miuix 的 `GlassMaterial(blurRadius = 0.dp, ...)`；
 * 扁平版已彻底移除 miuix，这里返回 null，调用方传 material 参数时不会产生任何模糊。
 */
@Composable
internal fun flatGlassMaterial(): Any? = null
