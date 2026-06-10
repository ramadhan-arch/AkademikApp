package com.example.akademikapp.ui.main

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.akademikapp.MainActivity
import com.example.akademikapp.R
import com.example.akademikapp.data.local.MahasiswaDbHelper
import com.example.akademikapp.databinding.FragmentDataMahasiswaBinding
import com.example.akademikapp.ui.adapter.MahasiswaAdapter

class DataMahasiswaFragment : Fragment(R.layout.fragment_data_mahasiswa) {

    private var _binding: FragmentDataMahasiswaBinding? = null
    private val binding get() = _binding!!
    private lateinit var dbHelper: MahasiswaDbHelper
    private lateinit var mahasiswaAdapter: MahasiswaAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDataMahasiswaBinding.bind(view)
        dbHelper = MahasiswaDbHelper(requireContext())
        setupRecyclerView()
        setupActions()
        loadMahasiswa()
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadMahasiswa()
    }

    private fun setupRecyclerView() {
        mahasiswaAdapter = MahasiswaAdapter(mutableListOf()) { mahasiswa ->
            val success = dbHelper.deleteMahasiswa(mahasiswa.id)
            Toast.makeText(requireContext(), if (success) "Data berhasil dihapus" else "Gagal menghapus", Toast.LENGTH_SHORT).show()
            if (success) loadMahasiswa()
        }
        binding.rvMahasiswa.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = mahasiswaAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupActions() {
        binding.btnTambahMahasiswa.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(TambahMahasiswaFragment())
        }
        binding.btnKembaliDataMahasiswa.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun loadMahasiswa() {
        val data = dbHelper.getAllMahasiswa()
        mahasiswaAdapter.updateData(data)
        binding.tvEmptyMahasiswa.isVisible = data.isEmpty()
        binding.rvMahasiswa.isVisible = data.isNotEmpty()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.rvMahasiswa.adapter = null
        _binding = null
    }
}