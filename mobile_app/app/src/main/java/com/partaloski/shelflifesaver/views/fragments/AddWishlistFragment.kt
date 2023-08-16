package com.partaloski.shelflifesaver.views.fragments

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.transferObjects.AddTransfer
import com.partaloski.shelflifesaver.utils.containers.ToastConstants
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask

class AddWishlistFragment : Fragment() {

    private lateinit var buttonConfirm: Button
    private lateinit var barcode: TextView
    private lateinit var quantity: TextView
    private lateinit var productNameTextView: TextView
    private lateinit var productThumbnailImageView: ImageView
    private lateinit var productManufacturerNameTextView: TextView

    companion object {
        lateinit var contextOf: Context
        var goBackTimes = 2
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        buttonConfirm = requireView().findViewById(R.id.btn_aw_confirm)
        barcode = requireView().findViewById(R.id.pw_add_Barcode)
        quantity = requireView().findViewById(R.id.pw_add_Quantity)
        productNameTextView = requireView().findViewById(R.id.pw_productName)
        productThumbnailImageView = requireView().findViewById(R.id.pw_productThumbnail)
        productManufacturerNameTextView =
            requireView().findViewById(R.id.pw_productManufacturerName)

        productNameTextView.text = AddTransfer.scannedProduct.name
        productManufacturerNameTextView.text = AddTransfer.scannedProduct.manufacturer.name
        DownloadImageTask(productThumbnailImageView).execute(AddTransfer.scannedProduct.imageUrl)

        barcode.text = AddTransfer.scannedCode
        buttonConfirm.setOnClickListener {
            if (quantity.text.isNullOrEmpty() || quantity.text.toString().toInt() <= 0) {
                Toast.makeText(
                    this.requireContext(),
                    ToastConstants.WISHLIST_ITEM_ADD_QUANTITY_FAILED,
                    Toast.LENGTH_LONG
                ).show()
            } else {
                AddExpiryFragment.contextOf = requireContext()
                AppDatabase.addWishlistItem(
                    barcode.text.toString(),
                    quantity.text.toString().toInt(),
                    this
                )
            }
        }
    }

    fun notifyOnSuccess() {
        this.findNavController().navigateUp()
        if (AddExpiryFragment.goBackTimes == 2) {
            this.findNavController().navigateUp()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_wishlist, container, false)
    }
}