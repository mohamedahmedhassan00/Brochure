package mo.study.brochures.data.remote.model

import retrofit2.http.GET

interface ShelfApi {
    @GET("shelf.json")
    suspend fun getShelf(): ShelfResponse
}
