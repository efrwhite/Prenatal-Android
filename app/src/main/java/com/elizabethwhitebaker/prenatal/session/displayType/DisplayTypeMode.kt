package com.elizabethwhitebaker.prenatal.session.displayType

// Using an associated value rather than an annotation because this isn't directly deserialized
enum class DisplayTypeMode(val serialName: String) {
    SINGLE_ROW("singleRow"),
    SINGLE_COLUMN("singleColumn"),
    WRAPPED_ROW("wrappedRow"),
    TABLE("table");

    // Enables lookup by associated value, which is not a default feature
    companion object {
        fun fromSerialName(name: String): DisplayTypeMode? =
            entries.find { it.serialName == name }
    }
}