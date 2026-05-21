package com.tc.architectures.products.network

import com.tc.architectures.products.Product
import retrofit2.http.GET

interface ProductsApi {

    @GET("products")
    suspend fun getAllProducts() : List<Product>


}