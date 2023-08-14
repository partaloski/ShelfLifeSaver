package com.partaloski.shelflifesaver.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.partaloski.shelflifesaver.R
import com.partaloski.shelflifesaver.utils.containers.ToastConstants.Companion.REGISTER_ALL_FIELDS_REQUIRED
import com.partaloski.shelflifesaver.views.viewmodels.RegisterFragmentViewModel

class RegisterFragment : Fragment() {
    private lateinit var viewmodel: RegisterFragmentViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewmodel = RegisterFragmentViewModel(application = requireActivity().application)

        val registerButton: Button = requireView().findViewById<Button>(R.id.button_register)

        registerButton.setOnClickListener {

            val username: String =
                requireView().findViewById<EditText>(R.id.rs_Username).text.toString()
            val password: String =
                requireView().findViewById<EditText>(R.id.rs_Password).text.toString()
            val confirmPassword: String =
                requireView().findViewById<EditText>(R.id.rs_CPassword).text.toString()
            val name: String =
                requireView().findViewById<EditText>(R.id.rs_FirstName).text.toString()
            val surname: String =
                requireView().findViewById<EditText>(R.id.rs_LastName).text.toString()
            val email: String = requireView().findViewById<EditText>(R.id.rs_Email).text.toString()

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || name.isEmpty() || surname.isEmpty() || email.isEmpty()) {
                //do nothing.
                Toast.makeText(
                    this.requireContext(),
                    REGISTER_ALL_FIELDS_REQUIRED,
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                viewmodel.register(username, password, confirmPassword, name, surname, email, this)
            }
        }
    }
}