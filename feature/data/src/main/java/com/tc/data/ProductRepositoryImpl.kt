package com.tc.data

import com.tc.domain.Product
import com.tc.domain.ProductRepository

class ProductRepositoryImpl : ProductRepository {

    private val products = mutableListOf<Product>(
        Product(1, "Product #1",
            "Some random description",
            45f),

        Product(2, "Product #2",
            "Some random description",
            50f)
    )

    override suspend fun getProducts(): List<Product> {
        return products
    }

    override suspend fun addProductToCart(product: Product) {
        products.add(product)
    }

    override suspend fun deleteFromCart(product: Product) {
        products.remove(product)
    }

    override suspend fun purchase(product: Product) {

    }
}