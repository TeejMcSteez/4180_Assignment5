package com.example.assignment5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.assignment5.databinding.FragmentUpdateUserBinding

class UpdateUserFragment : Fragment() {
    private var _binding: FragmentUpdateUserBinding? = null
    private val binding get() = _binding!!
    private var user: User? = null
    private var updateUserListener: UpdateUserListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is UpdateUserListener) {
            updateUserListener = context
        } else {
            throw RuntimeException("$context must implement UpdateUserListener")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            user = it.getParcelable(ARG_USER)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUpdateUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.title = "Update User"

        // Pre-populate fields with existing user data
        user?.let {
            binding.updateNameInput.setText(it.name)
            binding.updateEmailInput.setText(it.email)
            when (it.role) {
                "Student" -> binding.updateStudentRadioButton.isChecked = true
                "Employee" -> binding.updateEmployeeRadioButton.isChecked = true
                "Other" -> binding.updateOtherRadioButton.isChecked = true
            }
        }
        binding.cancelButton.setOnClickListener {
            updateUserListener?.cancel(user)
        }
        binding.updateUserButton.setOnClickListener {
            val name = binding.updateNameInput.text.toString()
            val email = binding.updateEmailInput.text.toString()
            val role = when (binding.updateRoleRadioGroup.checkedRadioButtonId) {
                R.id.updateStudentRadioButton -> "Student"
                R.id.updateEmployeeRadioButton -> "Employee"
                R.id.updateOtherRadioButton -> "Other"
                else -> ""
            }

            if (name.isBlank() || email.isBlank() || role.isBlank()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val updatedUser = User(name, email, role)
            updateUserListener?.updateUser(updatedUser)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDetach() {
        super.onDetach()
        updateUserListener = null
    }

    interface UpdateUserListener {
        fun updateUser(user: User?)
        fun cancel(oldUser: User?)
    }

    companion object {
        private const val ARG_USER = "user"

        @JvmStatic
        fun newInstance(user: User) =
            UpdateUserFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(ARG_USER, user)
                }
            }
    }
}
