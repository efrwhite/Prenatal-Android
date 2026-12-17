package com.elizabethwhitebaker.prenatal.session

import com.elizabethwhitebaker.prenatal.session.serializers.SessionSerializer
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class, ExperimentalSerializationApi::class)
@Serializable(SessionSerializer::class)
@KeepGeneratedSerializer
data class Session(
    val uuid: Uuid,
    val title: String,
    @SerialName(SessionSerializer.PAGES_SERIAL_NAME) // Redundant in theory, but ensures consistency
    val pages: List<SessionPage>
)