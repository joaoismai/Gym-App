package com.example.gymapp.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://wger.de/api/v2/"

    val api: WgerApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // Diz ao Retrofit onde a API vive (controi a url e chama https)
            .addConverterFactory(GsonConverterFactory.create()) //Quando receber JSON, converte automaticamente para data classes Kotlin (WgerExerciseResponse)
            .build() //cria o objeto
            .create(WgerApi::class.java)
    }
}

