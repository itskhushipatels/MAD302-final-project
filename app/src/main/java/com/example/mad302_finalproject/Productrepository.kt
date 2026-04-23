/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Singleton repository that manages the in-memory list of clothing products.
 *              Provides CRUD operations used across all Activities.
 */

package com.example.mad302_finalproject

object ProductRepository {

    // Auto-incrementing ID counter
    private var nextId = 1

    // Master product list pre-populated with sample fashion items
    private val products = mutableListOf(
        Product(nextId++, "Slim Fit Jeans", 59.99, "Dark wash, stretch denim, sizes 28-40"),
        Product(nextId++, "Floral Sundress", 44.99, "Lightweight cotton, knee length, sizes XS-XL"),
        Product(nextId++, "Leather Jacket", 129.99, "Genuine leather, zip front, unisex"),
        Product(nextId++, "Graphic Tee", 24.99, "100% cotton, vintage print, sizes S-3XL"),
        Product(nextId++, "Wool Overcoat", 189.99, "Charcoal grey, double-breasted, sizes S-XL")
    )
    fun getAll(): List<Product> = products.toList()

    fun getById(id: Int): Product? = products.find { it.id == id }

    fun add(name: String, price: Double, description: String) {
        products.add(Product(nextId++, name, price, description))
    }

    fun update(id: Int, name: String, price: Double, description: String) {
        val index = products.indexOfFirst { it.id == id }
        if (index != -1) {
            // Replace the item at the found index with updated values
            products[index] = Product(id, name, price, description)
        }
    }

    fun delete(id: Int) {
        products.removeAll { it.id == id }
    }
}