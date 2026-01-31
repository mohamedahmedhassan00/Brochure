package mo.study.brochures.data.mapper

import mo.study.brochures.data.remote.model.ShelfBrochureContent
import mo.study.brochures.data.remote.model.ShelfContent
import mo.study.brochures.domain.models.Brochure
import mo.study.brochures.domain.models.ContentType

fun ShelfContent.toDomainModel(fallbackId: String): Brochure? {
    val type = ContentType.from(contentType) ?: return null
    val content = content ?: return null
    val retailerName = content.publisher?.name?.takeIf { it.isNotBlank() }
        ?: UNKNOWN_RETAILER
    return Brochure(
        id = content.safeId(fallbackId),
        title = content.title.orEmpty(),
        retailerName = retailerName,
        imageUrl = content.brochureImage?.takeIf { it.isNotBlank() },
        distanceKm = content.distance,
        contentType = type
    )
}

private fun ShelfBrochureContent.safeId(fallbackId: String): String {
    return contentId?.takeIf { it.isNotBlank() }
        ?: id?.toString()
        ?: fallbackId
}

private const val UNKNOWN_RETAILER = "Unknown retailer"
