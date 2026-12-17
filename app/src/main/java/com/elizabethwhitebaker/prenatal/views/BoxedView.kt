package com.elizabethwhitebaker.prenatal.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elizabethwhitebaker.prenatal.session.PageBlock

@Composable
fun BoxedView(boxedBlock: PageBlock.BoxedBlock) {
    // TODO This is copied nearly verbatim from SessionView; can we modularize it?
    Column(
        // I believe a fixed-width gap is necessary given everything surrounding
        // Arbitrary value copied from an iOS default margin; likely could be changed
        // TODO This _has_ to account for display scaling...
        modifier = Modifier.background(boxedBlock.backgroundColor, RoundedCornerShape(8.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Render any inner blocks this block has defined
        boxedBlock.elements.forEach { block ->
            PageBlockView(block)
        }
    }
}