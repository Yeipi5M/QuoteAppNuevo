package com.example.quoteappnuevo

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface ApiService {

    @GET("/v2/quotes")

    suspend fun getQuote(

        @Header("X-Api-Key") apiKey: String = "s4TBG5CgjcDjNIkVDoJlOTzCFAerpFHVx9C1RMLU",
        @Query("category") category: String = "philosophy"

    ): List<Quote>
}

object RetrofitInstance {

    private const val BASE_URL = "https://api.api-ninjas.com"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
