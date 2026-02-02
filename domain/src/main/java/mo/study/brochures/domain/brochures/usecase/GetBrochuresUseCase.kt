package mo.study.brochures.domain.brochures.usecase

import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.repository.BrochureRepository
import javax.inject.Inject

class GetBrochuresUseCase
@Inject constructor(
    private val repository: BrochureRepository
) {
    suspend operator fun invoke(): List<Brochure> {
        return repository.brochures()
            .filter { brochure ->
                val distance = brochure.distanceKm
                distance != null && distance <= DEFAULT_MAX_DISTANCE_KM
            }
    }

    companion object {
        const val DEFAULT_MAX_DISTANCE_KM = 5.0
    }
}
