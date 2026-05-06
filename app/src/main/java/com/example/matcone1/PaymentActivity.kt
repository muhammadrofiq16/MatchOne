package com.example.matcone1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.matcone1.data.CartRepository
import com.example.matcone1.data.OrderModel
import com.example.matcone1.data.HistoryRepository
import com.example.matcone1.ProfileActivity
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // 1. Inisialisasi Komponen
        val containerItems = findViewById<LinearLayout>(R.id.containerOrderItems)
        val tvTotalPay = findViewById<TextView>(R.id.tvTotalPay)
        val btnConfirmPay = findViewById<Button>(R.id.btnConfirmPay)
        val rgPaymentMethods = findViewById<RadioGroup>(R.id.rgPaymentMethods)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // 2. Tampilkan Produk dari CartRepository
        var totalHarga = 0

        containerItems.removeAllViews()

        // Pemeriksaan Keranjang Kosong DINI (Hanya untuk display UI)
        if (CartRepository.cartItems.isEmpty()) {
            Toast.makeText(this, "Tidak ada item yang dibayar (dari keranjang)", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        for (item in CartRepository.cartItems) {
            val view = LayoutInflater.from(this).inflate(R.layout.item_order_summary, containerItems, false)

            val tvName = view.findViewById<TextView>(R.id.tvOrderName)
            val tvPrice = view.findViewById<TextView>(R.id.tvOrderPrice)
            val imgProduct = view.findViewById<ImageView>(R.id.imgOrderProduct)
            val tvQty = view.findViewById<TextView>(R.id.tvOrderQty)

            tvName.text = item.name
            tvPrice.text = item.priceString
            imgProduct.setImageResource(item.imageResId)
            tvQty.text = "x${item.quantity}"

            containerItems.addView(view)

            // Perhitungan Total (item.price sekarang diasumsikan Int)
            totalHarga += (item.price * item.quantity)
        }

        // 3. Tampilkan Total Harga
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        tvTotalPay.text = numberFormat.format(totalHarga)


        // 4. Logic Tombol Bayar (Perbaikan Logika & Mapping)
        btnConfirmPay.setOnClickListener {
            val selectedId = rgPaymentMethods.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(this, "Mohon pilih metode pembayaran dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Keluar dari listener jika belum memilih
            }

            // --- PENTING: Pemeriksaan Keamanan Ulang ---
            // Jika tiba-tiba keranjang kosong di antara onCreate dan klik tombol
            if (CartRepository.cartItems.isEmpty()) {
                Toast.makeText(this, "Keranjang tiba-tiba kosong, tidak ada yang dibayar!", Toast.LENGTH_LONG).show()
                // Pindahkan ke Home atau Cart Activity jika kosong
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
                return@setOnClickListener
            }
            // ---------------------------------------------


            val selectedRadioButton = findViewById<RadioButton>(selectedId)
            val metode = selectedRadioButton.text.toString()
            Toast.makeText(this, "Pembayaran via $metode Berhasil!", Toast.LENGTH_LONG).show()

            // --- START: LOGIKA RIWAYAT PESANAN ---

            // 1. Ambil Data dari Keranjang (Mapping ke CartItem BARU)
            val itemsToSave = CartRepository.cartItems.map {
                com.example.matcone1.data.CartItem(
                    name = it.name,
                    price = it.price, // Menggunakan 'price' (Int) yang sudah diperbaiki
                    quantity = it.quantity,
                    priceString = it.priceString,
                    imageResId = it.imageResId
                )
            }.toList()

            // 2. Buat Objek Pesanan Baru
            val formatter = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("in", "ID"))
            val newOrder = OrderModel(
                orderId = System.currentTimeMillis().toString(),
                date = formatter.format(Date()),
                status = "Diproses",
                items = itemsToSave,
                totalAmount = totalHarga
            )

            // 3. Simpan Pesanan ke HistoryRepository
            HistoryRepository.orderHistory.add(newOrder)

            // 4. KOSONGKAN Keranjang Utama
            CartRepository.cartItems.clear()

            // --- END: LOGIKA RIWAYAT PESANAN ---

            // 5. Navigasi ke Halaman Profil
            val intent = Intent(this, ProfileActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // 5. Tombol Back
        btnBack.setOnClickListener {
            finish()
        }
    }
}