package de.needanapp.design.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import de.needanapp.design.theme.emphasizedSpec

/**
 * Chips side by side in a line that scrolls sideways, e.g. filters, places or the sheets of a table, each made by
 * [chip] (usually a FilterChip, rounded by the theme). The line starts at [initialIndex], e.g. the chosen place far
 * to the right, and runs to the screen's edges while its first and last chip keep the usual 16 dp.
 */
@Composable
fun <T> ChipRow(entries: List<T>, modifier: Modifier = Modifier, initialIndex: Int = 0, chip: @Composable (T) -> Unit) {
    LazyRow(
        state = rememberLazyListState(initialFirstVisibleItemIndex = initialIndex.coerceIn(0, maxOf(entries.size - 1, 0))),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(entries) { chip(it) }
    }
}

/**
 * A tab or place as a chip, e.g. in a line of [ChipRow]: [label] with an optional [icon], the [selected] one in the
 * look of a chosen FilterChip. Beside [onClick], a long press runs [onLongClick], e.g. a card with more about the tab;
 * [onClickLabel] and [onLongClickLabel] name them for TalkBack, e.g. when a tap on the shown tab opens that card.
 * In a [TabChipRow] the row's sliding band is the fill of the selected one.
 */
@Composable
fun TabChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    onLongClick: (() -> Unit)? = null,
    onLongClickLabel: String? = null,
    onClickLabel: String? = null,
) {
    val haptics = LocalHapticFeedback.current
    // the chip shows the presses, the layer above it takes them, long ones included
    val interactions = remember { MutableInteractionSource() }
    val leadingIcon: (@Composable () -> Unit)? = icon?.let { { Icon(it, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) } }
    Box(modifier) {
        if (LocalTabBand.current) {
            // the row's band is the fill; text and outline change over while it slides here or away
            val shown by animateFloatAsState(if (selected) 1f else 0f, emphasizedSpec(), label = "tab")
            // the roles of a FilterChip: unselected on the surface, selected on the band (secondary container)
            val colors = MaterialTheme.colorScheme
            val text = lerp(colors.onSurfaceVariant, colors.onSecondaryContainer, shown)
            val outline = colors.outlineVariant
            FilterChip(
                selected = selected,
                onClick = onClick,
                label = { Text(label, maxLines = 1) },
                leadingIcon = leadingIcon,
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color.Transparent,
                    labelColor = text,
                    selectedLabelColor = text,
                    iconColor = text,
                    selectedLeadingIconColor = text,
                ),
                border = BorderStroke(1.dp, outline.copy(alpha = outline.alpha * (1f - shown))),
                interactionSource = interactions,
                modifier = Modifier.clearAndSetSemantics { },
            )
        } else {
            FilterChip(
                selected = selected,
                onClick = onClick,
                label = { Text(label, maxLines = 1) },
                leadingIcon = leadingIcon,
                interactionSource = interactions,
                modifier = Modifier.clearAndSetSemantics { },
            )
        }
        Box(
            Modifier
                .matchParentSize()
                .combinedClickable(
                    interactionSource = interactions,
                    indication = null,
                    role = Role.Tab,
                    onClickLabel = onClickLabel,
                    onLongClickLabel = onLongClickLabel,
                    onLongClick = onLongClick?.let {
                        {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            it()
                        }
                    },
                    onClick = onClick,
                )
                .semantics {
                    contentDescription = label
                    this.selected = selected
                },
        )
    }
}
