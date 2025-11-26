
package com.example.gamerstoremvp.features.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("IaanCarlos00/ef47a96be85f193c6e3f8a131939f8f5/raw/559813d332675a30644837580695027552550ce7/product.json")
    suspend fun getProducts(): List<Product>
}

object RetrofitInstance {
    private const val BASE_URL = "https://gist.githubusercontent.com/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
