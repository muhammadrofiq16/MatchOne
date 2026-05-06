package com.example.matcone1.data

// ASUMSI: Ini adalah tempat penyimpanan keranjang lama Anda.
// JIKA CartItem lama Anda berbeda, Anda harus memetakannya.
object CartRepository {
    // Jika Anda ingin menggunakan CartItem yang BARU:
    val cartItems = mutableListOf<com.example.matcone1.data.CartItem>()
}

object HistoryRepository {
    // Daftar pesanan yang sudah dibayar dan masuk riwayat
    val orderHistory = mutableListOf<OrderModel>()
}