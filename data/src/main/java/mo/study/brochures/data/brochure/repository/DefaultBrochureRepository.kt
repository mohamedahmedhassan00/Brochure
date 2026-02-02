package mo.study.brochures.data.brochure.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mo.study.brochures.data.brochure.datasource.remote.api.ShelfApi
import mo.study.brochures.data.brochure.repository.mapper.toDomainModel
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.repository.BrochureRepository
import javax.inject.Inject

class DefaultBrochureRepository
@Inject constructor(
    private val shelfApi: ShelfApi,
) : BrochureRepository {
    override suspend fun brochures(): List<Brochure> {
        return withContext(Dispatchers.IO) {
            val response = shelfApi.getShelf()
            response.embedded.contents
                .mapIndexedNotNull { index, item ->
                    item.toDomainModel(
                        fallbackId = "index-$index"
                    )
                }
        }
    }
}
