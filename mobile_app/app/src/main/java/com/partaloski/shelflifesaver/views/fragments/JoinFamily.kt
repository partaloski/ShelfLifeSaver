package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase

class JoinFamily : Fragment() {
    private lateinit var familyCodeEditText: EditText;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_join_family, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        familyCodeEditText = view.findViewById(R.id.fm_joinCode)

        view.findViewById<Button>(R.id.fm_joinConfirm)
            .setOnClickListener {
                AppDatabase.joinFamily(familyCodeEditText.text.toString(), this::onSuccess)
            }
    }

    private fun onSuccess() {
        FamilyFragment.fragmentInstance!!.reloadData()
        this.findNavController().navigateUp()
    }
}