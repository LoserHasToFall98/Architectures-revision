package com.tc.domain.usecase

import com.tc.domain.ProductRepository

class GetProductsUseCase constructor(private val repository: ProductRepository){
//    suspend fun getProducts() = repository.getProducts()
    suspend operator fun invoke() = repository.getProducts()
}