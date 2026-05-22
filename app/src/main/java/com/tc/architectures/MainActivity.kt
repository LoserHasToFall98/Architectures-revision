package com.tc.architectures

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tc.architectures.statemachine.StateMacViewmodel
import com.tc.architectures.statemachine.StateMachine
import com.tc.data.ProductRepositoryImpl
import com.tc.domain.ProductRepository
import com.tc.domain.usecase.GetProductsUseCase
import com.tc.ui.viewmodels.ProductsViewmodel
import com.tc.ui.views.ProductScreen

class MainActivity : ComponentActivity() {
    /**
     * MVI -> Model-View-Intent
     * Model -> Business logic , data source
     * View -> XML or Compose + Activity
     * Viewmodel  -> seperates activity from interacting with model layer directly,
     *  -> holds ui state, does not keep any reference of your activity [as in case of MVP]
     *
     *
     */


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val productsVm = ProductsViewmodel(
            GetProductsUseCase(
                ProductRepositoryImpl()
            )
        )

        setContent {
//            val stateVm by viewModels<StateMacViewmodel>()
//            StateMachine(Modifier.fillMaxSize(), stateVm)

            ProductScreen(Modifier
                .padding(top = 48.dp)
                .fillMaxSize(), productsVm
                )
        }
    }


}