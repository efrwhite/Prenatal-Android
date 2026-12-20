package com.elizabethwhitebaker.prenatal.session.displayType

import com.elizabethwhitebaker.prenatal.session.serializers.DisplayTypeSerializer
import kotlinx.serialization.Serializable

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