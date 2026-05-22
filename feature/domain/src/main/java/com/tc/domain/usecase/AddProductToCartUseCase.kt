package com.tc.domain.usecase

import com.tc.domain.Product
import com.tc.domain.ProductRepository

class AddProductToCartUseCase(private val repository: ProductRepository) {
    suspend fun addProductToCart(product: Product ) = repository.addProductToCart(product)
}