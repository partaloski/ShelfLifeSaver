package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.models.product.ProductModel
import com.partaloski.shelflifesaver.models.transferObjects.AddTransfer
import com.partaloski.shelflifesaver.models.transferObjects.ViewTransfer
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BARCODE_PART
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.MANUFACTURER_PART
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask

class ProductViewFragment : Fragment() {
    private var product: ProductModel
    private lateinit var buttonBack: Button
    private lateinit var buttonAddExpiry: ImageButton
    private lateinit var buttonAddWishlist: ImageButton

    private lateinit var productName: TextView
    private lateinit var productManufacturer: TextView
    private lateinit var productBarcode: TextView
    private lateinit var productThumbnail: ImageView

    init {
        product = ViewTransfer.product
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        buttonBack = requireView().findViewById(R.id.btn_ProductBack)
        buttonAddExpiry = requireView().findViewById(R.id.pv_addExpiryButton)
        buttonAddWishlist = requireView().findViewById(R.id.pv_addToWishlistButton)

        productName = requireView().findViewById(R.id.tw_ProductName)
        productBarcode = requireView().findViewById(R.id.tw_ProductBarcode)
        productManufacturer = requireView().findViewById(R.id.tw_ProductManufacturer)
        productThumbnail = requireView().findViewById(R.id.pv_productThumbnail)

        DownloadImageTask(productThumbnail).execute(product.imageUrl)
        productName.text = product.name
        (BARCODE_PART + product.barcode).also { productBarcode.text = it }
        (MANUFACTURER_PART + product.manufacturer.name).also { productManufacturer.text = it }

        buttonBack.setOnClickListener {
            findNavController().navigateUp()
        }

        buttonAddWishlist.setOnClickListener {
            AddTransfer.scannedCode = product.barcode
            AddTransfer.scannedProduct = product
            AddWishlistFragment.goBackTimes = 1
            findNavController().navigate(R.id.action_productViewFragment_to_addWishlistFragment)
        }

        buttonAddExpiry.setOnClickListener {
            AddTransfer.scannedCode = product.barcode
            AddTransfer.scannedProduct = product
            AddExpiryFragment.goBackTimes = 2
            findNavController().navigate(R.id.action_productViewFragment_to_addExpiryFragment)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_view, container, false)
    }
}