package com.tc.architectures

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tc.architectures.products.adapter.ProductsAdapter
import com.tc.architectures.products.Product
import com.tc.architectures.products.ProductsResponse
import com.tc.architectures.products.viewmodels.ProductsViewmodel
import com.tc.architectures.statemachine.StateMacViewmodel
import com.tc.architectures.statemachine.StateMachine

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
        setContent {
            val stateVm by viewModels<StateMacViewmodel>()
            StateMachine(Modifier.fillMaxSize(), stateVm)
        }
    }



}