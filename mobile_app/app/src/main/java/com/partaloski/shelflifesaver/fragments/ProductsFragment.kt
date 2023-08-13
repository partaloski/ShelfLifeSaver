package com.partaloski.shelflifesaver.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.adapters.ProductsAdapter
import com.partaloski.shelflifesaver.database.AppDatabase
import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.NO_PRODUCTS
import java.util.*

class ProductsFragment : Fragment() {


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

        AppDatabase.fetchProducts("", this::setData)

        setAdapter()
    }

    fun setData(products: List<ProductModel>) {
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