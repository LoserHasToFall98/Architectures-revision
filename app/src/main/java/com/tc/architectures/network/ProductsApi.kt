package com.tc.architectures.network

import retrofit2.http.GET

interface ProductsApi {

    @GET("products")
    suspend fun getAllProducts() : List<Product>


}