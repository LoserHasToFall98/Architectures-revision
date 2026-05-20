package com.tc.architectures.presenter

import com.tc.architectures.network.Product

interface MainInteractor {

    fun onProductsFetched(products : List<Product>)

    fun onErrorLoadingProducts(msg : String)
}