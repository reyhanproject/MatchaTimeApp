package com.example.matchatime

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.matchatime.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. CEK STATUS LOGIN (Auto Login)
        val sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE)
        if (sharedPref.getBoolean("is_logged_in", false)) {
            navigateToMain()
        }

        // 2. TOMBOL LOGIN (ID: btnLogin) - Teksnya sekarang "Sign In"
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Mohon isi Email dan Password!", Toast.LENGTH_SHORT).show()
            } else {
                // Simulasi Login Sukses
                val userName = email.substringBefore("@").lowercase().replaceFirstChar { it.uppercase() }
                Toast.makeText(this, "Selamat Datang Kembali, $userName!", Toast.LENGTH_SHORT).show()
                saveSessionAndNavigate(userName, email)
            }
        }

        // 3. TEKS BAWAH -> PINDAH KE REGISTER (ID: tvGoToRegister)
        binding.tvGoToRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // 4. LUPA PASSWORD
        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Fitur Reset Password segera hadir!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveSessionAndNavigate(name: String, email: String) {
        val sharedPref = getSharedPreferences("UserSession", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putBoolean("is_logged_in", true)
            putString("user_name", name)
            putString("user_email", email)
            apply()
        }
        navigateToMain()
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}