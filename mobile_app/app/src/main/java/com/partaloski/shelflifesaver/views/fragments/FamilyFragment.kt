package com.partaloski.shelflifesaver.views.fragments

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.models.family.FamilyModel
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.CODE_PARAM
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CANCEL
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.BUTTON_CONFIRM
import com.partaloski.shelflifesaver.utils.containers.LabelConstants.Companion.FAMILY_LEAVE_DIALOG_TITLE
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.util.Objects.isNull

class FamilyFragment : Fragment() {
    private var family: FamilyModel? = null

    private lateinit var loadingText: TextView
    private lateinit var noFamilyText: TextView
    private lateinit var familyName: TextView
    private lateinit var familyCode: TextView

    private lateinit var loadingImage: ImageView

    private lateinit var copyFamilyCodeButton: Button
    private lateinit var leaveFamilyButton: Button
    private lateinit var joinFamilyButton: Button
    private lateinit var createFamilyButton: Button

    companion object {
        var fragmentInstance: FamilyFragment? = null
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_family, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fragmentInstance = this

        this.noFamilyText = view.findViewById(R.id.fm_noFamilyTitle)
        this.joinFamilyButton = view.findViewById(R.id.fm_joinFamily)
        this.createFamilyButton = view.findViewById(R.id.fm_createFamily)

        this.loadingText = view.findViewById(R.id.fm_title)
        this.loadingImage = view.findViewById(R.id.fm_loading)

        this.familyName = view.findViewById(R.id.fm_familyName)
        this.familyCode = view.findViewById(R.id.fm_familyCode)
        this.copyFamilyCodeButton = view.findViewById(R.id.fm_familyCodeCopy)
        this.leaveFamilyButton = view.findViewById(R.id.fm_leaveFamily)

        this.leaveFamilyButton.setOnClickListener {
            if (!isNull(this.family)) {
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle(String.format(FAMILY_LEAVE_DIALOG_TITLE, family!!.name))
                    .setNegativeButton(BUTTON_CANCEL) { _, _ ->
                    }
                    .setPositiveButton(BUTTON_CONFIRM) { _, _ ->
                        AppDatabase.leaveFamily(this::setData)
                    }
                    .show()
            }
        }

        this.copyFamilyCodeButton.setOnClickListener {
            if (!isNull(this.family)) {
                val clipboard =
                    requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

                clipboard.setPrimaryClip(ClipData.newPlainText(CODE_PARAM, family!!.code))
            }
        }

        this.joinFamilyButton.setOnClickListener {
            if (isNull(this.family)) {
                findNavController().navigate(R.id.action_FamilyFragment_to_JoinFamily)
            }
        }

        this.createFamilyButton.setOnClickListener {
            if (isNull(this.family)) {
                findNavController().navigate(R.id.action_FamilyFragment_to_CreateFamily)
            }
        }

        reloadData()
    }

    fun reloadData() {
        hideAll()
        displayLoading()
        AppDatabase.fetchFamily(this::setData)
    }

    private fun setData(data: FamilyModel?) {
        family = data

        hideAll()

        if (isNull(data)) {
            displayNoFamily()
        } else {
            displayFamily()
        }
    }

    private fun hideAll() {
        this.familyName.visibility = View.INVISIBLE
        this.familyCode.visibility = View.INVISIBLE
        this.leaveFamilyButton.visibility = View.INVISIBLE
        this.joinFamilyButton.visibility = View.INVISIBLE
        this.createFamilyButton.visibility = View.INVISIBLE
        this.copyFamilyCodeButton.visibility = View.INVISIBLE
        this.loadingImage.visibility = View.INVISIBLE
        this.loadingText.visibility = View.INVISIBLE
        this.noFamilyText.visibility = View.INVISIBLE
    }

    private fun displayLoading() {
        this.loadingText.visibility = View.VISIBLE;
        this.loadingImage.visibility = View.VISIBLE;
    }

    private fun displayFamily() {
        this.familyName.text = this.family!!.name
        this.familyName.visibility = View.VISIBLE

        this.familyCode.text = this.family!!.code
        this.familyCode.visibility = View.VISIBLE

        this.copyFamilyCodeButton.visibility = View.VISIBLE
        this.leaveFamilyButton.visibility = View.VISIBLE
    }


    private fun displayNoFamily() {
        this.noFamilyText.visibility = View.VISIBLE
        this.joinFamilyButton.visibility = View.VISIBLE
        this.createFamilyButton.visibility = View.VISIBLE
    }
}