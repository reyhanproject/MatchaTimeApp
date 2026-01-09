package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RatingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rating)

        val ratingBar: RatingBar = findViewById(R.id.ratingBar)
        val btnSubmit: Button = findViewById(R.id.btn_submit_rating)

        btnSubmit.setOnClickListener {
            val score = ratingBar.rating
            if (score > 0) {
                Toast.makeText(this, "Review Berhasil Dikirim!", Toast.LENGTH_SHORT).show()
                // Kembali ke Dashboard
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Berikan rating terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}