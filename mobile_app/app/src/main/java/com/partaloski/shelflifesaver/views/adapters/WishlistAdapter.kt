package com.partaloski.shelflifesaver.views.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.views.fragments.WishlistFragment
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItem
import com.partaloski.shelflifesaver.utils.containers.LabelConstants
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CANCEL
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CONFIRM
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.MANUFACTURER_PART
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.WISHLIST_REMOVE_ITEM_DIALOG_TITLE
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class WishlistAdapter (val context: Context, var allData: MutableList<ProductWishlistItem>, var fragmentWishlist: WishlistFragment) :
    RecyclerView.Adapter<WishlistAdapter.ViewHolder>(){
    inner class ViewHolder(val view: View) : RecyclerView.ViewHolder(view){
        val manufactuerName: TextView
        val productName: TextView
        val quantity: TextView
        val buttonDelete: Button
        val productThumbnail: ImageView
        init{
            manufactuerName = view.findViewById(R.id.twWishManufacturer)
            productName = view.findViewById(R.id.twWishProduct)
            quantity = view.findViewById(R.id.twWishQuantity)
            buttonDelete = view.findViewById(R.id.btnWishlistDelete)
            productThumbnail = view.findViewById(R.id.wc_productThumbnail)
        }
    }

    private var fragment: WishlistFragment

    init{
        fragment = fragmentWishlist
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.wishlist_card, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val current: ProductWishlistItem = allData[position]

        DownloadImageTask(holder.productThumbnail).execute(current.product.imageUrl)

        (MANUFACTURER_PART + current.product.manufacturer.name).also { holder.manufactuerName.text = it }
        holder.productName.text = current.product.name
        holder.quantity.text = current.quantity.toString()
        holder.buttonDelete.setOnClickListener{
            MaterialAlertDialogBuilder(fragment.requireContext())
                .setTitle(WISHLIST_REMOVE_ITEM_DIALOG_TITLE)
                .setMessage(String.format(LabelConstants.WISHLIST_REMOVE_ITEM_DIALOG_CONTENT, current.product.name))
                .setNegativeButton(BUTTON_CANCEL) { _, _ ->
                }
                .setPositiveButton(BUTTON_CONFIRM) { _, _ ->
                    AppDatabase.deleteWishlistItem(current.id, fragment)
                }
                .show()
        }
    }

    override fun getItemCount(): Int {
        return allData.size
    }
}