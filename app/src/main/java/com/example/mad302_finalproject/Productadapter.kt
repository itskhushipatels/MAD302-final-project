/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: RecyclerView Adapter for displaying the clothing product list.
 *              Each card shows the product name and price, and is clickable.
 */

package com.example.mad302_finalproject

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private var products: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvProductName)
        val tvPrice: TextView = view.findViewById(R.id.tvProductPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.tvName.text = product.name
        // Format price as currency string
        holder.tvPrice.text = "$${String.format("%.2f", product.price)}"
        // Notify the Activity which item was clicked
        holder.itemView.setOnClickListener { onItemClick(product) }
    }


    override fun getItemCount(): Int = products.size

    fun updateData(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }
}