package com.tc.architectures.presenter

import androidx.lifecycle.lifecycleScope
import com.tc.architectures.network.Product
import com.tc.architectures.network.ProductNetwork
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ProductsPresenter(
    private val mainInteractor: MainInteractor
) {

    fun getAllProducts(scope : CoroutineScope){
        scope.launch {

            try {
               // val products = ProductNetwork.productsApi.getAllProducts()
                val products =
                    listOf(Product(1,"Product demo #1","Demo", "Demo description", ""))
                mainInteractor.onProductsFetched(products)
            }
            catch (e : Exception){
                mainInteractor.onErrorLoadingProducts(e.message.toString())
            }

        }
    }


}