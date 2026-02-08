package com.example.assignment5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import com.example.assignment5.databinding.FragmentProfileBinding

/**
 * A simple [Fragment] subclass.
 * Use the [ProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ProfileFragment : Fragment() {
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private val ARG_USER = "user"
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private var user: User? = null
    private var createProfileListener: ProfileListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is ProfileListener) {
            createProfileListener = context
        } else {
            throw RuntimeException("$context must implement ProfileListener")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            user = it.getParcelable(ARG_USER)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.title = "Profile"

        binding.profileName.text = user?.name
        binding.profileEmail.text = user?.email
        binding.profileRole.text = user?.role


        binding.updateButton.setOnClickListener {
            createProfileListener?.updateProfile(user)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDetach() {
        super.onDetach()
        createProfileListener = null
    }

    interface ProfileListener {
        fun updateProfile(user: User?)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @return A new instance of fragment ProfileFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic fun newInstance(param1: User) =
                ProfileFragment().apply {
                    arguments = Bundle().apply {
                        putParcelable(ARG_USER, param1)
                    }
                }
    }
}