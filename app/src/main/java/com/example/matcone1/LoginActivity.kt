package com.example.matcone1 // Pastikan package name sesuai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // 1. LOGIC TOMBOL LOGIN (Yang Besar)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            // Pindah ke Halaman Utama (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 2. LOGIC TULISAN "SIGNUP" (Yang Kecil di Bawah)
        // Pastikan ID di XML adalah @+id/tvGoToRegister
        val tvGoToRegister = findViewById<TextView>(R.id.tvGoToRegister)

        tvGoToRegister.setOnClickListener {
            // Pindah dari Login -> Ke Halaman Register
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}