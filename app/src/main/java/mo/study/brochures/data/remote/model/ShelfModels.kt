package mo.study.brochures.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mo.study.brochures.data.remote.ShelfContentSerializer

@Serializable
data class ShelfResponse(
    @SerialName("_embedded") val embedded: ShelfEmbedded = ShelfEmbedded()
)

@Serializable
data class ShelfEmbedded(
    val contents: List<ShelfContent> = emptyList()
)

@Serializable(with = ShelfContentSerializer::class)
data class ShelfContent(
    val contentType: String? = null,
    val content: ShelfBrochureContent? = null
)
