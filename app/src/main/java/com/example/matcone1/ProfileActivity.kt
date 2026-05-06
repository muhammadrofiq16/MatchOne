package com.example.matcone1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout // Pastikan import ini ada
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 1. Logic Tombol Logout
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            // Kembali ke Login dan hapus semua activity sebelumnya (agar tidak bisa di-back)
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // =================================================================
        // PERBAIKAN: 3. LOGIC RIWAYAT PESANAN
        // =================================================================

        // GUNAKAN ID BARU DARI XML ANDA: R.id.layout_history_order
        val btnHistory = findViewById<LinearLayout>(R.id.layout_history_order)

        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        // =================================================================


        // 2. Logic Navigasi Bawah
        val navHome = findViewById<ImageView>(R.id.navHomeProfile)
        val navLove = findViewById<ImageView>(R.id.navLoveProfile)

        // Klik Home -> Ke MainActivity
        navHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish() // Tutup profile
        }

        // Klik Love/Cart -> Ke Halaman Keranjang
        navLove.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }
}