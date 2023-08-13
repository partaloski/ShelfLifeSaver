package com.partaloski.shelflifesaver.fragments

import android.app.AlarmManager
import android.app.AlarmManager.*
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.database.AppDatabase
import com.partaloski.shelflifesaver.databinding.FragmentSecondBinding
import com.partaloski.shelflifesaver.receiver.ExpiryNotificationService
import com.partaloski.shelflifesaver.receiver.NotificationService
import com.partaloski.shelflifesaver.receiver.WishlistNotificationService
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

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

    private fun createNotificationAlarm() {
        val alarmManager = requireContext().getSystemService(AlarmManager::class.java)

        val addDays: Long = if(LocalDateTime.now().hour < 9) 0 else 1

        val triggerDateTimeExpiry =
            LocalDate.now().atStartOfDay().plusDays(addDays).plusHours(9);

        var triggerDateTimeWishlistTemp = LocalDateTime.now().plusHours(1L);
        triggerDateTimeWishlistTemp = triggerDateTimeWishlistTemp.minusMinutes(triggerDateTimeWishlistTemp.minute.toLong())
        triggerDateTimeWishlistTemp = triggerDateTimeWishlistTemp.minusSeconds(triggerDateTimeWishlistTemp.second.toLong())

//        val triggerDateTimeWishlist = triggerDateTimeWishlistTemp

        val triggerDateTimeWishlist = LocalDateTime.now().plusSeconds(30);

        val notificationServiceIntent = Intent(this.requireContext(), NotificationService::class.java)
        this.requireContext().startForegroundService(notificationServiceIntent)

        val expiryNotificationBroadcastIntent = Intent(requireContext(), ExpiryNotificationService::class.java)
        alarmManager?.setRepeating(
            RTC_WAKEUP,
            triggerDateTimeExpiry.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
            INTERVAL_HALF_DAY,
            PendingIntent.getBroadcast(
                requireContext(),
                System.currentTimeMillis().hashCode(),
                expiryNotificationBroadcastIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )
        )

        val wishlistNotificationBroadcastIntent = Intent(requireContext(), WishlistNotificationService::class.java)
        alarmManager?.setRepeating(
            RTC_WAKEUP,
            triggerDateTimeWishlist.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
//            INTERVAL_HOUR,
            60000,
            PendingIntent.getBroadcast(
                requireContext(),
                System.currentTimeMillis().hashCode(),
                wishlistNotificationBroadcastIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        createNotificationAlarm()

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