package com.elizabethwhitebaker.prenatal.views.displayTypeView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.GridTrackSize
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elizabethwhitebaker.prenatal.session.displayType.DisplayType
import com.elizabethwhitebaker.prenatal.session.displayType.DisplayTypeMode

@Composable
fun DisplayTypeView(
    displayType: DisplayType,
    content: @Composable (modifier: Modifier) -> Unit
) {
    when (displayType.mode) {
        DisplayTypeMode.SINGLE_ROW -> {
            Row(
                // 10dp is an arbitrary figure here; just ensures the buttons don't touch
                // TODO this _has_ to account for display scaling...
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                // Makes the Row as tall as its naturally-tallest element
                modifier = Modifier.height(IntrinsicSize.Max)
            ) {
                // Makes each element the same width and height within the Row,
                // based on the screen width and the height of the naturally-tallest element
                content(Modifier.weight(1f).fillMaxHeight())
            }
        }

        DisplayTypeMode.SINGLE_COLUMN -> {
            Column(
                // 10dp is an arbitrary figure here; just ensures the buttons don't touch
                // TODO this _has_ to account for display scaling...
                verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
                // Makes the Column as wide as its naturally-widest element
                // Modify to change element width, remove to make as wide as possible
                modifier = Modifier.width(IntrinsicSize.Max)
            ) {
                content(Modifier.fillMaxWidth())
            }
        }

        DisplayTypeMode.WRAPPED_ROW -> {
            FlowRow(
                // 10dp is an arbitrary figure here; just ensures the buttons don't touch
                // TODO this _has_ to account for display scaling...
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
            ) {
                content(Modifier)
            }
        }

        DisplayTypeMode.TABLE -> {
            Grid(
                config = {
                    // Columns and rows should never be undefined here
                    repeat(displayType.columns!!) {
                        column(1.fr)
                    }
                    repeat(displayType.rows!!) {
                        row(GridTrackSize.Auto)
                    }
                }
            ) {
                // Items are left-aligned by default, which makes them ridiculously offset
                // Max width makes them at least equally sized, even it if's a little bit awkward
                content(Modifier.fillMaxWidth())
                // Alignment can be specified, but I don't know how you'd make them equally-but-not-max sized
                //content(Modifier.gridItem(alignment = Alignment.Center))
            }
        }
    }
}