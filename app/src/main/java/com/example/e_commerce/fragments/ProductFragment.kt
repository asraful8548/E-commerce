package com.example.e_commerce.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerce.R
import com.example.e_commerce.adapters.ProductAdapter
import com.example.e_commerce.models.Product

class ProductFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_product, container, false)

        val rvAllProducts = view.findViewById<RecyclerView>(R.id.rv_all_products)

        val products = listOf(
            Product(1, "Smartphone X", 999.0, "Latest flagship smartphone"),
            Product(2, "Running Shoes", 89.0, "Comfortable sports shoes"),
            Product(3, "Leather Jacket", 199.0, "Stylish winter wear"),
            Product(4, "Wireless Earbuds", 129.0, "High quality sound"),
            Product(5, "Smart Watch", 249.0, "Track your fitness"),
            Product(6, "Laptop Pro", 1499.0, "Power for your work"),
            Product(7, "Camera Z", 799.0, "Capture every moment"),
            Product(8, "Headphones", 199.0, "Noise cancelling")
        )

        rvAllProducts.layoutManager = GridLayoutManager(context, 3)
        rvAllProducts.adapter = ProductAdapter(products, R.layout.item_product_grid) { product ->
            Toast.makeText(context, "Clicked: ${product.name}", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}
