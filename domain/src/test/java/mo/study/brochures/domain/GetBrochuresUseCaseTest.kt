package mo.study.brochures.domain

import kotlinx.coroutines.runBlocking
import mo.study.brochures.domain.brochures.repository.BrochureRepository
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.models.ContentType
import mo.study.brochures.domain.brochures.usecase.GetBrochuresUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class GetBrochuresUseCaseTest {

    @Test
    fun `filters brochures farther than max distance`() = runBlocking {
        val near = brochure(id = "1", distanceKm = 2.0)
        val far = brochure(id = "2", distanceKm = 8.0)
        val missingDistance = brochure(id = "3", distanceKm = null)
        val repository = FakeBrochureRepository(listOf(near, far, missingDistance))

        val useCase = GetBrochuresUseCase(repository)

        val result = useCase()

        assertEquals(listOf(near), result)
    }

    @Test
    fun `content type mapping handles brochure types`() {
        assertEquals(ContentType.BROCHURE, ContentType.from("brochure"))
        assertEquals(ContentType.BROCHURE_PREMIUM, ContentType.from("brochurePremium"))
        assertEquals(null, ContentType.from("other"))
    }

    private fun brochure(id: String, distanceKm: Double?): Brochure = Brochure(
        id = id,
        title = "Title",
        retailerName = "Retailer",
        imageUrl = null,
        distanceKm = distanceKm,
        contentType = ContentType.BROCHURE
    )

    private class FakeBrochureRepository(
        private val brochures: List<Brochure>
    ) : BrochureRepository {
        override suspend fun brochures() = brochures
    }
}
