package com.example.akademikapp.ui.main

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.akademikapp.MainActivity
import com.example.akademikapp.R
import com.example.akademikapp.databinding.FragmentAdminBinding

class AdminFragment : Fragment(R.layout.fragment_admin) {

    private var _binding: FragmentAdminBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAdminBinding.bind(view)

        binding.btnKelolaMahasiswa.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(DataMahasiswaFragment())
        }
        binding.btnKembaliHomeAdmin.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}