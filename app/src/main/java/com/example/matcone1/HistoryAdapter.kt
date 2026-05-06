// File: app/src/main/java/com/example/matcone1/HistoryAdapter.kt
package com.example.matcone1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.matcone1.data.OrderModel
import java.text.NumberFormat
import java.util.Locale

class HistoryAdapter(private val historyList: List<OrderModel>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvOrderId: TextView = itemView.findViewById(R.id.tvOrderId)
        val tvOrderDate: TextView = itemView.findViewById(R.id.tvOrderDate)
        val tvOrderSummary: TextView = itemView.findViewById(R.id.tvOrderSummary)
        val tvOrderTotal: TextView = itemView.findViewById(R.id.tvOrderTotal)
        val tvOrderStatus: TextView = itemView.findViewById(R.id.tvOrderStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        // Ambil data dari list (sudah diurutkan di Activity)
        val order = historyList[position]

        // Format Rupiah
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)

        // Set Data
        // orderId.takeLast(6) untuk mengambil 6 digit terakhir, agar terlihat lebih rapi
        holder.tvOrderId.text = "#ORD-" + order.orderId.takeLast(6)
        holder.tvOrderDate.text = order.date
        holder.tvOrderTotal.text = numberFormat.format(order.totalAmount)
        holder.tvOrderStatus.text = order.status

        // Buat Ringkasan Pesanan (Contoh: "3 produk (Ramen x1, Es Teh x2)")
        val totalItems = order.items.sumOf { it.quantity }
        val firstItemName = order.items.firstOrNull()?.name ?: "Item tidak dikenal"

        if (order.items.size > 1) {
            holder.tvOrderSummary.text = "$totalItems produk (${firstItemName} dan lainnya)"
        } else {
            holder.tvOrderSummary.text = "$totalItems produk (${firstItemName})"
        }
    }

    override fun getItemCount(): Int {
        return historyList.size
    }
}