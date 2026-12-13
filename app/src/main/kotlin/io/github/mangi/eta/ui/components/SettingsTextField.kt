package io.github.mangi.eta.ui.components

import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.mangi.eta.R
import io.github.mangi.eta.ui.m3.Icon
import io.github.mangi.eta.ui.m3.IconButton
import io.github.mangi.eta.ui.m3.TextField
import io.github.mangi.eta.ui.flat.MiuixIcons
import io.github.mangi.eta.ui.flat.Hide
import io.github.mangi.eta.ui.flat.Show
import io.github.mangi.eta.ui.flat.rememberSymbolPainter
import androidx.compose.material3.TextField

@Composable
internal fun SettingsTextField(
    label: String,
    value: String,
    secret: Boolean = false,
    singleLine: Boolean = true,
    enabled: Boolean = true,
    inputTransformation: InputTransformation? = if (singleLine) TrimWhitespace else null,
    onChange: (String) -> Unit,
) {
    var visible by rememberSaveable(label) { mutableStateOf(false) }
    val fieldState = rememberDraftTextFieldState(value, onChange)
    if (secret) {
        SecureTextField(
            state = fieldState,
            inputTransformation = inputTransformation,
            label = label,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
            visible = visible,
            trailingIcon = {
                IconButton(onClick = { visible = !visible }) {
                    Icon(
                        painter = rememberSymbolPainter(
                            if (visible) MiuixIcons.Symbol.Show else MiuixIcons.Symbol.Hide,
                        ),
                        contentDescription = stringResource(
                            if (visible) R.string.page_hide_bb0e7e else R.string.page_show_71b677,
                        ),
                    )
                }
            },
        )
    } else {
        TextField(
            state = fieldState,
            inputTransformation = inputTransformation,
            label = label,
            lineLimits = if (singleLine) TextFieldLineLimits.SingleLine else TextFieldLineLimits.Default,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
