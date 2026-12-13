package io.github.mangi.eta.ui.components

import io.github.mangi.eta.ui.m3.flatGlassMaterial
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.mangi.eta.R
import io.github.mangi.eta.agent.question.UserQuestionPromptSpec
import io.github.mangi.eta.ui.m3.Text
import io.github.mangi.eta.ui.m3.GlassDialog
import io.github.mangi.eta.ui.m3.GlassDialogButton
import io.github.mangi.eta.ui.m3.GlassDialogButtonRole
import io.github.mangi.eta.ui.m3.MiuixTheme

/**
 * 交互式方案选择卡（二改）。
 *
 * 模型调用 `ask_user_question` 后会结束本轮，这里把工具回传的 [UserQuestionPromptSpec]
 * 渲染成原生选择弹窗：每题一列选项，推荐项带角标，末尾自动补一个「其他（自定义填写）」。
 *
 * 用户提交后把选择结果拼成一条普通用户消息回灌给 Agent，模型据此继续执行。
 */
@Composable
internal fun UserQuestionDialog(
    spec: UserQuestionPromptSpec,
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit,
) {
    // 每题选中项的下标；-2 表示选了「其他」并填写了自定义内容
    var selections by remember(spec.promptId) {
        mutableStateOf(List(spec.questions.size) { -1 })
    }
    var customs by remember(spec.promptId) {
        mutableStateOf(List(spec.questions.size) { "" })
    }

    val canSubmit = selections.indices.all { index ->
        val selected = selections[index]
        selected >= 0 && (selected < spec.questions[index].options.size || customs[index].isNotBlank())
    }

    GlassDialog(
        material = flatGlassMaterial(),
        show = true,
        title = spec.title.ifBlank { stringResource(R.string.user_question_title) },
        backdrop = currentGlassOverlayBackdrop(),
        onDismissRequest = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 440.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            spec.questions.forEachIndexed { qIndex, question ->
                val selected = selections[qIndex]

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = question.question,
                        style = MiuixTheme.textStyles.body1,
                        fontWeight = FontWeight.Medium,
                    )
                    if (question.multiSelect) {
                        Text(
                            text = stringResource(R.string.user_question_multi_hint),
                            style = MiuixTheme.textStyles.footnote1,
                            color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                        )
                    }

                    question.options.forEachIndexed { oIndex, option ->
                        OptionRow(
                            label = option.label,
                            description = option.description,
                            recommended = option.recommended,
                            selected = selected == oIndex,
                            onClick = {
                                selections = selections.toMutableList().also { it[qIndex] = oIndex }
                            },
                        )
                    }

                    // 末尾固定「其他（自定义填写）」
                    OptionRow(
                        label = stringResource(R.string.user_question_other),
                        description = "",
                        recommended = false,
                        selected = selected == OTHER_INDEX,
                        onClick = {
                            selections = selections.toMutableList().also { it[qIndex] = OTHER_INDEX }
                        },
                        trailing = if (selected == OTHER_INDEX) {
                            {
                                CustomInputRow(
                                    value = customs[qIndex],
                                    onValueChange = { text ->
                                        customs = customs.toMutableList().also { it[qIndex] = text }
                                    },
                                )
                            }
                        } else {
                            null
                        },
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                GlassDialogButton(
                    onClick = onDismiss,
                    role = GlassDialogButtonRole.Normal,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = stringResource(R.string.action_cancel),
                        style = MiuixTheme.textStyles.button,
                        maxLines = 1,
                    )
                }
                GlassDialogButton(
                    onClick = {
                        if (canSubmit) onSubmit(buildAnswerText(spec, selections, customs))
                    },
                    role = GlassDialogButtonRole.Primary,
                    enabled = canSubmit,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = stringResource(R.string.user_question_submit),
                        style = MiuixTheme.textStyles.button,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/** 「其他」在选项列表里的哨兵下标。 */
private const val OTHER_INDEX = -2

@Composable
private fun OptionRow(
    label: String,
    description: String,
    recommended: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
    trailing: (@Composable () -> Unit)? = null,
) {
    val shape = RoundedCornerShape(12.dp)
    val accent = MiuixTheme.colorScheme.primary
    val bg = when {
        selected -> accent.copy(alpha = 0.14f)
        else -> MiuixTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    }
    val border = when {
        selected -> accent.copy(alpha = 0.55f)
        else -> MiuixTheme.colorScheme.onSurface.copy(alpha = 0.08f)
    }
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(bg, shape)
                .border(if (selected) 1.dp else 0.5.dp, border, shape)
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = label,
                        style = MiuixTheme.textStyles.body2,
                        fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                    )
                    if (recommended) {
                        Text(
                            text = stringResource(R.string.user_question_recommended),
                            style = MiuixTheme.textStyles.footnote1,
                            fontSize = 10.sp,
                            color = accent,
                        )
                    }
                }
                if (description.isNotBlank()) {
                    Text(
                        text = description,
                        style = MiuixTheme.textStyles.footnote1,
                        color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    )
                }
            }
            if (selected) {
                Text(text = "✓", color = accent, style = MiuixTheme.textStyles.body2)
            }
        }
        trailing?.invoke()
    }
}

@Composable
private fun CustomInputRow(
    value: String,
    onValueChange: (String) -> Unit,
) {
    androidx.compose.foundation.text.BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(MiuixTheme.colorScheme.surface)
            .border(
                0.5.dp,
                MiuixTheme.colorScheme.onSurface.copy(alpha = 0.12f),
                RoundedCornerShape(10.dp),
            )
            .padding(horizontal = 10.dp, vertical = 8.dp),
        textStyle = MiuixTheme.textStyles.body2.copy(
            color = MiuixTheme.colorScheme.onSurface,
        ),
        singleLine = false,
        maxLines = 3,
        decorationBox = { inner ->
            if (value.isEmpty()) {
                Text(
                    text = stringResource(R.string.user_question_custom_hint),
                    style = MiuixTheme.textStyles.footnote1,
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                )
            }
            inner()
        },
    )
}

/** 把用户选择拼成一条便于模型理解的自然语言消息。 */
private fun buildAnswerText(
    spec: UserQuestionPromptSpec,
    selections: List<Int>,
    customs: List<String>,
): String = buildString {
    append("已选择：")
    spec.questions.forEachIndexed { index, question ->
        val selected = selections[index]
        val answer = when {
            selected == OTHER_INDEX -> customs[index].trim()
            selected in question.options.indices -> question.options[selected].label
            else -> return@forEachIndexed
        }
        if (length > 4) append("\n")
        append("- ")
        append(question.question.trim())
        append(" → ")
        append(answer)
    }
}
