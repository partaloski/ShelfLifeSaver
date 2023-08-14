package com.partaloski.shelflifesaver.views.fragments

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.utils.context.AuthorizationContext
import com.partaloski.shelflifesaver.databinding.FragmentFirstBinding
import com.partaloski.shelflifesaver.models.exception.NotAuthenticatedException
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.LOGIN_USERNAME_PASSWORD_REQUIRED
import com.partaloski.shelflifesaver.views.viewmodels.LoginFragmentViewModel
import com.google.android.material.switchmaterial.SwitchMaterial
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.partaloski.shelflifesaver.utils.receiver.ExpiryNotificationBroadcastReceiver
import com.partaloski.shelflifesaver.utils.service.NotificationService
import com.partaloski.shelflifesaver.utils.receiver.WishlistNotificationBroadcastReceiver
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId

class LoginFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    private lateinit var passwordField: EditText
    private lateinit var usernameField: EditText
    private lateinit var rememberMeSwitch: SwitchMaterial

    private lateinit var viewmodel: LoginFragmentViewModel;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (AuthorizationContext.getIsLoggedIn()) {
            redirect()
        }

        viewmodel = LoginFragmentViewModel(application = requireActivity().application)
        binding.buttonRegister.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_registerFragment)
        }

        binding.buttonLogin.setOnClickListener {
            usernameField = requireView().findViewById(R.id.ls_Username)
            passwordField = requireView().findViewById(R.id.ls_Password)
            rememberMeSwitch = requireView().findViewById(R.id.switchRememberMe)
            if (passwordField.text.isNullOrEmpty() || usernameField.text.isNullOrEmpty()) {
                Toast.makeText(context, LOGIN_USERNAME_PASSWORD_REQUIRED, Toast.LENGTH_SHORT).show()
            } else {
                setFieldsEnabled(false)
                try {
                    viewmodel.login(
                        username = usernameField.text.toString(),
                        password = passwordField.text.toString(),
                        this,
                        rememberMeSwitch,
                        this::setFieldsEnabled
                    )
                    createNotificationAlarm()
                } catch (e: NotAuthenticatedException) {
                    setFieldsEnabled(true)
                }
            }
        }
    }

    private fun createNotificationAlarm() {
        val alarmManager = requireContext().getSystemService(AlarmManager::class.java)
        val notificationServiceIntent = Intent(this.requireContext(), NotificationService::class.java)
        val expiryNotificationBroadcastIntent = Intent(requireContext(), ExpiryNotificationBroadcastReceiver::class.java)
        val wishlistNotificationBroadcastIntent = Intent(requireContext(), WishlistNotificationBroadcastReceiver::class.java)
        val addDays: Long = if(LocalDateTime.now().hour < 9) 0 else 1
        var triggerDateTimeWishlistTemp = LocalDateTime.now().plusHours(1L);
        triggerDateTimeWishlistTemp = triggerDateTimeWishlistTemp.minusMinutes(triggerDateTimeWishlistTemp.minute.toLong())
        triggerDateTimeWishlistTemp = triggerDateTimeWishlistTemp.minusSeconds(triggerDateTimeWishlistTemp.second.toLong())

        val triggerDateTimeExpiry =
            LocalDate.now().atStartOfDay().plusDays(addDays).plusHours(9);
        val triggerDateTimeWishlist = triggerDateTimeWishlistTemp

        alarmManager?.setRepeating(
            AlarmManager.RTC_WAKEUP,
            triggerDateTimeExpiry.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
            AlarmManager.INTERVAL_HALF_DAY,
            PendingIntent.getBroadcast(
                requireContext(),
                Constants.NOTIFICATION_ALARM_EXPIRY_ID,
                expiryNotificationBroadcastIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )
        )

        alarmManager?.setRepeating(
            AlarmManager.RTC_WAKEUP,
            triggerDateTimeWishlist.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000,
            AlarmManager.INTERVAL_HOUR,
            PendingIntent.getBroadcast(
                requireContext(),
                Constants.NOTIFICATION_ALARM_WISHLIST_ID,
                wishlistNotificationBroadcastIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
            )
        )

        this.requireContext().startForegroundService(notificationServiceIntent)
    }

    private fun setFieldsEnabled(status: Boolean) {
        passwordField.isEnabled = status
        usernameField.isEnabled = status
        rememberMeSwitch.isEnabled = status
        binding.buttonLogin.isEnabled = status
        binding.buttonRegister.isEnabled = status
    }

    fun redirect() {
        if (AuthorizationContext.getIsLoggedIn()) {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
            activity?.invalidateOptionsMenu()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}