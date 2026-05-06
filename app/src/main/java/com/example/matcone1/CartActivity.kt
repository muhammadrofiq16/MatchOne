package com.example.matcone1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

// =======================================================
// TAMBAHKAN IMPORT KRITIS INI DARI PAKET DATA
import com.example.matcone1.data.CartRepository
import com.example.matcone1.data.CartItem
// =======================================================

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // --- INISIALISASI VIEW ---
        val containerItems = findViewById<LinearLayout>(R.id.containerItems)
        val tvTotalPrice = findViewById<TextView>(R.id.tvTotalPrice)
        val btnPay = findViewById<Button>(R.id.btnPay)

        // View Navigasi Bawah
        val navHome = findViewById<ImageView>(R.id.navHomeCart)
        val navProfile = findViewById<ImageView>(R.id.navProfileCart)


        // --- 1. LOGIC MENAMPILKAN ITEM KERANJANG ---

        // PERBAIKAN: INISIALISASI VARIABEL HARGA TOTAL
        var totalHargaHitung = 0


        // Bersihkan dulu container biar gak dobel saat recreate()
        containerItems.removeAllViews()

        if (CartRepository.cartItems.isEmpty()) {
            Toast.makeText(this, "Keranjang masih kosong nih", Toast.LENGTH_SHORT).show()
        }

        for (item in CartRepository.cartItems) {
            // A. "Tiup" (Inflate) layout item_cart.xml menjadi tampilan nyata
            val viewItem = LayoutInflater.from(this).inflate(R.layout.item_cart, containerItems, false)

            // B. Isi datanya (Hubungkan ID XML)
            val tvName = viewItem.findViewById<TextView>(R.id.tvCartName)
            val tvPrice = viewItem.findViewById<TextView>(R.id.tvCartPrice)
            val imgProduct = viewItem.findViewById<ImageView>(R.id.imgCartProduct)
            val btnDelete = viewItem.findViewById<ImageView>(R.id.btnDelete)

            // [BARU] Hubungkan ID Quantity
            val tvQty = viewItem.findViewById<TextView>(R.id.tvCartQuantity)

            // C. Set Text dan Gambar
            tvName.text = item.name
            tvPrice.text = item.priceString
            imgProduct.setImageResource(item.imageResId)

            // [BARU] Set Text Quantity (Contoh: "x2")
            tvQty.text = "x${item.quantity}"

            // D. Logic Hapus per Item
            btnDelete.setOnClickListener {
                CartRepository.cartItems.remove(item) // Hapus dari data
                recreate() // Refresh halaman ini biar itemnya hilang dari layar
            }

            // E. Masukkan ke dalam container di layar
            containerItems.addView(viewItem)

            // F. Update Rumus Total Harga (Harga x Quantity)
            totalHargaHitung += (item.price * item.quantity)
        }


        // --- 2. LOGIC TOTAL HARGA (Format Rupiah) ---
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        tvTotalPrice.text = numberFormat.format(totalHargaHitung)


        // --- 3. LOGIC TOMBOL BAYAR ---
        btnPay.setOnClickListener {
            if (CartRepository.cartItems.isEmpty()) {
                Toast.makeText(this, "Belanja dulu yuk!", Toast.LENGTH_SHORT).show()
            } else {
                // PINDAH KE PAYMENT ACTIVITY
                val intent = Intent(this, PaymentActivity::class.java)
                startActivity(intent)
            }
        }


        // --- 4. LOGIC NAVIGASI BAWAH ---

        // Klik Home -> Kembali ke MainActivity
        navHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Agar tidak menumpuk halaman, kita bersihkan stack cart
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Klik Profile -> Ke ProfileActivity
        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}