package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class PaymentBankActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_bank)

        findViewById<ImageButton>(R.id.btn_back_bank).setOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btn_confirm_bank).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Transfer Confirmed")
                .setMessage("We will check your payment. Thank you!")
                .setPositiveButton("OK") { _, _ ->
                    CartManager.clearCart()
                    finishAffinity()
                    startActivity(Intent(this, MainActivity::class.java))
                }.show()
        }
    }
}