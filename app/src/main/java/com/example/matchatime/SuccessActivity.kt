package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.progressindicator.LinearProgressIndicator

class SuccessActivity : AppCompatActivity() {

    private lateinit var tvStatusTitle: TextView
    private lateinit var tvStatusDesc: TextView
    private lateinit var progressTracking: LinearProgressIndicator
    private lateinit var btnHome: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        // Inisialisasi View
        tvStatusTitle = findViewById(R.id.tv_status_title)
        tvStatusDesc = findViewById(R.id.tv_status_desc)
        progressTracking = findViewById(R.id.progress_tracking)
        btnHome = findViewById(R.id.btn_back_home)

        // Jalankan simulasi pelacakan
        startTrackingSimulation()

        // Logika tombol kembali
        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Bersihkan tumpukan activity agar tidak bisa back ke halaman sukses
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun startTrackingSimulation() {
        val handler = Handler(Looper.getMainLooper())

        // Step 1: Pesanan Diproses (0 detik)
        tvStatusTitle.text = "Pesanan Diterima"
        tvStatusDesc.text = "Sobat Matcha, pesananmu sedang\nantre untuk diracik."
        progressTracking.setProgress(25, true)

        // Step 2: Barista sedang membuat (3 detik kemudian)
        handler.postDelayed({
            tvStatusTitle.text = "Sedang Diracik"
            tvStatusDesc.text = "Barista kami sedang menyiapkan\nMatcha premium spesial untukmu! 🍵"
            progressTracking.setProgress(60, true)
        }, 4000)

        // Step 3: Kurir Mengantar (7 detik kemudian)
        handler.postDelayed({
            tvStatusTitle.text = "Dalam Perjalanan"
            tvStatusDesc.text = "Yuhu! Kurir sedang menuju ke tempatmu.\nSiap-siap di depan rumah ya! 🛵"
            progressTracking.setProgress(90, true)
        }, 8000)

        // Step 4: Selesai (11 detik kemudian)
        handler.postDelayed({
            tvStatusTitle.text = "Pesanan Sampai!"
            tvStatusDesc.text = "Selamat menikmati Matcha-mu!\nJangan lupa beri bintang 5 ya. ✨"
            progressTracking.setProgress(100, true)

            // Aktifkan tombol kembali
            btnHome.isEnabled = true
            btnHome.text = "Kembali ke Menu Utama"
        }, 12000)
    }
}