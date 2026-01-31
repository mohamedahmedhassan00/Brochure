package mo.study.brochures.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import mo.study.brochures.data.mapper.toDomainModel
import mo.study.brochures.data.remote.model.ShelfApi
import mo.study.brochures.domain.models.Brochure
import javax.inject.Inject

class DefaultBrochureRepository
@Inject constructor(
    private val shelfApi: ShelfApi
) : BrochureRepository {
    override fun brochures(): Flow<List<Brochure>> = flow {
        val response = shelfApi.getShelf()
        val brochures = response.embedded.contents
            .mapIndexedNotNull { index, item ->
                item.toDomainModel(
                    fallbackId = "index-$index"
                )
            }
        emit(brochures)
    }.flowOn(Dispatchers.IO)
}
