package com.example.aprendeapp.data.api

import com.example.aprendeapp.data.model.Resource
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("recursos")
    suspend fun getResources(): Response<List<Resource>>

    @POST("recursos")
    suspend fun addResource(@Body resource: Resource): Response<Resource>

    @PUT("recursos/{id}")
    suspend fun updateResource(@Path("id") id: String, @Body resource: Resource): Response<Resource>

    @DELETE("recursos/{id}")
    suspend fun deleteResource(@Path("id") id: String): Response<Unit>


    // Buscar recursos por título
    @GET("recursos")
    suspend fun searchResourcesByTitle(@Query("titulo") titulo: String): Response<List<Resource>>

    // Buscar recursos por tipo
    @GET("recursos")
    suspend fun searchResourcesByType(@Query("tipo") tipo: String): Response<List<Resource>>

    // Buscar recurso por ID
    @GET("recursos")
    suspend fun searchResourcesById(@Query("id") id: String): Response<List<Resource>>

}
