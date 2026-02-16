package com.example.appretrofitpruebatrimestre2.data.remote

import com.example.appretrofitpruebatrimestre2.data.model.PagedResponse
import com.example.appretrofitpruebatrimestre2.data.model.Product
import retrofit2.http.GET

interface ProductApiService {
    @GET("/api/products")
    suspend fun getProducts(): PagedResponse<Product>
}