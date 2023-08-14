package com.partaloski.shelflifesaver.views.fragments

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
                } catch (e: NotAuthenticatedException) {
                    setFieldsEnabled(true)
                }
            }
        }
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