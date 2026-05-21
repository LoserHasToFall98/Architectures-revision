package com.tc.architectures.products.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tc.architectures.R
import com.tc.architectures.products.Product

class ProductsAdapter(val products : MutableList<Product>) : RecyclerView.Adapter<ProductsAdapter.ProductVH>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductVH {
        return ProductVH(
            LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_prodcuct, parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: ProductVH,
        position: Int
    ) {
        holder.mTitle.setText(products.get(position).title)
        holder.mDescription.setText(products.get(position).description)
    }

    override fun getItemCount(): Int {
        return products.size
    }


    inner class ProductVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val mTitle = itemView.findViewById<TextView>(R.id.title)
        val mDescription = itemView.findViewById<TextView>(R.id.description)
        val mImgView = itemView.findViewById<ImageView>(R.id.imageView)
    }
}