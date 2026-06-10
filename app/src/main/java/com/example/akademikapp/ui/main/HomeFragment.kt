package com.example.akademikapp.ui.main

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.akademikapp.MainActivity
import com.example.akademikapp.R
import com.example.akademikapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        binding.btnMasukMahasiswa.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(MahasiswaFragment())
        }

        binding.btnMasukAdmin.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(AdminFragment())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}