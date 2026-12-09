package com.elizabethwhitebaker.prenatal.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.elizabethwhitebaker.prenatal.session.PageBlock

// This is stupid simple, and could go in PageBlockView if it ever incorporates a viewModel reference
@Composable
fun NavigationButtonView(
    navigationButton: PageBlock.NavigationButtonBlock,
    viewModel: SessionViewModel = viewModel()
) {
    Button(
        onClick = { viewModel.goToPage(navigationButton.destination) },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(navigationButton.text)
    }
}