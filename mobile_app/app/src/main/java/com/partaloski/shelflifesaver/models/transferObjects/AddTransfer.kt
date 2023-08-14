package com.partaloski.shelflifesaver.models.transferObjects

import com.partaloski.shelflifesaver.models.product.ProductModel

class AddTransfer {
    companion object{
        lateinit var scannedCode:String
        lateinit var scannedProduct: ProductModel
    }
}