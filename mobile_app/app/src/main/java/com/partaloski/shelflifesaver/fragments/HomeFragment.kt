package com.partaloski.shelflifesaver.fragments

import android.app.AlarmManager
import android.app.AlarmManager.INTERVAL_DAY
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
import com.partaloski.shelflifesaver.receiver.NotificationBroadcastReceiver
import com.partaloski.shelflifesaver.receiver.NotificationService
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.NOTIFICATION_CHANNEL_ID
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

        val tomorrowDateMorning =
            LocalDate.now().atStartOfDay().plusDays(addDays).plusHours(9);

        val notificationServiceIntent = Intent(this.requireContext(), NotificationService::class.java)
        this.requireContext().startForegroundService(notificationServiceIntent)

        val notificationBroadcastIntent = Intent(requireContext(), NotificationBroadcastReceiver::class.java)
        alarmManager?.setRepeating(
            AlarmManager.RTC_WAKEUP,
            tomorrowDateMorning.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
            INTERVAL_DAY / 2,
            PendingIntent.getBroadcast(
                requireContext(),
                NOTIFICATION_CHANNEL_ID.hashCode(),
                notificationBroadcastIntent,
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