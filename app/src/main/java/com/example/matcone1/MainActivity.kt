package com.example.matcone1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

// =======================================================
// PASTI DITAMBAHKAN IMPORT INI
import com.example.matcone1.data.CartRepository
import com.example.matcone1.data.CartItem
// =======================================================


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ... BAGIAN 1: LOGIKA KATEGORI (TIDAK ADA PERUBAHAN) ...

        val btnAll = findViewById<TextView>(R.id.btnCatAll)
        val btnDrink = findViewById<LinearLayout>(R.id.btnCatDrink)
        val btnFood = findViewById<LinearLayout>(R.id.btnCatFood)

        val layoutFood = findViewById<GridLayout>(R.id.layoutFoodArea)
        val layoutDrink = findViewById<GridLayout>(R.id.layoutDrinkArea)

        // 1. Logic Klik SEMUA
        btnAll.setOnClickListener {
            layoutFood.visibility = View.VISIBLE
            layoutDrink.visibility = View.VISIBLE
            updateButtonStyle(btnAll, true)
            updateButtonStyle(btnDrink, false)
            updateButtonStyle(btnFood, false)
        }

        // 2. Logic Klik MINUMAN
        btnDrink.setOnClickListener {
            layoutFood.visibility = View.GONE
            layoutDrink.visibility = View.VISIBLE
            updateButtonStyle(btnAll, false)
            updateButtonStyle(btnDrink, true)
            updateButtonStyle(btnFood, false)
        }

        // 3. Logic Klik MAKANAN
        btnFood.setOnClickListener {
            layoutFood.visibility = View.VISIBLE
            layoutDrink.visibility = View.GONE
            updateButtonStyle(btnAll, false)
            updateButtonStyle(btnDrink, false)
            updateButtonStyle(btnFood, true)
        }


        // =================================================================
        // BAGIAN 2: LOGIKA TAMBAH KE KERANJANG
        // =================================================================

        // Definisikan Tombol
        val btnAdd1 = findViewById<Button>(R.id.btnAddProduct1) // Drink 1
        val btnAdd2 = findViewById<Button>(R.id.btnAddProduct2) // Drink 2
        val btnAdd3 = findViewById<Button>(R.id.btnAddProduct3) // Food 1
        val btnAdd4 = findViewById<Button>(R.id.btnAddProduct4) // Food 2

        // --- PRODUK 1 (Drink 1: Ramen Komplit Minuman) ---
        btnAdd1.setOnClickListener {
            simpanProdukPintar("Ramen Komplit (Minuman)", "Rp 35.000", 35000, R.drawable.matcha_kulinery)
        }

        // --- PRODUK 2 (Drink 2: Ramen Ever Minuman) ---
        btnAdd2.setOnClickListener {
            simpanProdukPintar("Ramen Ever (Minuman)", "Rp 28.000", 28000, R.drawable.matcha_ceremonial)
        }

        // --- PRODUK 3 (Food 1: Ramen Komplit Makanan) ---
        btnAdd3.setOnClickListener {
            simpanProdukPintar("Ramen Komplit (Makanan)", "Rp 35.000", 35000, R.drawable.ramen_kumplit)
        }

        // --- PRODUK 4 (Food 2: Ramen Ever Makanan) ---
        btnAdd4.setOnClickListener {
            simpanProdukPintar("Ramen Ever (Makanan)", "Rp 28.000", 28000, R.drawable.ramen_bef)
        }


        // =================================================================
        // BAGIAN 3: LOGIKA BOTTOM NAVIGATION (TIDAK ADA PERUBAHAN)
        // =================================================================

        val navHome = findViewById<ImageView>(R.id.navHome)
        val navLove = findViewById<ImageView>(R.id.navLove)
        val navProfile = findViewById<ImageView>(R.id.navProfile)

        // A. Logic Tombol HOME
        navHome.setOnClickListener {
            Toast.makeText(this, "Kamu sudah di Home", Toast.LENGTH_SHORT).show()
        }

        // B. Logic Tombol LOVE (Keranjang/Cart)
        navLove.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        // C. Logic Tombol PROFILE
        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    // =================================================================
    // FUNGSI - FUNGSI TAMBAHAN (HELPER)
    // =================================================================

    // 1. FUNGSI UPDATE TOMBOL KATEGORI (TIDAK ADA PERUBAHAN)
    private fun updateButtonStyle(view: View, isActive: Boolean) {
        if (isActive) {
            view.background = ContextCompat.getDrawable(this, R.drawable.bg_tab_active)
        } else {
            view.background = ContextCompat.getDrawable(this, R.drawable.bg_tab_inactive)
        }
    }

    // 2. FUNGSI PINTAR UNTUK CEK DUPLIKAT & UPDATE QUANTITY (PERBAIKAN KRITIS)
    private fun simpanProdukPintar(nama: String, hargaStr: String, hargaInt: Int, gambar: Int) {

        // Cek apakah produk ini sudah ada di keranjang?
        // find { it.name == nama } berjalan KARENA CartRepository.cartItems SEKARANG
        // secara eksplisit dideklarasikan sebagai mutableListOf<CartItem>()
        val produkSudahAda = CartRepository.cartItems.find { it.name == nama }

        if (produkSudahAda != null) {
            // Kalo sudah ada, tambahkan angkanya saja
            produkSudahAda.quantity += 1
            Toast.makeText(this, "Jumlah $nama bertambah jadi ${produkSudahAda.quantity}!", Toast.LENGTH_SHORT).show()
        } else {
            // Kalo belum ada, buat BARU menggunakan CartItem dari paket 'data'
            val produkBaru = CartItem(
                name = nama,
                price = hargaInt, // Harga Int
                priceString = hargaStr, // Harga String (Rp xxx)
                imageResId = gambar,
                quantity = 1
            )
            CartRepository.cartItems.add(produkBaru)
            Toast.makeText(this, "$nama berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
        }
    }
}