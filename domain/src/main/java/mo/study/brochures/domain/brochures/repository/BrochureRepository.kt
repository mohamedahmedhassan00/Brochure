package mo.study.brochures.domain.brochures.repository

import kotlinx.coroutines.flow.Flow
import mo.study.brochures.domain.brochures.models.Brochure

interface BrochureRepository {
    suspend fun brochures(): List<Brochure>
}
