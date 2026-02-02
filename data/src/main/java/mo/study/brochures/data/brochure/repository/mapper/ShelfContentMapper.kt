package mo.study.brochures.data.brochure.repository.mapper

import mo.study.brochures.data.brochure.datasource.remote.model.ShelfBrochureApiModel
import mo.study.brochures.data.brochure.datasource.remote.model.ShelfContentApiModel
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.models.ContentType

fun ShelfContentApiModel.toDomainModel(fallbackId: String): Brochure? {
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

private fun ShelfBrochureApiModel.safeId(fallbackId: String): String {
    return contentId?.takeIf { it.isNotBlank() }
        ?: id?.toString()
        ?: fallbackId
}

private const val UNKNOWN_RETAILER = "Unknown retailer"
