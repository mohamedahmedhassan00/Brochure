package mo.study.brochures.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ShelfBrochureContent(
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
