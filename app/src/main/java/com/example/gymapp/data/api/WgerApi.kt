package com.example.gymapp.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WgerApi {

    @GET("exerciseinfo/")
    suspend fun getExercises(
        @Query("limit") limit: Int = 50,
        @Query("language") language: Int = 2 // 2 = inglês, português quase nao tem dados
    ): WgerExerciseResponse
}

