@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)

package mo.study.brochures.data.brochure.datasource.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ShelfBrochureApiModel(
    val id: Long? = null,
    val contentId: String? = null,
    val title: String? = null,
    val brochureImage: String? = null,
    val publisher: ShelfPublisher? = null,
    val distance: Double? = null
)

@Serializable
data class ShelfPublisher(
    val name: String? = null
)
