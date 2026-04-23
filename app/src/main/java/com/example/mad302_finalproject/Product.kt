/**
 * Course: MAD302-01 - Android Development
 * Final Project
 * Student: Khushi Patel
 * Studnet ID: A00198843
 * Date: 2026-04-22
 * Description: Data model representing a clothing/fashion product in the inventory.
 */

package com.example.mad302_finalproject

import java.io.Serializable

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String
) : Serializable