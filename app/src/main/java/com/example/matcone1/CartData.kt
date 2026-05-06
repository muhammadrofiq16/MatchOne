package com.example.matcone1

data class ProductModel(
    val name: String,
    val priceString: String,
    val price: Int,
    val imageResId: Int,
    var quantity: Int = 1 // <--- TAMBAHKAN INI (Defaultnya 1)
)

object CartRepository {
    val cartItems = mutableListOf<ProductModel>()
}