package com.example.matchatime

import java.util.Locale

object CartManager {
    private val cartItems = mutableListOf<MatchaDrink>()

    fun addItem(drink: MatchaDrink) {
        val existingItem = cartItems.find { it.name == drink.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(drink.copy(quantity = 1))
        }
    }

    fun getCartItems(): List<MatchaDrink> = cartItems

    fun getTotalPrice(): Double {
        var total = 0.0
        for (item in cartItems) {
            // Menghapus tanda $ dan mengubah string ke double
            val priceClean = item.price.replace("$", "").toDouble()
            total += priceClean * item.quantity
        }
        return total
    }

    fun getTotalPriceFormatted(): String {
        return String.format(Locale.US, "$%.2f", getTotalPrice())
    }

    fun clearCart() {
        cartItems.clear()
    }
}