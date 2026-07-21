package com.example.e_commerce.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerce.R
import com.example.e_commerce.adapters.CategoryAdapter
import com.example.e_commerce.adapters.ProductAdapter
import com.example.e_commerce.models.Category
import com.example.e_commerce.models.Product

class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val rvCategories = view.findViewById<RecyclerView>(R.id.rv_categories)
        val rvProducts = view.findViewById<RecyclerView>(R.id.rv_products)

        // Dummy Categories
        val categories = listOf(
            Category(1, "Electronics"),
            Category(2, "Fashion"),
            Category(3, "Home"),
            Category(4, "Beauty"),
            Category(5, "Sports")
        )

        rvCategories.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = CategoryAdapter(categories) { category ->
            Toast.makeText(context, "Clicked: ${category.name}", Toast.LENGTH_SHORT).show()
        }

        // Dummy Products
        val products = listOf(
            Product(1, "Smartphone X", 999.0, "Latest flagship smartphone"),
            Product(2, "Running Shoes", 89.0, "Comfortable sports shoes"),
            Product(3, "Leather Jacket", 199.0, "Stylish winter wear"),
            Product(4, "Wireless Earbuds", 129.0, "High quality sound"),
            Product(5, "Smart Watch", 249.0, "Track your fitness")
        )

        rvProducts.layoutManager = LinearLayoutManager(context)
        rvProducts.adapter = ProductAdapter(products, R.layout.item_product_vertical) { product ->
            Toast.makeText(context, "Product: ${product.name}", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}
