package com.elizabethwhitebaker.prenatal.views

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.elizabethwhitebaker.prenatal.session.AccordionChoice
import com.elizabethwhitebaker.prenatal.session.PageBlock
import com.elizabethwhitebaker.prenatal.views.displayTypeView.DisplayTypeSubview
import com.elizabethwhitebaker.prenatal.views.displayTypeView.DisplayTypeView

@Composable
fun AccordionView(
    accordionBlock: PageBlock.AccordionBlock
) {
    var currentChoice: AccordionChoice? by remember { mutableStateOf(null) }

    DisplayTypeView(accordionBlock.displayType) { modifier ->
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
                modifier = modifier
            ) {
                DisplayTypeSubview(accordionBlock.displayType) {
                    Text("TODO")
                    //Spacer(modifier = Modifier.weight(1f))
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
    val spacingValue = 16.dp

    Spacer(modifier = Modifier.height(spacingValue))

    // TODO This is incredibly similar to SessionView; can we modularize it?
    for (element in currentChoice?.elements ?: accordionBlock.defaultElements) {
        PageBlockView(element)
        Spacer(modifier = Modifier.height(spacingValue))
    }
}