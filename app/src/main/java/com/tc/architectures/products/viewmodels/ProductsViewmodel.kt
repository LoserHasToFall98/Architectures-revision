package com.tc.architectures.products.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tc.architectures.products.Product
import com.tc.architectures.products.ProductsResponse
import com.tc.architectures.products.network.ProductNetwork
import com.tc.architectures.products.repository.ProductsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductsViewmodel(
    private val productsRepository: ProductsRepository
                                   = ProductsRepository()
) :
    ViewModel() {

    private val _productsLiveData =
        MutableLiveData<ProductsResponse>(ProductsResponse.Nothing)
    val productsLiveData: LiveData<ProductsResponse> =
        _productsLiveData //only this will be exposed to ui

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun getAllProducts() {
        viewModelScope.launch(Dispatchers.IO) {
            _productsLiveData.postValue(ProductsResponse.Loading)
            _productsLiveData.postValue(  productsRepository.getProducts())
        }
    }


}