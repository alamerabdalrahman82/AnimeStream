package com.animes.app.network

import com.squareup.moshi.Json
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

data class AniListRequest(val query: String, val variables: Map<String, Any>? = null)

data class AniListResponse<T>(val data: T?)

interface AnimeApi {

    @Headers("Content-Type: application/json")
    @POST("graphql")
    suspend fun fetchAnime(@Body request: AniListRequest): Response<AniListResponse<Any>>
}