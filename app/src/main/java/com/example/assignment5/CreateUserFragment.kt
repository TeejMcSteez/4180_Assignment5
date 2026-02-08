package com.example.assignment5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import com.example.assignment5.databinding.FragmentCreateUserBinding
import com.google.android.material.textfield.TextInputEditText

/**
 * A simple [Fragment] subclass.
 * Use the [CreateUserFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CreateUserFragment : Fragment() {
    private var createUserListener: UserListener? = null

    private var _binding: FragmentCreateUserBinding? = null
    private val binding get() = _binding!!

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is UserListener) {
            createUserListener = context
        } else {
            throw RuntimeException("$context must implement UserListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCreateUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.title = "Create User"

        view.findViewById<Button>(R.id.nextButton).setOnClickListener {
            val nameInput = binding.createNameInput
            val emailInput = binding.createEmailInput
            val radioGroup = binding.createRoleRadioGroup

            val name = nameInput.text.toString()
            val email = emailInput.text.toString()
            val rid = radioGroup.checkedRadioButtonId
            
            val role = when (rid) {
                R.id.studentRadioButton -> "Student"
                R.id.employeeRadioButton -> "Employee"
                R.id.otherRadioButton -> "Other"
                else -> ""
            }

            if (name.isBlank()) {
                Toast.makeText(view.context, "Name is blank!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (email.isBlank()) {
                Toast.makeText(view.context, "Email is blank!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (role.isBlank()) {
                Toast.makeText(view.context, "Role is not selected!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(name, email, role)
            createUserListener?.sendUser(user)
        }
    }

    override fun onDetach() {
        super.onDetach()
        createUserListener = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    interface UserListener {
        fun sendUser(user: User)
    }

    companion object {
        @JvmStatic
        fun newInstance() = CreateUserFragment()
    }
}
