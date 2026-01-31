package mo.study.brochures.data.repository

import kotlinx.coroutines.flow.Flow
import mo.study.brochures.domain.models.Brochure

interface BrochureRepository {
    fun brochures(): Flow<List<Brochure>>
}
