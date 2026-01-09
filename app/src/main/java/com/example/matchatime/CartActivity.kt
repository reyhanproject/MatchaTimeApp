package com.example.matchatime

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CartActivity : AppCompatActivity() {
    private lateinit var rvCart: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnOrder: MaterialButton
    private lateinit var btnBack: ImageButton
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        rvCart = findViewById(R.id.rv_cart_items)
        tvTotalPrice = findViewById(R.id.tv_total_price)
        btnOrder = findViewById(R.id.btn_order_now)
        btnBack = findViewById(R.id.btn_back_cart)

        setupRecyclerView()
        updateTotalPrice()

        btnBack.setOnClickListener { finish() }

        btnOrder.setOnClickListener {
            if (CartManager.getCartItems().isNotEmpty()) {
                Toast.makeText(this, "Order Success! Thank you.", Toast.LENGTH_LONG).show()
                CartManager.clearCart()
                finish()
            } else {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(CartManager.getCartItems())
        rvCart.layoutManager = LinearLayoutManager(this)
        rvCart.adapter = adapter
    }

    private fun updateTotalPrice() {
        tvTotalPrice.text = CartManager.getTotalPriceFormatted()
    }
}