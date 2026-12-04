package com.elizabethwhitebaker.prenatal

class InputState(
    // While there is the TextFieldState data type we could arguably put in here,
    // the Jetpack Compose design seems to prefer that this be immutable
    val inputText: String = ""
) : PageBlockState {

    override val description: String
        // Redundant, but this makes it work read-only via the Interface
        get() = inputText

}