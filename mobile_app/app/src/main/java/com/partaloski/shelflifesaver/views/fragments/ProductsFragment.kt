package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.views.adapters.ProductsAdapter
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.LOADING
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.NO_PRODUCTS
import java.util.*

class ProductsFragment : Fragment() {

    private lateinit var inputSearch: TextInputEditText
    private lateinit var searchButton: ImageButton
    private lateinit var textView: TextView
    private lateinit var loadingGif: ImageView
    private lateinit var recyclerView: RecyclerView
    private lateinit var rvAdapter: ProductsAdapter

    private var productsList: List<ProductModel> = Collections.emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        textView = view.findViewById<TextView>(R.id.pr_title)
        loadingGif = view.findViewById<ImageView>(R.id.pr_loading)
        recyclerView = view.findViewById<RecyclerView>(R.id.recyclerProducts)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        searchButton = view.findViewById(R.id.pv_searchButton)
        inputSearch = view.findViewById(R.id.pv_searchField)

        searchButton.setOnClickListener {
            val text = inputSearch.text
            println("SEARCHING WITH ${text.toString()}")

            this.loadingGif.visibility = View.VISIBLE
            this.recyclerView.visibility = View.INVISIBLE
            this.textView.text = LOADING
            this.textView.visibility = View.VISIBLE
            this.inputSearch.isEnabled = false
            this.searchButton.isEnabled = false

            AppDatabase.fetchProducts(text.toString(), this::setData)
        }

        AppDatabase.fetchProducts("", this::setData)

        setAdapter()
    }

    fun setData(products: List<ProductModel>) {
        this.inputSearch.isEnabled = true
        this.searchButton.isEnabled = true

        this.productsList = products

        loadingGif.visibility = View.INVISIBLE

        if (this.productsList.isEmpty()) {
            this.textView.text = NO_PRODUCTS
        } else {
            this.recyclerView.visibility = View.VISIBLE
            this.textView.visibility = View.INVISIBLE
        }

        setAdapter()
    }

    fun setAdapter() {
        try {
            rvAdapter = ProductsAdapter(
                requireActivity().applicationContext,
                productsList.toMutableList(),
                this
            )
            recyclerView.adapter = rvAdapter
        } catch (e: Exception) {
            println(e.message)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_products, container, false)
    }
}