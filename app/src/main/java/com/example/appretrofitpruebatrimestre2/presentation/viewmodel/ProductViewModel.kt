package com.example.appretrofitpruebatrimestre2.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appretrofitpruebatrimestre2.data.model.Product
import com.example.appretrofitpruebatrimestre2.data.remote.RetrofitInstance
import com.example.appretrofitpruebatrimestre2.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private val repository = ProductRepository(RetrofitInstance.apiProducts)
    var state by mutableStateOf<UiState<List<Product>>>(UiState.Loading)
        private set

    init {
        loadProducts()
    }

    fun loadProducts(){
        viewModelScope.launch {
            state = UiState.Loading
            state = try {
                UiState.Success(repository.getProducts())
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error cargando personajes")
            }
        }
    }
}