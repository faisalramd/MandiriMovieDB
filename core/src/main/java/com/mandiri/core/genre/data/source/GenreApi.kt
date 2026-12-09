package com.mandiri.core.genre.data.source

import com.mandiri.core.genre.data.model.GenreResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GenreApi {
    @GET("genre/movie/list")
    suspend fun getMovieGenres(@Query("language") language: String = "en"): GenreResponse
}