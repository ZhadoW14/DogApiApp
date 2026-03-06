package com.example.dogapiapp.api

import com.example.dogapiapp.model.DogApiResponse
import retrofit2.Response
import retrofit2.http.GET

interface DogApiService {

    // Endpoint para obtener una imagen aleatoria de perro
    @GET("api/breeds/image/random")
    suspend fun getRandomDogImage(): Response<DogApiResponse>
}