package com.partaloski.shelflifesaver.views.fragments

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.DatePicker
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.transferObjects.AddTransfer
import com.partaloski.shelflifesaver.utils.helpers.DateHelper
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask

class AddExpiryFragment : Fragment() {

    private lateinit var buttonConfirm: Button
    private lateinit var barcode: TextView
    private lateinit var date: DatePicker
    private lateinit var productNameTextView: TextView
    private lateinit var productThumbnailImageView: ImageView
    private lateinit var productManufacturerNameTextView: TextView

    companion object{
        lateinit var contextOf: Context
        var goBackTimes = 2
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        buttonConfirm = requireView().findViewById(R.id.btn_ae_confirm)
        barcode = requireView().findViewById(R.id.pe_add_Barcode)
        date = requireView().findViewById(R.id.input_ae_Date)
        date.minDate = System.currentTimeMillis()
        barcode.text = AddTransfer.scannedCode

        productNameTextView = requireView().findViewById(R.id.pe_productName)
        productThumbnailImageView = requireView().findViewById(R.id.pe_productThumbnail)
        productManufacturerNameTextView =
            requireView().findViewById(R.id.pe_productManufacturerName)

        productNameTextView.text = AddTransfer.scannedProduct.name
        productManufacturerNameTextView.text = AddTransfer.scannedProduct.manufacturer.name
        DownloadImageTask(productThumbnailImageView).execute(AddTransfer.scannedProduct.imageUrl)

        buttonConfirm.setOnClickListener{
            contextOf = requireContext()
            AppDatabase.addExpiry(AddTransfer.scannedCode, DateHelper.convertToString(date), this)
        }
    }

    fun notifyOnSuccess(){
        this.findNavController().navigateUp()
        if(goBackTimes == 2){
            this.findNavController().navigateUp()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_expiry, container, false)
    }
}