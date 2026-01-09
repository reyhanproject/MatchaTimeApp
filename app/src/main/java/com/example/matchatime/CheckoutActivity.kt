package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val etTable: EditText = findViewById(R.id.et_table_number)
        val tvTotalFinal: TextView = findViewById(R.id.tv_total_final)
        val tvSubtotal: TextView = findViewById(R.id.tv_subtotal)
        val tvSummaryPrice: TextView = findViewById(R.id.tv_summary_price)
        val rgPayment: RadioGroup = findViewById(R.id.rg_payment_method)
        val btnPay: MaterialButton = findViewById(R.id.btn_pay_now)
        val btnBack: ImageButton = findViewById(R.id.btn_back_checkout)

        // Set Data Harga
        val total = CartManager.getTotalPrice()
        val formattedTotal = "$${String.format("%.2f", total)}"
        tvTotalFinal.text = formattedTotal
        tvSubtotal.text = formattedTotal
        tvSummaryPrice.text = formattedTotal

        btnBack.setOnClickListener { finish() }

        btnPay.setOnClickListener {
            val tableNum = etTable.text.toString()
            val selectedMethodId = rgPayment.checkedRadioButtonId

            if (tableNum.isEmpty()) {
                Toast.makeText(this, "Masukkan nomor meja dulu ya!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedMethodId == -1) {
                Toast.makeText(this, "Pilih metode pembayaran dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cek metode mana yang dipilih
            when (selectedMethodId) {
                R.id.rb_cash -> {
                    showSuccessDialog("Pesanan Meja $tableNum Berhasil!", "Silakan bayar tunai di kasir.")
                }
                R.id.rb_qris -> {
                    startActivity(Intent(this, PaymentQrisActivity::class.java))
                }
                R.id.rb_bank -> {
                    startActivity(Intent(this, PaymentBankActivity::class.java))
                }
            }
        }
    }

    private fun showSuccessDialog(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK") { _, _ ->
                CartManager.clearCart()
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
            .setCancelable(false)
            .show()
    }
}