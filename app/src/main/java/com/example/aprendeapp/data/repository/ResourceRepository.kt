package com.example.aprendeapp.data.repository

import com.example.aprendeapp.data.api.RetrofitClient
import com.example.aprendeapp.data.model.Resource
import retrofit2.Response

class ResourceRepository {
    suspend fun getResources(): Response<List<Resource>> = RetrofitClient.apiService.getResources()
    suspend fun addResource(resource: Resource): Response<Resource> = RetrofitClient.apiService.addResource(resource)
    suspend fun updateResource(id: String, resource: Resource): Response<Resource> = RetrofitClient.apiService.updateResource(id, resource)
    suspend fun deleteResource(id: String): Response<Unit> = RetrofitClient.apiService.deleteResource(id)

    // Buscar recursos por título
    suspend fun searchByTitle(titulo: String): Response<List<Resource>> =
        RetrofitClient.apiService.searchResourcesByTitle(titulo)

    // Buscar recursos por tipo
    suspend fun searchByType(tipo: String): Response<List<Resource>> =
        RetrofitClient.apiService.searchResourcesByType(tipo)

    // Buscar recurso por ID
    suspend fun searchById(id: String): Response<List<Resource>> =
        RetrofitClient.apiService.searchResourcesById(id)
}
