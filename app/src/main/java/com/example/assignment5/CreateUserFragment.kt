package com.example.assignment5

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
import org.w3c.dom.Text

/**
 * A simple [Fragment] subclass.
 * Use the [CreateUserFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CreateUserFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_create_user, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.nextButton).setOnClickListener {
            val name = view.findViewById<TextInputEditText>(R.id.createNameInput).toString()
            val email = view.findViewById<TextInputEditText>(R.id.createEmailInput).toString()
            val rid = view.findViewById<RadioGroup>(R.id.createRoleRadioGroup).checkedRadioButtonId
            val role = when (rid) {
                R.id.studentRadioButton -> "Student"
                R.id.employeeRadioButton -> "Employee"
                R.id.otherRadioButton -> "Other"
                else -> {
                    return@setOnClickListener
                }
            }
        }

    }

    companion object {
        @JvmStatic
        fun newInstance() =
            CreateUserFragment()
    }
}