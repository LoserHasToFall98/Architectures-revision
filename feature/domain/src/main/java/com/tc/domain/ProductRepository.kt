package com.tc.domain

interface ProductRepository {

    suspend fun getProducts() : List<Product>

    suspend fun addProductToCart(product: Product)

    suspend fun deleteFromCart(product: Product)

    suspend fun purchase(product: Product)
}