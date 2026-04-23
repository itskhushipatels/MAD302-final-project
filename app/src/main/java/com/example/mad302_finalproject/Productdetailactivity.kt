/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Detail screen showing full information for a selected clothing product.
 *              Provides buttons to Edit or Delete the item.
 */

package com.example.mad302_finalproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var product: Product

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Retrieve the product passed from MainActivity
        product = intent.getSerializableExtra("product") as Product

        // Bind data to views
        findViewById<TextView>(R.id.tvDetailName).text = product.name
        findViewById<TextView>(R.id.tvDetailPrice).text =
            "$${String.format("%.2f", product.price)}"
        findViewById<TextView>(R.id.tvDetailDescription).text = product.description

        // Edit button: open EditProductActivity with this product's ID
        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, EditProductActivity::class.java)
            intent.putExtra("productId", product.id)
            startActivity(intent)
            finish() // Close detail so user returns to the refreshed list after editing
        }

        // Delete button: show confirmation dialog before removing
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            showDeleteConfirmation()
        }
    }

    private fun showDeleteConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Delete Item")
            .setMessage("Remove \"${product.name}\" from your inventory?")
            .setPositiveButton("Delete") { _, _ ->
                ProductRepository.delete(product.id)
                finish() // Return to MainActivity, which refreshes in onResume
            }
            .setNegativeButton("Cancel", null) // Dismiss dialog, no action
            .show()
    }
}