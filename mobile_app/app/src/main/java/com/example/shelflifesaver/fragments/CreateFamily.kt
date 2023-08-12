package com.example.shelflifesaver.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.fragment.findNavController
import com.example.shelflifesaver.R
import com.example.shelflifesaver.database.AppDatabase
import com.example.shelflifesaver.models.family.FamilyModel

class CreateFamily : Fragment() {
    private lateinit var familyNameEditText: EditText;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_create_family, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        this.familyNameEditText = view.findViewById(R.id.fm_createName)

        view.findViewById<Button>(R.id.fm_createConfirm)
            .setOnClickListener {
                AppDatabase.addFamily(familyNameEditText.text.toString(), this::onSuccess)
            }
    }

    private fun onSuccess() {
        FamilyFragment.fragmentInstance!!.reloadData()
        this.findNavController().navigateUp()
    }
}