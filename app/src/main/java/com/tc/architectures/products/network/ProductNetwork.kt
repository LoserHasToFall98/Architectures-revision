package com.tc.architectures.products.network

import com.tc.architectures.products.network.ProductsApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object ProductNetwork {

    const val BASE_URL= "https://fakestoreapi.com/"

    val retrofit = Retrofit
        .Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val productsApi = retrofit.create<ProductsApi>()
}