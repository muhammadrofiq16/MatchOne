// File: app/src/main/java/com/example/matcone1/HistoryActivity.kt
package com.example.matcone1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView // Import untuk TextView tvEmptyHistory
import android.view.View // Import untuk View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.matcone1.data.HistoryRepository

class HistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HistoryAdapter
    private lateinit var tvEmptyHistory: TextView // Deklarasi TextView kosong

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        // Asumsi: Tombol kembali (btnBackHistory) TIDAK ada di XML di atas,
        // jadi saya akan menghapusnya sementara atau menambahkan penanganan error dasar jika Anda masih menggunakannya.
        // Jika Anda memiliki tombol kembali, pastikan ID-nya ada di layout Anda.

        // --- INISIALISASI VIEW ---
        // PERBAIKAN ID RecyclerView
        recyclerView = findViewById(R.id.rvHistory)
        tvEmptyHistory = findViewById(R.id.tvEmptyHistory)

        recyclerView.layoutManager = LinearLayoutManager(this)

        // --- LOGIC TAMPILAN RIWAYAT ---

        // Ambil data dari Repository dan urutkan agar yang terbaru di atas
        val historyData = HistoryRepository.orderHistory
        val sortedHistory = historyData.sortedByDescending { it.orderId.toLongOrNull() }

        if (sortedHistory.isEmpty()) {
            // Jika kosong, tampilkan pesan kosong, sembunyikan RecyclerView
            recyclerView.visibility = View.GONE
            tvEmptyHistory.visibility = View.VISIBLE
        } else {
            // Jika ada data, tampilkan RecyclerView, sembunyikan pesan kosong
            recyclerView.visibility = View.VISIBLE
            tvEmptyHistory.visibility = View.GONE

            adapter = HistoryAdapter(sortedHistory)
            recyclerView.adapter = adapter
        }

        // --- LOGIC TOMBOL KEMBALI (Jika Anda memilikinya di layout Anda) ---
        // Jika Anda memiliki tombol kembali (misalnya btnBackHistory), inisialisasi di sini.
        // val btnBack = findViewById<ImageView>(R.id.btnBackHistory)
        // btnBack.setOnClickListener { finish() }
    }
}