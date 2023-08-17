package com.partaloski.shelflifesaver.repository.database

import android.content.Context
import android.os.Handler
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.gson.Gson
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.api.client.FamilyApiClient
import com.partaloski.shelflifesaver.repository.api.client.ManufacturersApiClient
import com.partaloski.shelflifesaver.repository.api.client.ProductsApiClient
import com.partaloski.shelflifesaver.utils.context.ApplicationContext
import com.partaloski.shelflifesaver.utils.context.AuthorizationContext
import com.partaloski.shelflifesaver.views.fragments.*
import com.partaloski.shelflifesaver.models.family.FamilyCreationModel
import com.partaloski.shelflifesaver.models.family.FamilyJoiningModel
import com.partaloski.shelflifesaver.models.family.FamilyModel
import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerCreationModel
import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerModel
import com.partaloski.shelflifesaver.models.product.*
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryCreationModel
import com.partaloski.shelflifesaver.models.product.expiry.ProductExpiryModel
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItem
import com.partaloski.shelflifesaver.models.product.wishlist.ProductWishlistItemCreationModel
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.EXPIRY_FETCH_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.EXPIRY_ITEM_ADD_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.EXPIRY_ITEM_ADD_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.EXPIRY_ITEM_DELETE_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.EXPIRY_ITEM_DELETE_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_CREATE_FAIL
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_CREATE_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_FETCH_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_JOIN_FAILURE
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_JOIN_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_LEFT_FAILURE
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.FAMILY_LEFT_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.MANUFACTURERS_ADD_FAILURE
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.MANUFACTURERS_ADD_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.MANUFACTURERS_FETCH_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PLEASE_CONTACT_ADMINISTRATOR
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PRODUCTS_ADD_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PRODUCTS_ADD_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.PRODUCTS_FETCH_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.WISHLIST_FETCH_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.WISHLIST_ITEM_ADD_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.WISHLIST_ITEM_ADD_SUCCESS
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.WISHLIST_ITEM_DELETE_FAILED
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.WISHLIST_ITEM_DELETE_SUCCESS
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import java.util.Objects.isNull

class AppDatabase {
    companion object {
        private var products: MutableList<ProductModel> = Collections.emptyList()
        private var manufacturers: MutableList<ManufacturerModel> = Collections.emptyList()
        private var expiries: MutableList<ProductExpiryModel> = Collections.emptyList()
        private var wishlist: MutableList<ProductWishlistItem> = Collections.emptyList()
        private var isLoading: Boolean = false


        fun getManufacturers(): List<ManufacturerModel> {
            return manufacturers.toList();
        }

        fun getManufacturersByCreated(): List<ManufacturerModel> {
            return manufacturers.toList().sortedBy { i -> i.createdAt };
        }

        private fun setManufacturers(data: List<ManufacturerModel>) {
            this.manufacturers = data.toMutableList()
        }

        fun getProducts(): List<ProductModel> {
            return products.toList();
        }

        private fun setProducts(data: List<ProductModel>) {
            this.products = data.toMutableList()
        }

        fun getExpiriesList(): List<ProductExpiryModel> {
            return expiries.toList();
        }

        private fun setExpiries(data: List<ProductExpiryModel>) {
            this.expiries = data.toMutableList()
        }

        fun getProductWishlist(): List<ProductWishlistItem> {
            return wishlist.toList();
        }

        private fun setProductWishlist(data: List<ProductWishlistItem>) {
            this.wishlist = data.toMutableList()
        }

        fun isLoading(): Boolean {
            return isLoading
        }

        fun refreshData() {
            fetchManufacturers(this::setManufacturers)
            fetchProducts("", this::setProducts)
            fetchProductExpiries(this::setExpiries)
            fetchProductWishlist(this::setProductWishlist)
        }

        fun fetchFamily(callback: (data: FamilyModel?) -> Unit) {
            FamilyApiClient.getInstance().getFamily()
                .enqueue(object : Callback<FamilyModel> {
                    override fun onResponse(
                        call: Call<FamilyModel>,
                        response: Response<FamilyModel>
                    ) {
                        if (response.isSuccessful) {
                            callback(if (isNull(response.body())) null else response.body())
                        } else if (response.code() == 404) {
                            callback(null)
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(FAMILY_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                            callback(null)
                        }
                    }

                    override fun onFailure(call: Call<FamilyModel>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(FAMILY_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        callback(null)
                    }
                })
        }

        fun addFamily(familyName: String, callback: () -> Unit) {
            val creationModel = FamilyCreationModel(familyName)

            FamilyApiClient.getInstance().createFamily(creationModel)
                .enqueue(object : Callback<FamilyModel> {
                    override fun onResponse(
                        call: Call<FamilyModel>,
                        response: Response<FamilyModel>
                    ) {
                        if (response.isSuccessful) {
                            callback()
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                FAMILY_CREATE_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(FAMILY_CREATE_FAIL, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                        }
                    }

                    override fun onFailure(call: Call<FamilyModel>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(FAMILY_CREATE_FAIL, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                    }
                })
        }

        fun leaveFamily(callback: (data: FamilyModel?) -> Unit) {
            FamilyApiClient.getInstance().deleteFamily()
                .enqueue(object : Callback<String> {
                    override fun onResponse(call: Call<String>, response: Response<String>) {
                        if (response.isSuccessful) {
                            callback(null)
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                FAMILY_LEFT_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(FAMILY_LEFT_FAILURE, response.message()),
                                Toast.LENGTH_LONG
                            )
                        }
                    }

                    override fun onFailure(call: Call<String>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(FAMILY_LEFT_FAILURE, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                    }
                })
        }

        fun joinFamily(code: String, callback: () -> Unit) {
            val joiningModel = FamilyJoiningModel(code)

            FamilyApiClient.getInstance().joinFamily(joiningModel)
                .enqueue(object : Callback<String> {
                    override fun onResponse(call: Call<String>, response: Response<String>) {
                        if (response.isSuccessful) {
                            callback()
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                FAMILY_JOIN_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(FAMILY_JOIN_FAILURE, response.message()),
                                Toast.LENGTH_LONG
                            )
                        }
                    }

                    override fun onFailure(call: Call<String>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(FAMILY_JOIN_FAILURE, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                    }
                })
        }

        fun fetchProductByBarcode(barcode: String, fragment: BarcodeFragment): Unit {
            ProductsApiClient.getInstance().getProductByBarcode(barcode)
                .enqueue(object : Callback<ProductModel> {
                    override fun onResponse(
                        call: Call<ProductModel>,
                        response: Response<ProductModel>
                    ) {
                        if (response.isSuccessful) {
                            fragment.productResultCallback(response.body()!!)
                            return;
                        } else {
                            fragment.productResultCallback(null)
                        }
                    }

                    override fun onFailure(
                        call: Call<ProductModel>,
                        t: Throwable
                    ) {
                        fragment.productResultCallback(null)
                    }
                })
        }

        fun fetchManufacturers(callback: (data: List<ManufacturerModel>) -> Unit) {
            isLoading = true
            ManufacturersApiClient.getInstance().getManufacturers(null)
                .enqueue(object : Callback<MutableList<ManufacturerModel>> {
                    override fun onResponse(
                        call: Call<MutableList<ManufacturerModel>>,
                        response: Response<MutableList<ManufacturerModel>>
                    ) {
                        if (response.isSuccessful) {
                            manufacturers = response.body()!!
                            callback(response.body()!!)
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(
                                    MANUFACTURERS_FETCH_FAILED,
                                    PLEASE_CONTACT_ADMINISTRATOR
                                ),
                                Toast.LENGTH_LONG
                            )
                            callback(Collections.emptyList())
                        }
                        isLoading = false
                    }

                    override fun onFailure(
                        call: Call<MutableList<ManufacturerModel>>,
                        t: Throwable
                    ) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(MANUFACTURERS_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        callback(Collections.emptyList())
                        isLoading = false
                    }
                })
        }

        fun addManufacturer(name: String, fragment: AddManufacturerFragment) {
            isLoading = true
            val creationModel = ManufacturerCreationModel(name)
            ManufacturersApiClient.getInstance().addManufacturer(creationModel)
                .enqueue(object : Callback<ManufacturerModel> {
                    override fun onResponse(
                        call: Call<ManufacturerModel>,
                        response: Response<ManufacturerModel>
                    ) {
                        if (response.isSuccessful) {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                MANUFACTURERS_ADD_SUCCESS,
                                Toast.LENGTH_SHORT
                            )

                            manufacturers.add(0, response.body()!!)

                            notifyAddMFragmentOnSuccess(fragment)
                        } else {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                String.format(MANUFACTURERS_ADD_FAILURE, response.message()),
                                Toast.LENGTH_LONG
                            )
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<ManufacturerModel>, t: Throwable) {
                        notifyWithToastMessage(
                            fragment.requireContext(),
                            String.format(MANUFACTURERS_ADD_FAILURE, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        isLoading = false
                    }
                })
        }

        fun fetchProducts(searchValue: String, callback: (data: List<ProductModel>) -> Unit) {
            isLoading = true
            ProductsApiClient.getInstance().getProducts(searchValue)
                .enqueue(object : Callback<MutableList<ProductModel>> {
                    override fun onResponse(
                        call: Call<MutableList<ProductModel>>,
                        response: Response<MutableList<ProductModel>>
                    ) {
                        if (response.isSuccessful) {
                            products = response.body()!!
                            callback(response.body()!!)
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(PRODUCTS_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                            println(response.code())
                            println(response.message())
                            println(Gson().toJson(response.errorBody()))
                            callback(Collections.emptyList())
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<MutableList<ProductModel>>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(PRODUCTS_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        callback(Collections.emptyList())
                        println(t.message)
                        t.printStackTrace()
                        isLoading = false
                    }
                })
        }

        fun addProduct(
            barcode: String,
            name: String,
            manufacturerId: UUID,
            imageUrl: String,
            fragment: AddProductFragment
        ) {
            isLoading = true

            val productCreationModel =
                ProductCreationModel(
                    barcode,
                    name,
                    null,
                    imageUrl.ifEmpty { null },
                    manufacturerId
                )
            ProductsApiClient.getInstance().addProduct(productCreationModel)
                .enqueue(object : Callback<ProductModel> {
                    override fun onResponse(
                        call: Call<ProductModel>,
                        response: Response<ProductModel>
                    ) {
                        if (response.isSuccessful) {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                PRODUCTS_ADD_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                            isLoading = false
                            refreshData()
                            notifyAddFragmentOnSuccess(fragment)
                        } else {
                            Toast.makeText(
                                AddProductFragment.contextOf,
                                String.format(PRODUCTS_ADD_FAILED, response.message()),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<ProductModel>, t: Throwable) {
                        Toast.makeText(
                            AddProductFragment.contextOf,
                            String.format(PRODUCTS_ADD_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_SHORT
                        ).show()
                        isLoading = false
                    }
                })
        }

        fun fetchProductExpiries(callback: (data: List<ProductExpiryModel>) -> Unit) {
            isLoading = true
            ProductsApiClient.getInstance().getExpiryList(State.ALL.name)
                .enqueue(object : Callback<MutableList<ProductExpiryModel>> {
                    override fun onResponse(
                        call: Call<MutableList<ProductExpiryModel>>,
                        response: Response<MutableList<ProductExpiryModel>>
                    ) {
                        if (response.isSuccessful) {
                            expiries = response.body()!!
                            callback(expiries)
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(EXPIRY_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                            callback(Collections.emptyList())
                        }
                        isLoading = false
                    }

                    override fun onFailure(
                        call: Call<MutableList<ProductExpiryModel>>,
                        t: Throwable
                    ) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(EXPIRY_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        callback(Collections.emptyList())
                        isLoading = false
                    }
                })
        }

        fun addExpiry(
            barcode: String,
            expiryDate: String,
            fragment: AddExpiryFragment
        ) {
            isLoading = true
            val expiryCreationModel = ProductExpiryCreationModel(barcode, expiryDate)
            ProductsApiClient.getInstance().addExpiry(expiryCreationModel)
                .enqueue(object : Callback<ProductExpiryModel> {
                    override fun onResponse(
                        call: Call<ProductExpiryModel>,
                        response: Response<ProductExpiryModel>
                    ) {
                        if (response.isSuccessful) {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                EXPIRY_ITEM_ADD_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                            expiries.add(0, response.body()!!)
                            fragment.notifyOnSuccess()
                        } else {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                String.format(EXPIRY_ITEM_ADD_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<ProductExpiryModel>, t: Throwable) {
                        notifyWithToastMessage(
                            fragment.requireContext(),
                            String.format(EXPIRY_ITEM_ADD_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        isLoading = false
                    }
                })
        }

        fun deleteExpiry(
            id: UUID,
            fragment: ExpiryFragment
        ) {
            isLoading = true
            ProductsApiClient.getInstance().deleteExpiry(id).enqueue(object : Callback<String> {
                override fun onResponse(
                    call: Call<String>,
                    response: Response<String>
                ) {
                    if (response.isSuccessful) {
                        notifyWithToastMessage(
                            fragment.requireContext(),
                            EXPIRY_ITEM_DELETE_SUCCESS,
                            Toast.LENGTH_SHORT
                        )
                        notifyDeleteExpiryFragment(fragment, id)
                    } else {
                        notifyWithToastMessage(
                            fragment.requireContext(),
                            String.format(EXPIRY_ITEM_DELETE_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                    }
                    isLoading = false
                }

                override fun onFailure(call: Call<String>, t: Throwable) {
                    notifyWithToastMessage(
                        fragment.requireContext(),
                        String.format(EXPIRY_ITEM_DELETE_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                        Toast.LENGTH_LONG
                    )
                    isLoading = false
                }
            })
        }

        fun fetchProductWishlist(callback: (list: List<ProductWishlistItem>) -> Unit) {
            isLoading = true
            ProductsApiClient.getInstance().getWishlist()
                .enqueue(object : Callback<MutableList<ProductWishlistItem>> {
                    override fun onResponse(
                        call: Call<MutableList<ProductWishlistItem>>,
                        response: Response<MutableList<ProductWishlistItem>>
                    ) {
                        if (response.isSuccessful) {
                            wishlist = response.body()!!
                            callback(wishlist)
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(WISHLIST_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                                Toast.LENGTH_LONG
                            )
                            callback(Collections.emptyList())
                        }
                        isLoading = false
                    }

                    override fun onFailure(
                        call: Call<MutableList<ProductWishlistItem>>,
                        t: Throwable
                    ) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(WISHLIST_FETCH_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        callback(Collections.emptyList())
                        isLoading = false
                    }
                })
        }

        fun addWishlistItem(
            barcode: String,
            quantity: Int,
            fragment: AddWishlistFragment
        ) {
            isLoading = true
            val addProductWishlistItemRequest = ProductWishlistItemCreationModel(barcode, quantity)
            ProductsApiClient.getInstance().addWishlistItem(addProductWishlistItemRequest)
                .enqueue(object : Callback<ProductWishlistItem> {
                    override fun onResponse(
                        call: Call<ProductWishlistItem>,
                        response: Response<ProductWishlistItem>
                    ) {
                        if (response.isSuccessful) {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                WISHLIST_ITEM_ADD_SUCCESS,
                                Toast.LENGTH_LONG
                            )
                            wishlist.add(0, response.body()!!)
                            fragment.notifyOnSuccess()
                        } else {
                            notifyWithToastMessage(
                                ApplicationContext.context!!,
                                String.format(
                                    WISHLIST_ITEM_ADD_FAILED,
                                    PLEASE_CONTACT_ADMINISTRATOR
                                ),
                                Toast.LENGTH_LONG
                            )
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<ProductWishlistItem>, t: Throwable) {
                        notifyWithToastMessage(
                            ApplicationContext.context!!,
                            String.format(WISHLIST_ITEM_ADD_FAILED, PLEASE_CONTACT_ADMINISTRATOR),
                            Toast.LENGTH_LONG
                        )
                        isLoading = false
                    }
                })
        }

        fun deleteWishlistItem(
            id: UUID,
            fragment: WishlistFragment
        ) {
            isLoading = true
            ProductsApiClient.getInstance().deleteWishlistItem(id)
                .enqueue(object : Callback<String> {
                    override fun onResponse(
                        call: Call<String>,
                        response: Response<String>
                    ) {
                        if (response.isSuccessful) {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                WISHLIST_ITEM_DELETE_SUCCESS,
                                Toast.LENGTH_SHORT
                            )
                            notifyDeleteWishlistFramgent(fragment, id)
                        } else {
                            notifyWithToastMessage(
                                fragment.requireContext(),
                                String.format(
                                    WISHLIST_ITEM_DELETE_FAILED,
                                    PLEASE_CONTACT_ADMINISTRATOR
                                ),
                                Toast.LENGTH_LONG
                            )

                            println(response.code())
                            println(response.message())
                            println(response.body())
                            println(Gson().toJson(response.errorBody()))
                        }
                        isLoading = false
                    }

                    override fun onFailure(call: Call<String>, t: Throwable) {
                        notifyWithToastMessage(
                            fragment.requireContext(),
                            String.format(
                                WISHLIST_ITEM_DELETE_FAILED,
                                PLEASE_CONTACT_ADMINISTRATOR
                            ),
                            Toast.LENGTH_LONG
                        )
                        isLoading = false
                    }
                })
        }

        fun wakeUpServer(fragment: Fragment) {
            notifyLoadingFragmentSuccess(fragment)
        }

        private fun notifyWithToastMessage(context: Context, message: String, length: Int) {
            Toast.makeText(
                context,
                message,
                length
            ).show()
        }

        private fun notifyLoadingFragmentSuccess(fragment: Fragment) {
            if (!LoadingFragment.loadedDataOnce) {
                LoadingFragment.loadedDataOnce = true
                Handler().postDelayed({
                    if (!AuthorizationContext.getIsLoggedIn()) {
                        fragment.findNavController()
                            .navigate(R.id.action_loadingFragment_to_FirstFragment)
                    } else {
                        fragment.requireActivity().invalidateOptionsMenu()
                        fragment.findNavController()
                            .navigate(R.id.action_loadingFragment_to_SecondFragment)
                    }
                }, 2000)
            } else {
                fragment.findNavController().navigate(R.id.action_loadingFragment_to_FirstFragment)
            }
        }

        private fun notifyDeleteExpiryFragment(fragment: ExpiryFragment, id: UUID) {
            expiries = expiries.filter { (item) -> !id.equals(item) }.toMutableList()
            fragment.invalidateAdapter()
        }

        private fun notifyDeleteWishlistFramgent(
            fragment: WishlistFragment,
            id: UUID
        ) {
            wishlist = wishlist.filter { (item) -> !id.equals(item) }.toMutableList()
            fragment.invalidateAdapter()
        }

        private fun notifyAddFragmentOnSuccess(fragment: AddProductFragment) {
            fragment.findNavController().navigateUp()
            fragment.findNavController().navigateUp()
        }

        private fun notifyAddMFragmentOnSuccess(fragment: AddManufacturerFragment) {
            fragment.findNavController().navigateUp()
        }
    }
}