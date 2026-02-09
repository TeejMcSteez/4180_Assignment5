package com.example.assignment5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.assignment5.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private var user: User? = null
    private var profileListener: ProfileListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is ProfileListener) {
            profileListener = context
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
                              savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.title = "Profile"
        updateUI()

        binding.updateButton.setOnClickListener {
            profileListener?.updateProfile(user)
        }
    }

    override fun onResume() {
        super.onResume()
        // When we pop back to this fragment, refresh the user from arguments
        arguments?.let {
            user = it.getParcelable(ARG_USER)
        }
        updateUI()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDetach() {
        super.onDetach()
        profileListener = null
    }

    private fun updateUI() {
        user?.let {
            binding.profileName.text = it.name
            binding.profileEmail.text = it.email
            binding.profileRole.text = it.role
        }
    }

    interface ProfileListener {
        fun updateProfile(user: User?)
    }

    companion object {
        private const val ARG_USER = "user"
        
        @JvmStatic fun newInstance(user: User) =
                ProfileFragment().apply {
                    arguments = Bundle().apply {
                        putParcelable(ARG_USER, user)
                    }
                }
    }
}
