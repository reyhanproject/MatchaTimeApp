package com.example.matchatime

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(private val cartItems: List<MatchaDrink>) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_cart_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_cart_name)
        val tvDesc: TextView = itemView.findViewById(R.id.tv_cart_desc)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_cart_price)
        val tvQuantity: TextView = itemView.findViewById(R.id.tv_cart_quantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart_product, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount(): Int = cartItems.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.imgPhoto.setImageResource(item.imageResId)
        holder.tvName.text = item.name
        holder.tvDesc.text = item.description
        holder.tvPrice.text = item.price
        holder.tvQuantity.text = "${item.quantity} ∨"
    }
}