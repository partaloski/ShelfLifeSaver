package com.partaloski.shelflifesaver.views.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.views.fragments.ProductsFragment
import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.models.transferObjects.ViewTransfer
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BARCODE_PART
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.MANUFACTURER_PART
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask


class ProductsAdapter(
    val context: Context,
    var allData: MutableList<ProductModel>,
    fragment: ProductsFragment
) :
    RecyclerView.Adapter<ProductsAdapter.ViewHolder>() {
    inner class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val productName: TextView
        val productThumbnail: ImageView
        val productManufacturer: TextView
        val productBarcode: TextView
        val openProduct: Button

        init {
            productName = view.findViewById(R.id.twProductName)
            productThumbnail = view.findViewById(R.id.pri_image)
            productManufacturer = view.findViewById(R.id.twProductManufacturer)
            productBarcode = view.findViewById(R.id.twProductBarcode)
            openProduct = view.findViewById(R.id.btnProductOpen)
        }
    }

    private lateinit var fragment: ProductsFragment

    init {
        this.fragment = fragment
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.product_card, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val current: ProductModel = allData[position]
        DownloadImageTask(holder.productThumbnail).execute(current.imageUrl)
        holder.productName.text = current.name
        (MANUFACTURER_PART + current.manufacturer.name).also {
            holder.productManufacturer.text = it
        }
        (BARCODE_PART + current.barcode).also { holder.productBarcode.text = it }

        holder.openProduct.setOnClickListener {
            ViewTransfer.product = current
            fragment.findNavController()
                .navigate(R.id.action_productsFragment_to_productViewFragment)
        }
    }

    override fun getItemCount(): Int {
        return allData.size
    }
}