package com.elizabethwhitebaker.prenatal.session.displayType

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable(DisplayTypeSerializer::class)
data class DisplayType(
    val mode: DisplayTypeMode,
    val columns: Int?,
    val rows: Int?
) {
    // Necessary for serializer, which is necessary to specify a deserializer
    override fun toString(): String = when (mode) {
        DisplayTypeMode.TABLE -> "${rows}x${columns}table"
        else -> mode.serialName
    }
}

object DisplayTypeSerializer : KSerializer<DisplayType> {
    // The serialNames of descriptors must be unique
    override val descriptor: SerialDescriptor = SerialDescriptor(
        "displayType",
        String.serializer().descriptor
    )

    // Converts the original class to the surrogate representation
    // Not actually used by this app, but needs to be implemented for it to compile
    override fun serialize(encoder: Encoder, value: DisplayType) {
        val surrogate = value.toString()

        encoder.encodeSerializableValue(String.serializer(), surrogate)
    }

    // Converts the surrogate representation back to the original class
    override fun deserialize(decoder: Decoder): DisplayType {
        val surrogate = decoder.decodeSerializableValue(String.serializer())

        // We can directly look up enum cases by the surrogate, thanks to a companion object on the enum
        val mode = DisplayTypeMode.fromSerialName(surrogate)
        if (mode == DisplayTypeMode.TABLE) {
            // While the type is used, it isn't something intended to be denoted directly in the JSON...
            throw IllegalArgumentException("\"Table\" DisplayType cannot be directly used!")
        } else if (mode != null) {
            // This accounts for any valid non-table case, and can be returned as-is
            return DisplayType(mode, null, null)
        } else {
            // Test for a table String
            // Format is "NxNtable", so ensure 'x' and "table" are present
            require(surrogate.endsWith("table") && surrogate.contains('x', false))

            val split = surrogate.removeSuffix("table").split('x')
            // There should only be one 'x' and therefore two numbers
            require(split.size == 2)

            // If these fail, an exception will be thrown out of the parser entirely
            val columns = split[0].toInt()
            val rows = split[1].toInt()
            // Int values parsed, but need to validate they're sensible
            require(columns > 0 && rows > 0)

            // Everything succeeded, so return the found table values
            return DisplayType(DisplayTypeMode.TABLE, columns, rows)
        }
    }
}