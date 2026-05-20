package com.tc.architectures

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tc.architectures.network.Product
import com.tc.architectures.network.ProductNetwork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val mTitleTv by lazy {
        findViewById<TextView>(R.id.textView)
    }

    private val mStatus by lazy {
        findViewById<TextView>(R.id.status)
    }

    private val mProductsListView by lazy {
        findViewById<RecyclerView>(R.id.recyclerView)
    }

    private val productsAdapter by lazy {
        ProductsAdapter(mutableListOf())
    }

    private val mBtn by lazy {
        findViewById<Button>(R.id.btn)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        mProductsListView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)


        mProductsListView.adapter = productsAdapter

        productsAdapter.products.add(
            Product(1, "Demo product", "Demoeed", "xyz", "zzzz")
        )

        mBtn.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val products = ProductNetwork.productsApi.getAllProducts()

                    productsAdapter.products.clear()
                    productsAdapter.products.addAll(products)
                    productsAdapter.notifyDataSetChanged()
                }
                catch (e : Exception){
                    mTitleTv.setText("Error ${e.message}")
                }

            }

        }



    }
}