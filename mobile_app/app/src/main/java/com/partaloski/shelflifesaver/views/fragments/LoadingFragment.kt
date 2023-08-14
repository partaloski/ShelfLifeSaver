package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.utils.context.ApplicationContext
import com.partaloski.shelflifesaver.repository.database.AppDatabase

class LoadingFragment : Fragment() {

    companion object {
        var loadedDataOnce: Boolean = false
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_loading, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ApplicationContext.context = this.requireContext()
        AppDatabase.wakeUpServer(this)
    }
}