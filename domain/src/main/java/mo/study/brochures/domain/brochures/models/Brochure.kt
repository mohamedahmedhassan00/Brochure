package mo.study.brochures.domain.brochures.models

data class Brochure(
    val id: String,
    val title: String,
    val retailerName: String,
    val imageUrl: String?,
    val distanceKm: Double?,
    val contentType: ContentType
) {
    val isPremium: Boolean
        get() = contentType == ContentType.BROCHURE_PREMIUM
}

enum class ContentType {
    BROCHURE,
    BROCHURE_PREMIUM;

    companion object {
        fun from(raw: String?): ContentType? = when (raw) {
            "brochure" -> BROCHURE
            "brochurePremium" -> BROCHURE_PREMIUM
            else -> null
        }
    }
}
