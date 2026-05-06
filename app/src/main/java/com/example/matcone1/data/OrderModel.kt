// File: data/OrderModel.kt
package com.example.matcone1.data

data class OrderModel(
    val orderId: String,
    val date: String,
    val status: String, // Contoh: "Diproses", "Selesai"
    val items: List<CartItem>, // Menggunakan CartItem yang baru
    val totalAmount: Int
)