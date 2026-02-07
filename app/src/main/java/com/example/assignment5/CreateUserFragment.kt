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
            if (name == "null" || name.trim() == "") {
                Toast.makeText(view.context, "Name is blank!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (email == "null" || email.trim() == "") {
                Toast.makeText(view.context, "email is blank!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (role.trim() == "") {
                Toast.makeText(view.context, "role is blank!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val u = User(name, email, role)
            cul.sendUser(u)
        }
    }
    val cul = CreateUserListener.CreateCUL()
    override fun onAttach(context: Context) {
        super.onAttach(context)
    }

    //define activity communication interface in the fragment
    public interface CreateUserListener {
        fun sendUser(user: User)

        companion object CreateCUL {
            operator fun invoke(): CreateUserListener {
                return object : CreateUserListener {
                    override fun sendUser(user: User) {}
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