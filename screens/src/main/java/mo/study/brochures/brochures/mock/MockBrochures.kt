package mo.study.brochures.brochures.mock

import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.models.ContentType

val mockBrochures = listOf(
    Brochure(
        id = "b1",
        title = "Weekly Deals",
        retailerName = "SuperMart",
        imageUrl = "https://content-media.bonial.biz/330dfb5c-b903-4fd4-9ae0-b196e0285e82/preview.jpg",
        distanceKm = 1.2,
        contentType = ContentType.BROCHURE
    ),
    Brochure(
        id = "b2",
        title = "Fresh Savings",
        retailerName = "GreenGrocer",
        imageUrl = "https://content-media.bonial.biz/330dfb5c-b903-4fd4-9ae0-b196e0285e82/preview.jpg",
        distanceKm = 0.6,
        contentType = ContentType.BROCHURE_PREMIUM
    ),
    Brochure(
        id = "b3",
        title = "Tech Specials",
        retailerName = "ElectroWorld",
        imageUrl = null, // no image case
        distanceKm = 3.8,
        contentType = ContentType.BROCHURE
    ),
    Brochure(
        id = "b4",
        title = "Luxury Home Offers",
        retailerName = "Casa Living",
        imageUrl = "https://content-media.bonial.biz/330dfb5c-b903-4fd4-9ae0-b196e0285e82/preview.jpg",
        distanceKm = null, // unknown distance
        contentType = ContentType.BROCHURE_PREMIUM
    )
)
