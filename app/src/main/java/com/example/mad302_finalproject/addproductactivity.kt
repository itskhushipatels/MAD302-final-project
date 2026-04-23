/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Form screen for adding a new clothing product to the inventory.
 *              Validates all fields before saving to the repository.
 */

package com.example.mad302_finalproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddProductActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var etDescription: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        etName = findViewById(R.id.etName)
        etPrice = findViewById(R.id.etPrice)
        etDescription = findViewById(R.id.etDescription)
        btnSave = findViewById(R.id.btnSave)

        btnSave.setOnClickListener { saveProduct() }
    }

    private fun saveProduct() {
        val name = etName.text.toString().trim()
        val priceText = etPrice.text.toString().trim()
        val description = etDescription.text.toString().trim()

        // Validate: no empty fields
        if (name.isEmpty() || priceText.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate: price must be a valid number
        val price = priceText.toDoubleOrNull()
        if (price == null || price < 0) {
            Toast.makeText(this, "Enter a valid price", Toast.LENGTH_SHORT).show()
            return
        }

        // All good — persist the new product
        ProductRepository.add(name, price, description)
        Toast.makeText(this, "\"$name\" added to inventory!", Toast.LENGTH_SHORT).show()
        finish()
    }
}