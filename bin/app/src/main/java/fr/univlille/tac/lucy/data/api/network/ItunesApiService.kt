package fr.univlille.tac.lucy.data.api.network

import fr.univlille.tac.lucy.data.api.model.ITunesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ITunesApiService {
    @GET("search")
    suspend fun searchTracks(
        @Query("term") term: String,
        @Query("entity") entity: String = "musicVideo",
        @Query("limit") limit: Int = 200
    ): ITunesResponse

    @GET("search")
    suspend fun searchOneTrack(
        @Query("term") term: String,
        @Query("media") media: String = "music",
        @Query("limit") limit: Int = 1
    ): ITunesResponse
}
