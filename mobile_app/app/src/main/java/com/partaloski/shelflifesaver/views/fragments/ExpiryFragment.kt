package com.partaloski.shelflifesaver.views.fragments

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
import com.partaloski.shelflifesaver.views.adapters.ExpiryAdapter
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.EXPIRY_NO_ITEMS
import java.util.*

class ExpiryFragment : Fragment() {

    private lateinit var textView: TextView
    private lateinit var loadingGif: ImageView
    private lateinit var recyclerView: RecyclerView
    private lateinit var rvAdapter: ExpiryAdapter

    private var expiryList: List<ProductExpiryModel> = Collections.emptyList()

    fun invalidateAdapter() {
        AppDatabase.fetchProductExpiries(this::setData)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById<RecyclerView>(R.id.recyclerExpiries)
        loadingGif = view.findViewById<ImageView>(R.id.pe_loading)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        textView = requireView().findViewById(R.id.tw_exp_noItems)

        AppDatabase.fetchProductExpiries(this::setData)
    }

    private fun setAdapter() {
        try {
            rvAdapter = ExpiryAdapter(
                requireActivity().applicationContext,
                expiryList.toMutableList(),
                this
            )
            recyclerView.adapter = rvAdapter
        } catch (e: Exception) {
            println(e.message)
        }
    }

    fun setData(list: List<ProductExpiryModel>) {
        this.expiryList = list

        loadingGif.visibility = View.INVISIBLE

        if (expiryList.isEmpty()) {
            recyclerView.visibility = RecyclerView.INVISIBLE
            textView.visibility = TextView.VISIBLE
            textView.text = EXPIRY_NO_ITEMS
        } else {
            recyclerView.visibility = RecyclerView.VISIBLE
            textView.visibility = TextView.INVISIBLE
        }

        setAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_expiry, container, false)
    }
}