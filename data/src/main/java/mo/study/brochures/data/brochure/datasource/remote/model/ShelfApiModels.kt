@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)

package mo.study.brochures.data.brochure.datasource.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mo.study.brochures.data.brochure.datasource.remote.ShelfContentSerializer

@Serializable
data class ShelfApiModel(
    @SerialName("_embedded") val embedded: ShelfEmbeddedApiModel = ShelfEmbeddedApiModel()
)

@Serializable
data class ShelfEmbeddedApiModel(
    val contents: List<ShelfContentApiModel> = emptyList()
)

@Serializable(with = ShelfContentSerializer::class)
data class ShelfContentApiModel(
    val contentType: String? = null,
    val content: ShelfBrochureApiModel? = null
)
