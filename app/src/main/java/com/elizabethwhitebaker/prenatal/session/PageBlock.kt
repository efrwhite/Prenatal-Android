package com.elizabethwhitebaker.prenatal.session

import androidx.compose.ui.graphics.Color
import com.elizabethwhitebaker.prenatal.session.displayType.DisplayType
import com.elizabethwhitebaker.prenatal.session.serializers.ColorSerializer
import com.elizabethwhitebaker.prenatal.session.serializers.SessionSerializer
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonClassDiscriminator(SessionSerializer.BLOCK_DISCRIMINATOR)
sealed class PageBlock {
    @Serializable
    @SerialName("text")
    data class TextBlock(val data: String) : PageBlock()

    @Serializable
    @SerialName("title")
    data class TitleBlock(val data: String) : PageBlock()

    @Serializable
    @SerialName("image")
    data class ImageBlock(val name: String) : PageBlock()

    @Serializable
    @SerialName("list")
    data class ListBlock(val type: ListType, val elements: List<PageBlock>) : PageBlock()

    @Serializable
    @SerialName("horizontalRule")
    data object HorizontalRuleBlock : PageBlock()

    @Serializable
    @SerialName("boxed")
    data class BoxedBlock(
        // Color does not have a default serialization implementation, so have to specify
        @Serializable(ColorSerializer::class)
        val backgroundColor: Color,
        val elements: List<PageBlock>
    ) : PageBlock()

    @Serializable
    @SerialName("chips")
    data class ChipsBlock(
        val savedName: String,
        val displayType: DisplayType,
        val choices: List<String>,
        val multiSelect: Boolean
    ) : PageBlock()

    @Serializable
    @SerialName("accordion")
    data class AccordionBlock(
        val displayType: DisplayType,
        val choices: List<AccordionChoice>,
        val defaultElements: List<PageBlock>
    ) : PageBlock()

    @Serializable
    @SerialName("input")
    // TODO is size a String, though?
    data class InputBlock(val size: String, val savedName: String, val watermark: String) : PageBlock()

    @Serializable
    @SerialName("navigationButton")
    data class NavigationButtonBlock(val text: String, val destination: Int) : PageBlock()

    @Serializable
    @SerialName("showIfSaved")
    data class ShowIfSavedBlock(val check: List<String>, val elements: List<PageBlock>) :
        PageBlock()
}