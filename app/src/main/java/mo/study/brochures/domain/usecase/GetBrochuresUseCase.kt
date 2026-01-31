package mo.study.brochures.domain.usecase

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import mo.study.brochures.data.repository.BrochureRepository
import mo.study.brochures.domain.models.Brochure
import javax.inject.Inject

class GetBrochuresUseCase
@Inject constructor(
    private val repository: BrochureRepository
) {
    operator fun invoke(): Flow<List<Brochure>> {
        return repository.brochures()
            .map { brochures ->
                brochures.filter { brochure ->
                    val distance = brochure.distanceKm
                    distance != null && distance <= DEFAULT_MAX_DISTANCE_KM
                }
            }
    }

    companion object {
        const val DEFAULT_MAX_DISTANCE_KM = 5.0
    }
}