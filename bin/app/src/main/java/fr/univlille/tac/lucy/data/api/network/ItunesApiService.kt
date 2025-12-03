package fr.univlille.tac.lucy.data.network

import fr.univlille.tac.lucy.data.api.model.ITunesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ITunesApiService {
    @GET("search")
    suspend fun searchTracks(
        @Query("term") term: String,
        @Query("entity") entity: String = "musicVideo"
    ): ITunesResponse
}
