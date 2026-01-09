package com.example.matchatime

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class MatchaAdapter(private var listMatcha: ArrayList<MatchaDrink>) : RecyclerView.Adapter<MatchaAdapter.ListViewHolder>() {

    fun setFilteredList(filteredList: ArrayList<MatchaDrink>) {
        this.listMatcha = filteredList
        notifyDataSetChanged()
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.imgProduct)
        val tvName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvDescription: TextView = itemView.findViewById(R.id.tvProductDesc)
        val tvPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val btnAdd: MaterialCardView = itemView.findViewById(R.id.btn_add_to_cart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_matcha_product, parent, false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int = listMatcha.size

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val drink = listMatcha[position]

        holder.imgPhoto.setImageResource(drink.imageResId)
        holder.tvName.text = drink.name
        holder.tvDescription.text = drink.description
        holder.tvPrice.text = drink.price

        holder.itemView.setOnClickListener {
            val intentDetail = Intent(holder.itemView.context, DetailActivity::class.java)
            intentDetail.putExtra("EXTRA_DRINK", drink) // Pastikan key sama dengan di DetailActivity
            holder.itemView.context.startActivity(intentDetail)
        }

        holder.btnAdd.setOnClickListener {
            CartManager.addItem(drink)
            Toast.makeText(holder.itemView.context, "${drink.name} added to cart!", Toast.LENGTH_SHORT).show()
        }
    }
}