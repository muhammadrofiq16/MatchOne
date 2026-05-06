package com.example.matcone1 // SESUAIKAN DENGAN PACKAGE KAMU

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Tahan 3 detik (3000ms), lalu pindah ke Login
        Handler(Looper.getMainLooper()).postDelayed({
            // Intent dari Sini (Splash) -> Ke Sana (Login)
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Agar pas di-back tidak balik ke splash
        }, 3000)
    }
}