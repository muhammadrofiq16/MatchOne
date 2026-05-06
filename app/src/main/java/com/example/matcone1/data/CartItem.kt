// File: app/src/main/java/com/example/matcone1/data/CartItem.kt
package com.example.matcone1.data

data class CartItem(
    val name: String,
    val price: Int,
    // HARUS MENGGUNAKAN 'var' agar nilainya bisa ditambah (+= 1)
    var quantity: Int,
    val priceString: String,
    val imageResId: Int
)