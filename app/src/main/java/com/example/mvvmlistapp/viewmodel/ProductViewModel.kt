package com.example.mvvmlistapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mvvmlistapp.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableStateFlow(repository.getProducts())
    val products: StateFlow<List<com.example.mvvmlistapp.model.Product>> = _products
}
