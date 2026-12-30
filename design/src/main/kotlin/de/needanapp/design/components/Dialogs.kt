package de.needanapp.design.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.needanapp.design.R
import de.needanapp.design.myzel.ConfirmDialog as MyzelConfirmDialog
import de.needanapp.design.myzel.ContentDialog as MyzelContentDialog
import de.needanapp.design.myzel.InfoDialog as MyzelInfoDialog
import de.needanapp.design.myzel.RefreshBox as MyzelRefreshBox
import de.needanapp.design.myzel.TextInputDialog as MyzelTextInputDialog
import de.needanapp.design.theme.isMyzelDesign

/**
 * A short question with a confirming and a cancelling key. [isDestructive] colors the dialog in the error color, e.g.
 * for deleting. [icon] tells what happens, e.g. a bin, and stands above the title and on the confirming key. [caption]
 * says below the title what it is about, e.g. a file's name; [facts] are what helps to decide, e.g. how much is deleted.
 */
@Composable
fun ConfirmDialog(
    title: String,
    message: String?,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    isDestructive: Boolean = false,
    dismissLabel: String = stringResource(R.string.nd_cancel),
    icon: ImageVector? = null,
    caption: String? = null,
    facts: List<DialogFact> = emptyList(),
) {
    if (isMyzelDesign) return MyzelConfirmDialog(
        title = title,
        message = (listOfNotNull(caption, message) + facts.map { "${it.label}: ${it.value}" }).joinToString("\n").ifEmpty { null },
        confirmLabel = confirmLabel, onConfirm = onConfirm, onDismiss = onDismiss,
        isDestructive = isDestructive, dismissLabel = dismissLabel,
    )
    val confirm = {
        onDismiss()
        onConfirm()
    }
    SplitDialog(
        title = title,
        icon = icon ?: if (isDestructive) Icons.Outlined.WarningAmber else Icons.AutoMirrored.Outlined.HelpOutline,
        tone = if (isDestructive) DialogTone.DESTRUCTIVE else DialogTone.ACCENT,
        onDismiss = onDismiss,
        keys = listOf(cancelKey(dismissLabel, onDismiss), DialogKey(confirmLabel, icon ?: Icons.Filled.Check, confirm, isMain = true)),
        caption = caption,
        // beside facts the message goes below, across the dialog
        note = message.takeIf { facts.isNotEmpty() },
        content = when {
            facts.isNotEmpty() -> { { DialogFacts(facts) } }
            message != null -> { { Text(message) } }
            else -> null
        },
    )
}

/**
 * A dialog with its own [content], e.g. a small form or a list of details; the content scrolls when it gets long.
 * Unlike [ConfirmDialog], [onConfirm] does not close the dialog, so input can be checked first ([confirmEnabled]).
 * [extraLabel] adds a third key between cancelling and confirming, e.g. "Skip" besides "Overwrite" and "Cancel". A null
 * [dismissLabel] leaves out the cancelling key. [icon] stands above the title, [confirmIcon] and [extraIcon] on their
 * keys. [caption] says below the title what it is about, [note] below the content what else to know. [wide] gives the
 * content the dialog's whole width below the title, e.g. for a form of several fields.
 */
@Composable
fun ContentDialog(
    title: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmEnabled: Boolean = true,
    isDestructive: Boolean = false,
    dismissLabel: String? = stringResource(R.string.nd_cancel),
    extraLabel: String? = null,
    onExtra: () -> Unit = {},
    icon: ImageVector? = null,
    confirmIcon: ImageVector? = Icons.Filled.Check,
    extraIcon: ImageVector? = null,
    caption: String? = null,
    note: String? = null,
    wide: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (isMyzelDesign) return MyzelContentDialog(
        title = title, confirmLabel = confirmLabel, onConfirm = onConfirm, onDismiss = onDismiss,
        confirmEnabled = confirmEnabled, isDestructive = isDestructive, dismissLabel = dismissLabel,
        extraLabel = extraLabel, onExtra = onExtra, icon = icon,
        content = {
            caption?.let { Text(it, Modifier.padding(bottom = 8.dp)) }
            content()
            note?.let { Text(it, Modifier.padding(top = 8.dp)) }
        },
    )
    SplitDialog(
        title = title,
        icon = icon,
        tone = if (isDestructive) DialogTone.DESTRUCTIVE else DialogTone.ACCENT,
        onDismiss = onDismiss,
        keys = listOfNotNull(
            dismissLabel?.let { cancelKey(it, onDismiss) },
            extraLabel?.let { DialogKey(it, extraIcon, onExtra) },
            DialogKey(confirmLabel, confirmIcon, onConfirm, isMain = true, enabled = confirmEnabled),
        ),
        caption = caption,
        note = note,
        wide = wide,
        content = content,
    )
}

/**
 * Tells something and only needs an OK, e.g. a license text, with [icon] in quiet colors. Long [message]s take the whole
 * width and scroll inside the dialog; [confirmLabel] defaults to "OK".
 */
@Composable
fun InfoDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
    confirmLabel: String = stringResource(R.string.nd_ok),
    icon: ImageVector = Icons.Outlined.Info,
) {
    if (isMyzelDesign) return MyzelInfoDialog(
        title = title, message = message, onDismiss = onDismiss, confirmLabel = confirmLabel,
    )
    SplitDialog(
        title = title,
        icon = icon,
        tone = DialogTone.QUIET,
        onDismiss = onDismiss,
        keys = listOf(DialogKey(confirmLabel, Icons.Filled.Check, onDismiss, isMain = true)),
        wide = message.length > LONG_MESSAGE,
        content = { Text(message) },
    )
}

/**
 * A dialog without keys while something is under way, e.g. a vault that opens, with [icon] above its title; its owner
 * closes it when the work is done. Tapping beside it calls [onDismiss], which may well do nothing.
 */
@Composable
fun BusyDialog(
    title: String,
    onDismiss: () -> Unit = {},
    icon: ImageVector? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (isMyzelDesign) {
        AlertDialog(
            onDismissRequest = onDismiss,
            confirmButton = {},
            icon = icon?.let { { Icon(it, contentDescription = null) } },
            title = { Text(title) },
            text = { Column(content = content) },
            shape = MaterialTheme.shapes.extraLarge,
        )
        return
    }
    SplitDialog(title = title, icon = icon, tone = DialogTone.ACCENT, onDismiss = onDismiss, keys = emptyList(), content = content)
}

/**
 * How far a file on its way got, e.g. one being downloaded to open it: [title] with [icon] in a band at the top, the
 * [content] and a single key [cancelLabel] that stops it, in the middle of the screen.
 */
@Composable
fun ProgressDialog(
    title: String,
    cancelLabel: String,
    onCancel: () -> Unit,
    icon: ImageVector? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (isMyzelDesign) return MyzelContentDialog(
        title = title, confirmLabel = cancelLabel, onConfirm = onCancel, onDismiss = onCancel, dismissLabel = null, icon = icon, content = content,
    )
    DialogFrame(
        title = title,
        icon = icon,
        tone = DialogTone.ACCENT,
        onDismiss = onCancel,
        keys = listOf(DialogKey(cancelLabel, Icons.Rounded.Close, onCancel, isMain = true)),
        content = content,
    )
}

/**
 * Asks for one line of text, e.g. a name. [validate] returns an error message for invalid input, which keeps the
 * confirming key disabled. With [selectUntil] only the start of [initialValue] is selected, e.g. a file name without
 * its extension. [icon] tells what the text is for, e.g. a new folder, [caption] what it is about; [facts] are told
 * about the text as it is typed, e.g. its length. A long text wraps, so all of it shows.
 */
@Composable
fun TextInputDialog(
    title: String,
    label: String,
    initialValue: String,
    confirmLabel: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
    validate: (String) -> String? = { null },
    selectUntil: Int = initialValue.length,
    icon: ImageVector = Icons.Outlined.Edit,
    caption: String? = null,
    facts: @Composable (String) -> List<DialogFact> = { emptyList() },
) {
    if (isMyzelDesign) return MyzelTextInputDialog(
        title = title, label = label, initialValue = initialValue, confirmLabel = confirmLabel, onConfirm = onConfirm,
        onDismiss = onDismiss, validate = validate, selectUntil = selectUntil,
    )
    val state = rememberTextFieldState(initialValue, TextRange(0, selectUntil.coerceIn(0, initialValue.length)))
    val text = state.text.toString()
    val error = validate(text)
    val canConfirm = text.isNotBlank() && error == null
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    fun confirm() {
        if (canConfirm) {
            onDismiss()
            onConfirm(text.trim())
        }
    }

    SplitDialog(
        title = title,
        icon = icon,
        tone = DialogTone.ACCENT,
        onDismiss = onDismiss,
        keys = listOf(
            cancelKey(stringResource(R.string.nd_cancel), onDismiss),
            DialogKey(confirmLabel, Icons.Filled.Check, ::confirm, isMain = true, enabled = canConfirm),
        ),
        caption = caption,
        content = {
            // a held delete key takes one character after the other, slowly
            SteadyDeleteInput {
                OutlinedTextField(
                    state = state,
                    label = { Text(label) },
                    lineLimits = TextFieldLineLimits.MultiLine(maxHeightInLines = MAX_INPUT_LINES),
                    inputTransformation = OneLine,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                    shape = RoundedCornerShape(14.dp),
                    isError = error != null && text.isNotEmpty(),
                    supportingText = error?.takeIf { text.isNotEmpty() }?.let { { Text(it) } },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    onKeyboardAction = { confirm() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        // the enter key of a keyboard confirms, it would start a new line otherwise
                        .onPreviewKeyEvent { event ->
                            val isEnter = event.key == Key.Enter || event.key == Key.NumPadEnter
                            if (isEnter && event.type == KeyEventType.KeyDown) confirm()
                            isEnter
                        },
                )
            }
            val told = facts(text)
            if (told.isNotEmpty()) DialogFacts(told, Modifier.padding(top = 6.dp))
        },
    )
}

/** Keeps a text that wraps on one line all the same: line breaks, e.g. in pasted text, turn into spaces. */
private object OneLine : InputTransformation {
    override fun TextFieldBuffer.transformInput() {
        if (asCharSequence().none { it == '\n' || it == '\r' }) return
        for (index in 0 until length) if (charAt(index) == '\n' || charAt(index) == '\r') replace(index, index + 1, " ")
    }
}

private const val MAX_INPUT_LINES = 5

/** From this length on a message takes the dialog's whole width. */
private const val LONG_MESSAGE = 220

private fun cancelKey(label: String, onDismiss: () -> Unit) = DialogKey(label, Icons.Rounded.Close, onDismiss)

/**
 * Pull down to refresh around scrolling [content]; wraps Material's still experimental pull-to-refresh. The indicator
 * appears [indicatorTop] below the top, i.e. below an [AppScaffold] header, in the accent colors. Switching [enabled]
 * keeps the content as it is, including a gesture that is under way.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    indicatorTop: Dp = 0.dp,
    content: @Composable () -> Unit,
) {
    if (isMyzelDesign) return MyzelRefreshBox(
        isRefreshing = isRefreshing, onRefresh = onRefresh, modifier = modifier, enabled = enabled,
        indicatorTop = indicatorTop, content = content,
    )
    val state = rememberPullToRefreshState()
    Box(modifier.pullToRefresh(isRefreshing = isRefreshing, state = state, enabled = enabled, onRefresh = onRefresh)) {
        content()
        if (enabled || isRefreshing) {
            PullToRefreshDefaults.Indicator(
                state = state,
                isRefreshing = isRefreshing,
                modifier = Modifier.align(Alignment.TopCenter).padding(top = indicatorTop),
                // accent colors: Material's default container has the color of the cards it covers
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}
