package com.partaloski.shelflifesaver.utils.helpers

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.AsyncTask
import android.widget.ImageView
import com.partaloski.shelflifesaver.R
import java.io.InputStream
import java.net.URL
import java.util.*

class DownloadImageTask(var bmImage: ImageView) :
    AsyncTask<String?, Void?, Bitmap?>() {
    override fun doInBackground(vararg url: String?): Bitmap? {
        var mIcon11: Bitmap? = null
        try {
            if (url.isNullOrEmpty() || url.get(0)!!.isNullOrEmpty()) {
                return null;
            }

            val finalUrl = url.get(0)
            val `in`: InputStream = URL(finalUrl).openStream()
            mIcon11 = BitmapFactory.decodeStream(`in`)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return mIcon11
    }

    override fun onPostExecute(result: Bitmap?) {
        if (!Objects.isNull(result)) {
            bmImage.setImageBitmap(result)
        } else {
            bmImage.setImageResource(R.drawable.product_default_thumb)
        }
    }
}