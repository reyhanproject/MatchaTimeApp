package com.example.matchatime

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.matchatime.databinding.ActivitySplashBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menyembunyikan System UI agar Fullscreen (Immersive)
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)

        lifecycleScope.launch {
            // 1. Delay awal sebentar
            delay(1000)

            // 2. Animasi lingkaran membesar
            binding.viewExpandingCircle.animate()
                .scaleX(50f)
                .scaleY(50f)
                .setDuration(800)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .start()

            // 3. Animasi Logo & Teks muncul (Fade In)
            delay(300)
            val fadeInDuration = 600L
            binding.containerContent.animate().alpha(1f).setDuration(fadeInDuration).start()
            binding.tvFooter.animate().alpha(1f).setDuration(fadeInDuration).start()

            // 4. Tunggu sebentar agar user bisa baca
            delay(2000)

            // 5. Pindah ke LoginActivity
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            startActivity(intent)

            // Transisi halus (Fade) saat pindah activity
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }
    }
}