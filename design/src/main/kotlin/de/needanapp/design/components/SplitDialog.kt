package de.needanapp.design.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import de.needanapp.design.theme.LocalDesignColors

/** A fact in a dialog: what it is and its value, e.g. "Files" and "216". [isWarning] paints the value in the error color. */
@Immutable
data class DialogFact(val label: String, val value: String, val isWarning: Boolean = false)

/** [facts] as lines, the label at the start and the value at the end, with fine lines between them. */
@Composable
fun DialogFacts(facts: List<DialogFact>, modifier: Modifier = Modifier) {
    val divider = LocalDesignColors.current.divider
    Column(modifier.fillMaxWidth()) {
        facts.forEachIndexed { index, fact ->
            if (index > 0) Box(Modifier.fillMaxWidth().height(1.dp).background(divider))
            Row(
                Modifier.fillMaxWidth().padding(vertical = 6.dp).semantics(mergeDescendants = true) {},
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(fact.label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.alignByBaseline())
                Text(
                    fact.value,
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold),
                    color = if (fact.isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(1f).alignByBaseline(),
                )
            }
        }
    }
}

/** A long value to compare letter by letter, e.g. a fingerprint: [label] above the [code] in a fixed font. */
@Composable
fun DialogCode(label: String, code: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth().semantics(mergeDescendants = true) {}) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            code,
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Medium, lineHeight = 18.sp),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

/** One of several answers in a dialog: [title] and what it leads to, [detail]. */
@Immutable
data class DialogOption<T>(val value: T, val title: String, val detail: String? = null, val enabled: Boolean = true)

/** The [options] as fields one below the other, the [selected] one framed in the accent. */
@Composable
fun <T> DialogOptions(options: List<DialogOption<T>>, selected: T, onSelect: (T) -> Unit, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(modifier.fillMaxWidth().selectableGroup(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        options.forEach { option ->
            val isSelected = option.value == selected
            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(FieldShape)
                    .background(if (isSelected) colors.primary.copy(alpha = TINT_ALPHA).compositeOver(colors.surfaceContainerHigh) else colors.surfaceContainerHighest)
                    .border(1.5.dp, if (isSelected) colors.primary else Color.Transparent, FieldShape)
                    .selectable(isSelected, enabled = option.enabled, role = Role.RadioButton) { onSelect(option.value) }
                    .heightIn(min = 48.dp)
                    .alpha(if (option.enabled) 1f else DISABLED_ALPHA)
                    .padding(horizontal = 11.dp, vertical = 7.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(option.title, style = MaterialTheme.typography.labelLarge, color = colors.onSurface)
                if (option.detail != null) {
                    Text(option.detail, style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace), color = colors.onSurfaceVariant)
                }
            }
        }
    }
}

/**
 * The frame of the needanapp dialogs: a card at the bottom, in reach of the thumb and above the keyboard, split in two.
 * At the start what it is about, [icon] in the dialog's [tone], [title] and [caption]; at the end the [content]; below
 * both the [note], with a warning sign if it [isWarning], and the [keys]. Where the title's longest word or the content would get too little room (narrow
 * window, large font) and for [wide] content such as a long form, the title goes above the content instead. Everything
 * but the keys scrolls when it gets long. A tap beside the card calls [onDismiss].
 */
@Composable
internal fun SplitDialog(
    title: String,
    icon: ImageVector?,
    tone: DialogTone,
    onDismiss: () -> Unit,
    keys: List<DialogKey>,
    caption: String? = null,
    note: String? = null,
    wide: Boolean = false,
    isWarning: Boolean = false,
    content: (@Composable ColumnScope.() -> Unit)?,
) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)) {
        Box(Modifier.fillMaxSize()) {
            // the card may lie anywhere in the full window, so taps beside it are ours to notice
            Box(Modifier.fillMaxSize().pointerInput(onDismiss) { detectTapGestures { onDismiss() } })
            SplitCard(
                title, icon, tone, keys, caption, note, wide, isWarning, content,
                Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(8.dp)
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    // a tap on the card itself does nothing
                    .pointerInput(Unit) { detectTapGestures {} },
            )
        }
    }
}

@Composable
private fun SplitCard(
    title: String,
    icon: ImageVector?,
    tone: DialogTone,
    keys: List<DialogKey>,
    caption: String?,
    note: String?,
    wide: Boolean,
    isWarning: Boolean,
    content: (@Composable ColumnScope.() -> Unit)?,
    modifier: Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val divider = LocalDesignColors.current.divider
    val body: @Composable ColumnScope.() -> Unit = {
        // the text style and color Material's dialogs give their text, which the content may rely on
        CompositionLocalProvider(LocalContentColor provides colors.onSurfaceVariant) {
            ProvideTextStyle(MaterialTheme.typography.bodyMedium) { content?.invoke(this) }
        }
    }
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = colors.surfaceContainerHigh,
        contentColor = colors.onSurface,
        border = BorderStroke(1.dp, divider),
        shadowElevation = 8.dp,
        modifier = modifier,
    ) {
        Column(Modifier.padding(start = 14.dp, end = 14.dp, top = 16.dp, bottom = 12.dp)) {
            Column(Modifier.weight(1f, fill = false).verticalScrollWithBar()) {
                BoxWithConstraints(Modifier.fillMaxWidth()) {
                    val start = startWidth(title, constraints.maxWidth)
                    if (content == null || wide || start == null) {
                        Column {
                            Row(verticalAlignment = if (caption == null) Alignment.CenterVertically else Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                if (icon != null) ToneTile(icon, tone)
                                Titles(title, caption, Modifier.weight(1f))
                            }
                            if (content != null) Column(Modifier.fillMaxWidth().padding(top = 14.dp), content = body)
                        }
                    } else {
                        val startDp = with(LocalDensity.current) { start.toDp() }
                        val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
                        Row(
                            Modifier.fillMaxWidth().drawBehind {
                                val x = (startDp + SIDE_GAP).toPx().let { if (isLtr) it else size.width - it }
                                drawLine(divider, Offset(x, 0f), Offset(x, size.height), 1.dp.toPx())
                            },
                        ) {
                            Column(Modifier.width(startDp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                if (icon != null) ToneTile(icon, tone)
                                Titles(title, caption)
                            }
                            Column(Modifier.weight(1f).padding(start = SIDE_GAP * 2), content = body)
                        }
                    }
                }
                if (note != null) {
                    Row(Modifier.padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (isWarning) Icon(Icons.Outlined.WarningAmber, contentDescription = null, tint = colors.error, modifier = Modifier.size(18.dp))
                        Text(note, style = MaterialTheme.typography.bodySmall, color = if (isWarning) colors.onSurface else colors.onSurfaceVariant)
                    }
                }
            }
            if (keys.isNotEmpty()) {
                Spacer(Modifier.height(14.dp))
                DialogKeys(keys, tone)
            }
        }
    }
}

/**
 * How wide the start side is in a card of [width] pixels: as the longest word of [title] needs, within bounds, so that
 * no word breaks. Null where that would leave the content too little room.
 */
@Composable
private fun startWidth(title: String, width: Int): Int? {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val style = titleStyle()
    return remember(title, width, density, style) {
        with(density) {
            // Android doesn't break a word at its hyphen
            val word = title.split(' ').maxOf { measurer.measure(it, style, softWrap = false).size.width } + SLACK_PX
            val start = maxOf(word, START_WIDTH.roundToPx())
            val end = width - start - (SIDE_GAP * 2).roundToPx()
            start.takeIf { word <= width * MAX_START_SHARE && end >= CONTENT_MIN_WIDTH.toPx() * fontScale.coerceAtLeast(1f) }
        }
    }
}

@Composable
private fun titleStyle() = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, lineHeight = 22.sp, letterSpacing = (-0.2).sp, fontWeight = FontWeight.SemiBold)

@Composable
private fun Titles(title: String, caption: String?, modifier: Modifier = Modifier) {
    Column(modifier.semantics(mergeDescendants = true) { heading() }, verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, style = titleStyle())
        if (caption != null) Text(caption, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** The dialog's symbol on a rounded tile in the color of its [tone]. */
@Composable
private fun ToneTile(icon: ImageVector, tone: DialogTone) {
    val colors = MaterialTheme.colorScheme
    val (tile, tint) = when (tone) {
        DialogTone.DESTRUCTIVE -> colors.errorContainer to colors.onErrorContainer
        DialogTone.ACCENT -> colors.primaryContainer to colors.onPrimaryContainer
        DialogTone.QUIET -> colors.secondaryContainer to colors.onSecondaryContainer
    }
    Box(Modifier.size(46.dp).background(tile, FieldShape), contentAlignment = Alignment.Center) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(25.dp))
    }
}

/**
 * The keys side by side, equally wide where the labels allow it. Labels are never cut short: keys that don't fit leave
 * out their symbols, and if that is not enough either, they lie one above the other, the main one on top.
 */
@Composable
private fun DialogKeys(keys: List<DialogKey>, tone: DialogTone) {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val style = keyStyle()
    val widths = remember(keys.map { it.label }, style, density) { keys.map { measurer.measure(it.label, style).size.width } }
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val padding = with(density) { (KEY_PADDING * 2).roundToPx() } + SLACK_PX
        val iconRoom = with(density) { (KEY_ICON + KEY_ICON_GAP).roundToPx() }
        val gaps = with(density) { KEY_GAP.roundToPx() } * (keys.size - 1)
        val withIcons = keys.mapIndexed { i, key -> widths[i] + padding + if (key.icon != null) iconRoom else 0 }
        val without = widths.map { it + padding }
        val need = listOf(withIcons, without).firstOrNull { it.sum() + gaps <= constraints.maxWidth }
        if (need == null) {
            Column(verticalArrangement = Arrangement.spacedBy(KEY_GAP)) {
                keys.asReversed().forEach { Key(it, keys.size > 1, tone, showIcon = true, Modifier.fillMaxWidth()) }
            }
        } else {
            val equal = need.max() * keys.size + gaps <= constraints.maxWidth
            // as high as a label in a large font needs
            Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(KEY_GAP)) {
                keys.forEachIndexed { i, key ->
                    Key(key, keys.size > 1, tone, showIcon = need === withIcons, Modifier.weight(if (equal) 1f else need[i].toFloat()).fillMaxHeight())
                }
            }
        }
    }
}

/** [fillsMain]: a single key is just the way out, there is nothing to choose between. */
@Composable
private fun Key(key: DialogKey, fillsMain: Boolean, tone: DialogTone, showIcon: Boolean, modifier: Modifier) {
    val colors = MaterialTheme.colorScheme
    val design = LocalDesignColors.current
    val (background, color) = when {
        !key.isMain || !fillsMain -> colors.surfaceContainerHighest to colors.onSurface
        tone == DialogTone.DESTRUCTIVE -> colors.error to colors.onError
        else -> design.signal to design.onSignal
    }
    Row(
        modifier
            .heightIn(min = 52.dp)
            .alpha(if (key.enabled) 1f else DISABLED_ALPHA)
            .clip(FieldShape)
            .background(background)
            .clickable(enabled = key.enabled, role = Role.Button, onClick = key.onClick)
            .padding(horizontal = KEY_PADDING),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (showIcon && key.icon != null) {
            Icon(key.icon, contentDescription = null, tint = color, modifier = Modifier.size(KEY_ICON))
            Spacer(Modifier.width(KEY_ICON_GAP))
        }
        Text(key.label, style = keyStyle(), color = color, textAlign = TextAlign.Center)
    }
}

@Composable
private fun keyStyle() = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)

private val FieldShape = RoundedCornerShape(14.dp)
private val START_WIDTH = 112.dp
private val CONTENT_MIN_WIDTH = 150.dp

/** How far each side keeps from the line between them. */
private val SIDE_GAP = 12.dp
private val KEY_GAP = 8.dp
private val KEY_PADDING = 10.dp
private val KEY_ICON = 19.dp
private val KEY_ICON_GAP = 8.dp
private const val MAX_START_SHARE = 0.45f
private const val TINT_ALPHA = 0.16f

/** A little more room than the measured text, so rounding never costs its last letter. */
private const val SLACK_PX = 4
private const val DISABLED_ALPHA = 0.38f
