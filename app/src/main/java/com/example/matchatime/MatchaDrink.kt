package com.example.matchatime

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MatchaDrink(
    val name: String,
    val description: String,
    val price: String,
    val imageResId: Int,
    val category: String, // Field baru untuk kategori
    var quantity: Int = 0
) : Parcelable {
    fun getPriceDouble(): Double {
        return try {
            price.replace("$", "").trim().toDouble()
        } catch (e: Exception) {
            0.0
        }
    }
}