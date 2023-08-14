package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.repository.database.AppDatabase
import com.partaloski.shelflifesaver.databinding.FragmentSecondBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)

        AppDatabase.refreshData()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonToProductsNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_productsFragment)
        }
        binding.buttonToManufacturersNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_manufacturersFragment)
        }
        binding.buttonToWishlistNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_wishlistFragment)
        }
        binding.buttonToExpiriesNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_expiryFragment)
        }
        binding.buttonToBarcodeScannerNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_barcodeFragment)
        }
        binding.buttonToAddManufacturersNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_addManufacturerFragment)
        }
        binding.buttonToFamiliesNew.setOnClickListener {
            findNavController().navigate(R.id.action_SecondFragment_to_FamilyFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}