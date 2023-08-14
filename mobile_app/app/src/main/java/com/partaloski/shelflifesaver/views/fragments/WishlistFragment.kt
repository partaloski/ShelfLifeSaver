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
import com.partaloski.shelflifesaver.views.adapters.WishlistAdapter
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItem
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.WISHLIST_NO_ITEMS
import java.util.*

class WishlistFragment : Fragment() {

    private lateinit var loadingGif: ImageView
    private lateinit var recyclerView: RecyclerView
    private lateinit var rvAdapter: WishlistAdapter
    private lateinit var textView: TextView
    private var items: List<ProductWishlistItem> = Collections.emptyList()

    fun invalidateAdapter() {
        AppDatabase.fetchProductWishlist(this::setData)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        textView = requireView().findViewById(R.id.tw_wl_noItems)
        loadingGif = view.findViewById(R.id.pw_loading)
        recyclerView = requireView().findViewById(R.id.recyclerWishlist)
        recyclerView.layoutManager = LinearLayoutManager(activity)

        AppDatabase.fetchProductWishlist(this::setData)
    }

    fun setAdapter() {
        try {
            rvAdapter = WishlistAdapter(
                requireActivity().applicationContext,
                this.items.toMutableList(),
                this
            )
            recyclerView.adapter = rvAdapter
        } catch (e: Exception) {
            println(e.message)
        }
    }

    fun setData(list: List<ProductWishlistItem>) {
        this.items = list

        loadingGif.visibility = View.INVISIBLE

        if (this.items.isEmpty()) {
            recyclerView.visibility = RecyclerView.INVISIBLE
            textView.visibility = TextView.VISIBLE
            textView.text = WISHLIST_NO_ITEMS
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
        return inflater.inflate(R.layout.fragment_wishlist, container, false)
    }
}