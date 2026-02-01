package com.example.mvvmlistapp.repository

import com.example.mvvmlistapp.model.Product

class ProductRepository {

    fun getProducts(): List<Product> {
        return listOf(
            Product(1, "Laptop", 45000.0, "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500&auto=format&fit=crop&q=60"),
            Product(2, "Phone", 25000.0, "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500&auto=format&fit=crop&q=60"),
            Product(3, "Headphones", 3500.0, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&auto=format&fit=crop&q=60"),
            Product(4, "Keyboard", 1500.0, "https://images.unsplash.com/photo-1511467687858-23d96c32e4ae?w=500&auto=format&fit=crop&q=60")
        )
    }
}
