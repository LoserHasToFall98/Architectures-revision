package com.tc.ui.views

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tc.ui.viewmodels.ProductsViewmodel

@Composable
fun ProductScreen(modifier: Modifier = Modifier,
                  vm : ProductsViewmodel ){

    val products by vm.products.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        vm.getProducts()
    }

    LazyColumn(modifier.fillMaxSize()) {
        items(products){
            Text(it.title)
        }
    }

}