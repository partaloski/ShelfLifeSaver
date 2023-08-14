package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.views.adapters.ManufacturersAdapter
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.manufacturer.ManufacturerModel
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.NO_MANUFACTURERS
import java.util.*

class ManufacturersFragment : Fragment() {

    private lateinit var textView: TextView
    private lateinit var loadingGif: ImageView
    private lateinit var recyclerView: RecyclerView
    private lateinit var rvAdapter: ManufacturersAdapter

    private var manufacturersList: List<ManufacturerModel> = Collections.emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        textView = view.findViewById(R.id.mf_title)
        loadingGif = view.findViewById(R.id.mf_loading)
        recyclerView = view.findViewById(R.id.recyclerManufacturers)

        AppDatabase.fetchManufacturers(this::setData)
    }

    private fun setData(data: List<ManufacturerModel>) {
        this.manufacturersList = data

        loadingGif.visibility = View.INVISIBLE

        if (this.manufacturersList.isEmpty()) {
            this.textView.text = NO_MANUFACTURERS
        } else {
            this.recyclerView.visibility = View.VISIBLE
            this.textView.visibility = View.INVISIBLE
        }

        setAdapter()
    }

    private fun setAdapter() {
        try {
            recyclerView.layoutManager = LinearLayoutManager(activity)
            rvAdapter = ManufacturersAdapter(
                requireActivity().applicationContext,
                this.manufacturersList.toMutableList()
            )
            recyclerView.adapter = rvAdapter
        } catch (e: Exception) {
            println(e.message)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_manufacturers2, container, false)
    }
}