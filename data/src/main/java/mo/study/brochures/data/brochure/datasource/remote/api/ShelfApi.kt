package mo.study.brochures.data.brochure.datasource.remote.api

import mo.study.brochures.data.brochure.datasource.remote.model.ShelfApiModel
import retrofit2.http.GET

interface ShelfApi {
    @GET("shelf.json")
    suspend fun getShelf(): ShelfApiModel
}