package com.elizabethwhitebaker.prenatal.session.serializers

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.toColorInt
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

object ColorSerializer : KSerializer<Color> {
    // The serialNames of descriptors must be unique
    override val descriptor: SerialDescriptor = SerialDescriptor(
        "color",
        String.serializer().descriptor
    )

    // Converts the original class to the surrogate representation
    // Not actually used by this app, but needs to be implemented for it to compile
    override fun serialize(encoder: Encoder, value: Color) {
        // Converts the Compose Color to an ARGB color Int
        val intColor = value.toArgb()
        // Formats the color Int as six hex digits, with a leading #
        val surrogate = "#%06X".format((0xFFFFFF and intColor))

        encoder.encodeSerializableValue(String.serializer(), surrogate)
    }

    // Converts the surrogate representation back to the original class
    override fun deserialize(decoder: Decoder): Color {
        val surrogate = decoder.decodeSerializableValue(String.serializer())

        // Converts the input String to an ARGB color Int, then to a Compose Color
        return Color(surrogate.toColorInt())
    }
}