package com.example.matchatime

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.matchatime.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Sembunyikan ActionBar bawaan jika ingin tampilan full custom
        supportActionBar?.hide()

        // AMBIL DATA DARI SHARED PREFERENCES
        val sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE)
        val savedName = sharedPref.getString("user_name", "Lindan Maulana")
        val savedEmail = sharedPref.getString("user_email", "Web Developer")

        binding.tvUserName.text = savedName
        binding.tvUserEmail.text = savedEmail

        // 1. Hubungi CS (Implicit Intent)
        binding.btnContact.setOnClickListener {
            val phoneNumber = "081234567890"
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            startActivity(intent)
        }

        // 2. Bagikan Aplikasi (Implicit Intent)
        binding.btnShare.setOnClickListener {
            val textToShare = "Halo! Cobain aplikasi Matcha Time deh, minumannya enak banget! 🍵"
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, textToShare)
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan via..."))
        }

        // 3. Logout dengan Dialog Cantik
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Keluar Akun")
                .setMessage("Apakah kamu yakin ingin meninggalkan Matcha Time?")
                .setPositiveButton("Ya, Keluar") { _, _ ->
                    val editor = sharedPref.edit()
                    editor.clear()
                    editor.apply()

                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}