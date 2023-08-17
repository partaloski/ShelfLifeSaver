package com.partaloski.shelflifesaver.views.fragments

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.transferObjects.AddTransfer
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PRODUCTS_ADD_PLEASE_SELECT_MANUFACTURER
import com.google.android.material.textfield.TextInputLayout
import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerModel
import java.util.*

class AddProductFragment : Fragment() {
    private lateinit var barcodeTextView: TextView
    private lateinit var manufacturerAutoComplete: AutoCompleteTextView
    private lateinit var nameEditText: EditText
    private lateinit var imageUrlEditText: EditText
    private lateinit var confirmButton: Button
    private lateinit var addManufacturerButton: Button

    private var itemSelected: UUID? = null
    private var itemWasSelected: Boolean = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        barcodeTextView = requireView().findViewById(R.id.et_add_ProductBarcode)
        nameEditText = requireView().findViewById(R.id.et_add_ProductName)
        imageUrlEditText = requireView().findViewById(R.id.et_add_ProductImageAvatar)
        manufacturerAutoComplete = requireView().findViewById(R.id.et_add_ProductManufacturer)
        confirmButton = requireView().findViewById(R.id.btn_add_ConfirmAdd)
        addManufacturerButton = requireView().findViewById(R.id.pr_add_AddManufacturerButton)

        contextOf = requireContext()
        barcodeTextView.text = AddTransfer.scannedCode

        manufacturerAutoComplete.isEnabled = false

        AppDatabase.fetchManufacturers(this::setManufacturersCallback)

        addManufacturerButton.setOnClickListener {
            findNavController().navigate(R.id.action_addProductFragment_to_addManufacturerFragment)
        }

        confirmButton.setOnClickListener {
            if (itemWasSelected && nameEditText.text.toString().isNotEmpty()) {
                AppDatabase.addProduct(
                    barcodeTextView.text.toString(),
                    nameEditText.text.toString(),
                    itemSelected!!,
                    imageUrlEditText.text.toString(),
                    this
                )
            } else {
                Toast.makeText(
                    requireContext(),
                    PRODUCTS_ADD_PLEASE_SELECT_MANUFACTURER,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    }

    private fun setManufacturersCallback(manufacturers: List<ManufacturerModel>): Unit{
        val adapter = ArrayAdapter(
            requireContext(),
            R.layout.fragment_add_product_manufacturer_item,
            manufacturers.map { p -> p.name })
        val textField =
            requireView().findViewById<TextInputLayout>(R.id.et_add_ProductManufacturerLabel)
        (textField.editText as? AutoCompleteTextView)?.setAdapter(adapter)

        manufacturerAutoComplete.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                itemSelected = manufacturers.get(position).id;
                itemWasSelected = true
            }

        manufacturerAutoComplete.isEnabled = true
    }

    companion object {
        public lateinit var contextOf: Context
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_product, container, false)
    }
}