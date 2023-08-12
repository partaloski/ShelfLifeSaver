package com.example.shelflifesaver.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.shelflifesaver.R
import com.example.shelflifesaver.database.AppDatabase
import com.example.shelflifesaver.databinding.FragmentSecondBinding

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