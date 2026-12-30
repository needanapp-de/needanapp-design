package de.needanapp.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.needanapp.design.theme.LocalDesignColors

/**
 * The text field of the dialogs, for a text of one line that wraps when it is long. [before] and [after] stand in quiet
 * color around the text and can't be edited, e.g. the extension of a file whose name is being changed. An [error] is
 * told below the field. [onDone] is called by the keyboard's done key and by enter.
 */
@Composable
fun DialogTextField(
    state: TextFieldState,
    label: String,
    onDone: () -> Unit,
    modifier: Modifier = Modifier,
    before: String = "",
    after: String = "",
    error: String? = null,
) {
    val quiet = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = QUIET_ALPHA)
    val around = remember(before, after, quiet) { if (before.isEmpty() && after.isEmpty()) null else Around(before, after, quiet) }
    // a held delete key takes one character after the other, slowly
    SteadyDeleteInput {
        OutlinedTextField(
            state = state,
            label = { Text(label) },
            lineLimits = TextFieldLineLimits.MultiLine(maxHeightInLines = MAX_INPUT_LINES),
            inputTransformation = OneLine,
            outputTransformation = around,
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
            shape = ControlShape,
            isError = error != null,
            supportingText = error?.let { { Text(it) } },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            onKeyboardAction = { onDone() },
            modifier = modifier
                .fillMaxWidth()
                // the enter key of a keyboard confirms, it would start a new line otherwise
                .onPreviewKeyEvent { event ->
                    val isEnter = event.key == Key.Enter || event.key == Key.NumPadEnter
                    if (isEnter && event.type == KeyEventType.KeyDown) onDone()
                    isEnter
                },
        )
    }
}

/** Shows [before] and [after] around the text, in [color]. */
private data class Around(val before: String, val after: String, val color: Color) : OutputTransformation {
    override fun TextFieldBuffer.transformOutput() {
        if (after.isNotEmpty()) {
            val start = length
            append(after)
            addStyle(SpanStyle(color = color), start, length)
        }
        if (before.isNotEmpty()) {
            replace(0, 0, before)
            addStyle(SpanStyle(color = color), 0, before.length)
        }
    }
}

/** Keeps a text that wraps on one line all the same: line breaks, e.g. in pasted text, turn into spaces. */
private object OneLine : InputTransformation {
    override fun TextFieldBuffer.transformInput() {
        if (asCharSequence().none { it == '\n' || it == '\r' }) return
        for (index in 0 until length) if (charAt(index) == '\n' || charAt(index) == '\r') replace(index, index + 1, " ")
    }
}

/** A switch between a few [options] with short names, e.g. what part of a name to change. */
@Composable
fun <T> DialogSwitch(options: List<T>, selected: T, label: @Composable (T) -> String, onSelect: (T) -> Unit, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val design = LocalDesignColors.current
    Row(modifier.fillMaxWidth().clip(ControlShape).background(colors.surfaceContainerHighest).padding(3.dp).selectableGroup()) {
        options.forEach { option ->
            val isSelected = option == selected
            Row(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(11.dp))
                    .background(if (isSelected) design.signal else Color.Transparent)
                    .selectable(isSelected, role = Role.RadioButton) { onSelect(option) }
                    .heightIn(min = 42.dp)
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FittingLabel(label(option), MaterialTheme.typography.labelLarge, if (isSelected) design.onSignal else colors.onSurface)
            }
        }
    }
}

/** A key that opens something inside a dialog, e.g. a set of [DialogChips]. */
@Immutable
data class DialogTool<T>(val value: T, val icon: ImageVector, val label: String)

/** The [tools] side by side, each with its symbol above its name; the [open] one is framed in the accent. */
@Composable
fun <T> DialogTools(tools: List<DialogTool<T>>, open: T?, onOpenChange: (T?) -> Unit, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Row(modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        tools.forEach { tool ->
            val isOpen = tool.value == open
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(ControlShape)
                    .background(controlColor(isOpen))
                    .border(1.5.dp, if (isOpen) colors.primary else Color.Transparent, ControlShape)
                    .toggleable(isOpen, role = Role.Button) { onOpenChange(if (it) tool.value else null) }
                    .heightIn(min = 52.dp)
                    .padding(horizontal = 4.dp, vertical = 7.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp, Alignment.CenterVertically),
            ) {
                Icon(tool.icon, contentDescription = null, tint = colors.onSurface, modifier = Modifier.size(19.dp))
                FittingLabel(tool.label, MaterialTheme.typography.labelMedium, colors.onSurface)
            }
        }
    }
}

/**
 * Something to add or change with one tap. [isOn] is null for a chip that only does something, otherwise a further tap
 * takes it back.
 */
@Immutable
data class DialogChip(
    val label: String,
    val onClick: () -> Unit,
    val icon: ImageVector? = null,
    val isOn: Boolean? = null,
    val enabled: Boolean = true,
)

/** The [chips] one after the other, in as many lines as they need; those that are on are framed in the accent. */
@Composable
fun DialogChips(chips: List<DialogChip>, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    FlowRow(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        chips.forEach { chip ->
            val isOn = chip.isOn == true
            val shape = RoundedCornerShape(12.dp)
            Row(
                Modifier
                    .alpha(if (chip.enabled) 1f else CONTROL_DISABLED_ALPHA)
                    .clip(shape)
                    .background(controlColor(isOn))
                    .border(1.5.dp, if (isOn) colors.primary else Color.Transparent, shape)
                    .then(
                        if (chip.isOn == null) {
                            Modifier.clickable(enabled = chip.enabled, role = Role.Button, onClick = chip.onClick)
                        } else {
                            Modifier.toggleable(isOn, enabled = chip.enabled, role = Role.Checkbox) { chip.onClick() }
                        },
                    )
                    .heightIn(min = 42.dp)
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (chip.icon != null) Icon(chip.icon, contentDescription = null, tint = colors.onSurface, modifier = Modifier.size(15.dp))
                Text(chip.label, style = MaterialTheme.typography.labelLarge, color = colors.onSurface)
            }
        }
    }
}

/** A name on one line that gets smaller rather than being cut where a large font leaves it too little room. */
@Composable
private fun FittingLabel(text: String, style: TextStyle, color: Color) {
    Text(
        text,
        style = style,
        color = color,
        textAlign = TextAlign.Center,
        maxLines = 1,
        autoSize = TextAutoSize.StepBased(minFontSize = 8.sp, maxFontSize = style.fontSize, stepSize = 0.5.sp),
    )
}

@Composable
private fun controlColor(isOn: Boolean): Color {
    val colors = MaterialTheme.colorScheme
    return if (isOn) colors.primary.copy(alpha = ON_TINT_ALPHA).compositeOver(colors.surfaceContainerHigh) else colors.surfaceContainerHighest
}

private val ControlShape = RoundedCornerShape(14.dp)
private const val MAX_INPUT_LINES = 5
private const val ON_TINT_ALPHA = 0.16f
private const val CONTROL_DISABLED_ALPHA = 0.38f
private const val QUIET_ALPHA = 0.75f
