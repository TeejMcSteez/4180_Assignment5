package com.example.assignment5

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.example.assignment5.databinding.FragmentWelcomeBinding

/**
 * A simple [Fragment] subclass.
 * Use the [WelcomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class WelcomeFragment : Fragment() {
    private var welcomeListener: WelcomeListener? = null
    private var _binding: FragmentWelcomeBinding? = null

    private val binding get() = _binding!!

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is WelcomeListener) {
            welcomeListener = context
        } else {
            throw RuntimeException("$context must implement WelcomeListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentWelcomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        activity?.title = "Welcome"

        binding.startButton.setOnClickListener {
            welcomeListener?.next()
        }
    }

    override fun onDetach() {
        super.onDetach()
        welcomeListener = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    interface WelcomeListener {
        fun next()
    }

    companion object {
        @JvmStatic
        fun newInstance() = WelcomeFragment()
    }
}
