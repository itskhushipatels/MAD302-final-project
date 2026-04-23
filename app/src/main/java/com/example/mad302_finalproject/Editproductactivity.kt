/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Form screen for editing an existing clothing product.
 *              Pre-populates fields with current values and validates before saving.
 */

package com.example.mad302_finalproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProductActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var etDescription: EditText
    private lateinit var btnUpdate: Button

    // ID of the product being edited, passed via Intent
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        etName = findViewById(R.id.etEditName)
        etPrice = findViewById(R.id.etEditPrice)
        etDescription = findViewById(R.id.etEditDescription)
        btnUpdate = findViewById(R.id.btnUpdate)

        // Get the product ID from the calling Activity
        productId = intent.getIntExtra("productId", -1)
        val product = ProductRepository.getById(productId)

        if (product == null) {
            // Product not found — show error and close
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Pre-fill the form with the product's existing data
        etName.setText(product.name)
        etPrice.setText(product.price.toString())
        etDescription.setText(product.description)

        btnUpdate.setOnClickListener { updateProduct() }
    }

    private fun updateProduct() {
        val name = etName.text.toString().trim()
        val priceText = etPrice.text.toString().trim()
        val description = etDescription.text.toString().trim()

        // Validate: no empty fields
        if (name.isEmpty() || priceText.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate: price must be a valid non-negative number
        val price = priceText.toDoubleOrNull()
        if (price == null || price < 0) {
            Toast.makeText(this, "Enter a valid price", Toast.LENGTH_SHORT).show()
            return
        }

        // Persist the updated product
        ProductRepository.update(productId, name, price, description)
        Toast.makeText(this, "\"$name\" updated!", Toast.LENGTH_SHORT).show()
        finish()
    }
}