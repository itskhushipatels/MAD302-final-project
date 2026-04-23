/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Main screen showing the full clothing inventory in a RecyclerView.
 *              Users can tap a product to view details, or press the FAB to add a new item.
 */

package com.example.mad302_finalproject

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var fabAdd: FloatingActionButton


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        fabAdd = findViewById(R.id.fabAdd)

        // Set up vertical scrolling list
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Adapter with click handler navigating to the Detail screen
        adapter = ProductAdapter(ProductRepository.getAll()) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("product", product)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        // FAB opens the Add Product screen
        fabAdd.setOnClickListener {
            startActivity(Intent(this, AddProductActivity::class.java))
        }
    }


    override fun onResume() {
        super.onResume()
        adapter.updateData(ProductRepository.getAll())
    }
}