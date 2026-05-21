package com.tc.architectures.products

sealed class ProductsResponse {
    data object Nothing : ProductsResponse()
    data object Loading : ProductsResponse()
    data class Success(val product: List<Product>) : ProductsResponse()
    data class Error(val msg : String)  : ProductsResponse()
}