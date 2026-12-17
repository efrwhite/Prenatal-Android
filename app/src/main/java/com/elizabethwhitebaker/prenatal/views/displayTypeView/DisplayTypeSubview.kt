package com.elizabethwhitebaker.prenatal.views.displayTypeView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.elizabethwhitebaker.prenatal.session.displayType.DisplayType
import com.elizabethwhitebaker.prenatal.session.displayType.DisplayTypeMode

@Composable
fun DisplayTypeSubview(
    displayType: DisplayType,
    content: @Composable () -> Unit
) {
    when (displayType.mode) {
        DisplayTypeMode.SINGLE_ROW -> {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                content()
            }
        }

        else -> {
            Row(
                // 10dp is an arbitrary figure here; just ensures the buttons don't touch
                // TODO This _has_ to account for display scaling...
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                // Should avoid images being off-center from text
                verticalAlignment = Alignment.CenterVertically
            ) {
                content()
            }
        }
    }
}