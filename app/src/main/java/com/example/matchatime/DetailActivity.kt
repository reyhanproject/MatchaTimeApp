package com.example.matchatime

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_DRINK = "extra_drink"
    }

    private var currentQuantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Binding Views
        val tvName: TextView = findViewById(R.id.tv_detail_name)
        val tvPrice: TextView = findViewById(R.id.tv_detail_price)
        val tvDescription: TextView = findViewById(R.id.tv_detail_description)
        val ivPhoto: ImageView = findViewById(R.id.iv_detail_photo)
        val tvQuantity: TextView = findViewById(R.id.tv_quantity_detail)

        val btnBack: ImageButton = findViewById(R.id.btn_back)
        val btnMinus: TextView = findViewById(R.id.btn_minus) // Diubah ke TextView sesuai XML pill
        val btnPlus: TextView = findViewById(R.id.btn_plus)   // Diubah ke TextView sesuai XML pill
        val btnBuyNow: MaterialButton = findViewById(R.id.btn_buy_now)

        // Ambil Data
        val drink = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_DRINK, MatchaDrink::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_DRINK)
        }

        drink?.let { data ->
            tvName.text = data.name
            tvPrice.text = data.price
            tvDescription.text = data.description
            ivPhoto.setImageResource(data.imageResId)

            // Logic Quantity
            btnPlus.setOnClickListener {
                currentQuantity++
                tvQuantity.text = currentQuantity.toString()
            }

            btnMinus.setOnClickListener {
                if (currentQuantity > 1) {
                    currentQuantity--
                    tvQuantity.text = currentQuantity.toString()
                }
            }

            // Logic Order
            btnBuyNow.setOnClickListener {
                repeat(currentQuantity) { CartManager.addItem(data) }
                Toast.makeText(this, "$currentQuantity ${data.name} ordered!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

        btnBack.setOnClickListener { finish() }
    }
}