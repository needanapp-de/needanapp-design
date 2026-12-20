package de.needanapp.design.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListLayoutInfo
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import de.needanapp.design.theme.emphasizedSpec
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/** Inside a [TabChipRow] the chips leave their fill to the row's band. */
internal val LocalTabBand = staticCompositionLocalOf { false }

/**
 * Where a [TabChipRow] stands: how far it is scrolled and which chip its band marks. It may live longer than the row,
 * e.g. while one page after another shows the line, so the band still slides from the tab chosen before.
 */
@Stable
class TabChipRowState {
    val listState = LazyListState()

    // the chip the band marks or is on its way to; -1 before the row was first shown
    internal var target by mutableIntStateOf(-1)
    internal val progress = Animatable(1f)

    // where the band set out, in pixels from the row's start, and a chip seen then, to follow the row's scrolling
    private var fromStart = 0f
    private var fromEnd = 0f
    private var anchorIndex = -1
    private var anchorOffset = 0

    /** The band slides to [index] and the row scrolls it into view, [margin] pixels clear of its edges. */
    internal suspend fun moveTo(index: Int, spec: AnimationSpec<Float>, margin: Float) = coroutineScope {
        if (index == target) return@coroutineScope
        val info = listState.layoutInfo
        // it sets out from where it is now, also when it is still on its way
        val now = bandSpan(info)
        val anchor = info.visibleItemsInfo.firstOrNull()
        target = index
        if (now == null || anchor == null) {
            progress.snapTo(1f)
        } else {
            fromStart = now.first
            fromEnd = now.second
            anchorIndex = anchor.index
            anchorOffset = anchor.offset
            launch {
                progress.snapTo(0f)
                progress.animateTo(1f, spec)
            }
        }
        launch { bringIntoView(index, margin, spec) }
    }

    private suspend fun bringIntoView(index: Int, margin: Float, spec: AnimationSpec<Float>) {
        val info = listState.layoutInfo
        val item = info.visibleItemsInfo.firstOrNull { it.index == index }
        if (item == null) {
            listState.animateScrollToItem(index)
            return
        }
        val start = (item.offset - info.viewportStartOffset).toFloat()
        val end = start + item.size
        val width = info.viewportSize.width.toFloat()
        val by = when {
            start < margin -> start - margin
            end > width - margin -> minOf(end - (width - margin), start - margin)
            else -> 0f
        }
        if (by != 0f) listState.animateScrollBy(by, spec)
    }

    /** Where the band is drawn now, from the row's start; null while there is nothing to mark. */
    private fun bandSpan(info: LazyListLayoutInfo): Pair<Float, Float>? {
        val to = chipSpan(info, target) ?: return null
        val p = progress.value
        if (p >= 1f) return to
        val shift = info.visibleItemsInfo.firstOrNull { it.index == anchorIndex }?.let { it.offset - anchorOffset } ?: 0
        return lerp(fromStart + shift, to.first, p) to lerp(fromEnd + shift, to.second, p)
    }

    internal fun DrawScope.drawBand(color: Color, shape: Shape, height: Float) {
        val (start, end) = bandSpan(listState.layoutInfo) ?: return
        val left = if (layoutDirection == LayoutDirection.Rtl) size.width - end else start
        val outline = shape.createOutline(Size(end - start, height), layoutDirection, this)
        translate(left, (size.height - height) / 2) { drawOutline(outline, color) }
    }
}

@Composable
fun rememberTabChipRowState(): TabChipRowState = remember { TabChipRowState() }

/**
 * Tabs as chips in a line that scrolls sideways, [content] usually [TabChip]s. The [selected] one is marked by a band
 * that slides over from the chip marked before, the chips themselves stay as they are; the line scrolls the marked
 * chip into view. [state] can live longer than the line, see [TabChipRowState].
 */
@Composable
fun TabChipRow(
    selected: Int,
    modifier: Modifier = Modifier,
    state: TabChipRowState = rememberTabChipRowState(),
    content: LazyListScope.() -> Unit,
) {
    // shown the first time, the band is already in place
    if (state.target < 0) state.target = selected
    // the fill of a selected FilterChip
    val color = MaterialTheme.colorScheme.secondaryContainer
    val shape = FilterChipDefaults.shape
    val spec = emphasizedSpec<Float>()
    val density = LocalDensity.current
    val margin = with(density) { RowPadding.toPx() }
    val height = with(density) { FilterChipDefaults.Height.toPx() }
    LaunchedEffect(state, selected) { state.moveTo(selected, spec, margin) }
    CompositionLocalProvider(LocalTabBand provides true) {
        LazyRow(
            state = state.listState,
            modifier = modifier.fillMaxWidth().drawBehind { with(state) { drawBand(color, shape, height) } },
            contentPadding = PaddingValues(horizontal = RowPadding),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            content = content,
        )
    }
}

private val RowPadding = 16.dp

/** Where chip [index] lies, in pixels from the row's start; one scrolled out of sight is taken to lie just beyond it. */
private fun chipSpan(info: LazyListLayoutInfo, index: Int): Pair<Float, Float>? {
    val visible = info.visibleItemsInfo
    if (index < 0 || visible.isEmpty()) return null
    val origin = info.viewportStartOffset
    visible.firstOrNull { it.index == index }?.let { item ->
        val start = (item.offset - origin).toFloat()
        return start to start + item.size
    }
    val size = visible.map { it.size }.average().toFloat()
    return if (index < visible.first().index) {
        val end = (visible.first().offset - origin - info.mainAxisItemSpacing).toFloat()
        end - size to end
    } else {
        val start = (visible.last().offset + visible.last().size - origin + info.mainAxisItemSpacing).toFloat()
        start to start + size
    }
}
