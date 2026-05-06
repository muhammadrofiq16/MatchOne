package com.example.matcone1 // Pastikan nama package sesuai dengan projectmu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Sambungkan Variabel dengan ID di XML
        // Pastikan ID di activity_register.xml adalah: @+id/btnSignUp
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)

        // (Opsional) Ambil data inputan user biar terlihat canggih
        // Pastikan ID EditText di XML sesuai, misal: etEmail, etPassword
        // val etEmail = findViewById<EditText>(R.id.etEmail)
        // val etPassword = findViewById<EditText>(R.id.etPassword)

        // 2. Logic Tombol SIGN UP
        btnSignUp.setOnClickListener {
            // Tampilkan pesan berhasil
            Toast.makeText(this, "Registrasi Berhasil! Silakan Login.", Toast.LENGTH_SHORT).show()

            // Pindah ke Halaman Login agar user bisa masuk
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Tutup halaman Register agar kalau di-back tidak balik ke sini
            finish()
        }

        // 3. Logic Tombol "Back to Login" (Tulisan kecil)
        tvBackToLogin.setOnClickListener {
            // Cukup finish() karena Activity sebelumnya pasti LoginActivity
            finish()
        }
    }
}