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
import com.partaloski.shelflifesaver.views.fragments.ExpiryFragment
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.models.product.State
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CANCEL
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CONFIRM
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.EXPIRY_REMOVE_ITEM_DIALOG_CONTENT
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.EXPIRY_REMOVE_ITEM_DIALOG_TITLE
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.MANUFACTURER_PART
import com.partaloski.shelflifesaver.utils.helpers.DownloadImageTask
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.time.LocalDate
import java.time.format.DateTimeFormatter


class ExpiryAdapter (val context: Context, var allData: MutableList<ProductExpiryModel>, val fragmentExpiry: ExpiryFragment) :
    RecyclerView.Adapter<ExpiryAdapter.ViewHolder>(){
    inner class ViewHolder(val view: View) : RecyclerView.ViewHolder(view){
        val manufactuerName: TextView
        val productName: TextView
        val expiryDate: TextView
        val isExpired: TextView
        val buttonDelete: Button
        val productThumbnail: ImageView
        val isExpiredImage: ImageView
        init{
            manufactuerName = view.findViewById(R.id.twExpiryManufacturer)
            productName = view.findViewById(R.id.twExpiryProduct)
            productThumbnail = view.findViewById(R.id.ec_productThumbnail)
            expiryDate = view.findViewById(R.id.twExpiryDate)
            isExpired = view.findViewById(R.id.twIsExpired)
            isExpiredImage = view.findViewById(R.id.ec_expiredImage)
            buttonDelete = view.findViewById(R.id.btnExpiryDelete)
        }
    }

    private val fragment: ExpiryFragment = fragmentExpiry

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.expiry_card, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val current: ProductExpiryModel = allData[position]
        DownloadImageTask(holder.productThumbnail).execute(current.product.imageUrl)

        (MANUFACTURER_PART + current.product.manufacturer.name).also {
            holder.manufactuerName.text = it
        }

        holder.productName.text = current.product.name

        val currentDate: LocalDate = LocalDate.now()
        val expiryDate: LocalDate = LocalDate.of(current.expiryDate[0], current.expiryDate[1], current.expiryDate[2])

        holder.expiryDate.text = expiryDate.format(DateTimeFormatter.ISO_LOCAL_DATE)

        if (expiryDate.isBefore(currentDate) or expiryDate.isEqual(currentDate)) {
            State.EXPIRED.name.also { holder.isExpired.text = it }
            holder.isExpiredImage.visibility = View.VISIBLE;
        }

        holder.buttonDelete.setOnClickListener {
            MaterialAlertDialogBuilder(fragment.requireContext())
                .setTitle(String.format(EXPIRY_REMOVE_ITEM_DIALOG_TITLE,))
                .setMessage(String.format(EXPIRY_REMOVE_ITEM_DIALOG_CONTENT, "${current.product.name} (${expiryDate})"))
                .setNegativeButton(BUTTON_CANCEL) { _, _ ->
                }
                .setPositiveButton(BUTTON_CONFIRM) { _, _ ->
                    AppDatabase.deleteExpiry(current.id, fragment)
                }
                .show()
        }
    }

    override fun getItemCount(): Int {
        return allData.size
    }
}