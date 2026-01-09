package com.example.matchatime

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvMatcha: RecyclerView
    private lateinit var adapter: MatchaAdapter
    private var list: ArrayList<MatchaDrink> = arrayListOf()
    private lateinit var catViews: List<TextView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvMatcha = findViewById(R.id.rv_matcha)
        val searchView: SearchView = findViewById(R.id.search_view)

        // ID harus persis dengan yang ada di XML
        catViews = listOf(
            findViewById(R.id.cat_all),
            findViewById(R.id.cat_food),
            findViewById(R.id.cat_drink),
            findViewById(R.id.cat_cookies),
            findViewById(R.id.cat_traditional)
        )

        setupRecyclerView()
        setupCategoryClick()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(q: String?): Boolean = true
            override fun onQueryTextChange(newText: String?): Boolean {
                filterBySearch(newText)
                return true
            }
        })
    }

    private fun setupRecyclerView() {
        list.clear()
        list.addAll(MatchaData.listData)
        adapter = MatchaAdapter(list)

        // GRID 2 KOLOM (Penting!)
        rvMatcha.layoutManager = GridLayoutManager(this, 2)
        rvMatcha.adapter = adapter
    }

    private fun setupCategoryClick() {
        catViews.forEach { view ->
            view.setOnClickListener {
                updateCategoryUI(view)
                filterByCategory(view.text.toString())
            }
        }
    }

    private fun filterByCategory(category: String) {
        val filteredList = when (category) {
            "All" -> MatchaData.listData
            "Cookies" -> MatchaData.listData.filter { it.category == "Cake" }
            else -> MatchaData.listData.filter { it.category == category }
        }
        adapter.setFilteredList(ArrayList(filteredList))
    }

    private fun filterBySearch(query: String?) {
        val filtered = MatchaData.listData.filter {
            it.name.lowercase().contains(query?.lowercase() ?: "")
        }
        adapter.setFilteredList(ArrayList(filtered))
    }

    private fun updateCategoryUI(selected: TextView) {
        catViews.forEach {
            it.setBackgroundResource(R.drawable.bg_cat_unselected)
            it.setTextColor(ContextCompat.getColor(this, R.color.green_primary))
        }
        selected.setBackgroundResource(R.drawable.bg_cat_selected)
        selected.setTextColor(ContextCompat.getColor(this, android.R.color.white))
    }
}