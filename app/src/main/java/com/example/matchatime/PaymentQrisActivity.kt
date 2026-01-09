package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class PaymentQrisActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_qris)

        val tvTotal: TextView = findViewById(R.id.tv_total_qris)
        val btnConfirm: MaterialButton = findViewById(R.id.btn_confirm_qris)
        val btnBack: ImageButton = findViewById(R.id.btn_back_qris)

        // Ambil data total dari CartManager
        val total = CartManager.getTotalPrice()
        tvTotal.text = "$${String.format("%.2f", total)}"

        btnBack.setOnClickListener { finish() }

        btnConfirm.setOnClickListener {
            showSuccessDialog()
        }
    }

    private fun showSuccessDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Payment Confirmed")
        builder.setMessage("Your payment is being processed. Thank you for choosing MatchaTime!")
        builder.setPositiveButton("Back to Home") { _, _ ->
            // Bersihkan keranjang belanja
            CartManager.clearCart()

            // Tutup semua activity dan kembali ke halaman utama
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        builder.setCancelable(false)
        builder.show()
    }
}