package com.example.appretrofitpruebatrimestre2.data.repository

import com.example.appretrofitpruebatrimestre2.data.model.Product
import com.example.appretrofitpruebatrimestre2.data.remote.ProductApiService

class ProductRepository(
    private val api: ProductApiService
) {
    suspend fun getProducts():List<Product> = api.getProducts().results
}