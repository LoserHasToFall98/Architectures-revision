package com.tc.architectures.products.repository

import com.tc.architectures.products.Product
import com.tc.architectures.products.ProductsResponse
import com.tc.architectures.products.network.ProductNetwork
import com.tc.architectures.products.network.ProductsApi

class ProductsRepository(
    private val productsApi: ProductsApi
                     = ProductNetwork.productsApi
) {

    suspend fun getProducts(): ProductsResponse {
         try {
            return ProductsResponse.Success( productsApi.getAllProducts())
        }
        catch (e : Exception){
            return ProductsResponse.Error(e.message.toString())
        }
    }
}