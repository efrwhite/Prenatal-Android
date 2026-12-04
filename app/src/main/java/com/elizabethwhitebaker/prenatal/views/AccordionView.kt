package com.elizabethwhitebaker.prenatal.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.elizabethwhitebaker.prenatal.session.AccordionChoice
import com.elizabethwhitebaker.prenatal.session.PageBlock

@Composable
fun AccordionView(
    accordionBlock: PageBlock.AccordionBlock
) {
    var currentChoice: AccordionChoice? by remember { mutableStateOf(null) }

    Row(
        // 10dp is an arbitrary figure here; just ensures the buttons don't touch
        // TODO this _has_ to account for display scaling...
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        // Makes the Row as tall as its naturally-tallest element
        modifier = Modifier.height(IntrinsicSize.Max)
    ) {
        for (choice in accordionBlock.choices) {
            FilledTonalToggleButton(
                checked = currentChoice == choice,
                onCheckedChange = {
                    currentChoice = if (currentChoice == choice) {
                        null
                    } else {
                        choice
                    }
                },
                // Makes each element fill the entire Row height (the height of the naturally-tallest element)
                modifier = Modifier.weight(1f).fillMaxHeight()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("TODO")
                    Text(
                        choice.label,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    // Spacer between the choices and information
    // Arbitrary value copied from an iOS default margin; likely could be changed
    // TODO This _has_ to account for display scaling...
    Spacer(modifier = Modifier.height(16.dp))

    for (element in currentChoice?.elements?:accordionBlock.defaultElements) {
        PageBlockView(element)
    }
}