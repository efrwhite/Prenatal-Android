package com.elizabethwhitebaker.prenatal.views

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.elizabethwhitebaker.prenatal.InputState
import com.elizabethwhitebaker.prenatal.session.PageBlock
import kotlinx.coroutines.flow.collectLatest

@Composable
fun InputView(
    inputBlock: PageBlock.InputBlock,
    viewModel: SessionViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val blockState: InputState? = uiState.blockStates[inputBlock.savedName] as? InputState

    // This remembers what is entered up until the page is navigated away from
    // Using it directly instead of in InputState so that stays immutable
    val textInputState = rememberTextFieldState()

    // No need to set a state object if one doesn't already exist, since there's no default text
    if (blockState != null) {
        // Maintains entered text (if already entered) across page changes
        textInputState.setTextAndPlaceCursorAtEnd(blockState.inputText)
    }

    // TODO Make this respect the size property of the block, somehow
    // TODO Should this stretch to width?
    TextField(
        state = textInputState,
        label = { Text(inputBlock.watermark) }
    )

    LaunchedEffect(textInputState) {
        snapshotFlow { textInputState.text.toString() }.collectLatest {
            // Whenever the input is changed, it's saved into the block state
            // This works even if you type and immediately press skip or save
            // TODO Could remove (would need a new function) if empty, but is that worth doing here...?
            viewModel.setBlockState(inputBlock.savedName, InputState(it))
        }
    }
}