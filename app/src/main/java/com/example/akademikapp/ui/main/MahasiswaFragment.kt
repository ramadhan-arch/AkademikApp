package com.example.akademikapp.ui.main

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.akademikapp.MainActivity
import com.example.akademikapp.R
import com.example.akademikapp.data.model.MenuAkademik
import com.example.akademikapp.databinding.FragmentMahasiswaBinding
import com.example.akademikapp.ui.adapter.MenuAkademikCardAdapter
import com.example.akademikapp.ui.adapter.MenuAkademikGridAdapter
import com.example.akademikapp.ui.adapter.MenuAkademikListAdapter
import com.example.akademikapp.utils.MenuLayoutMode

class MahasiswaFragment : Fragment(R.layout.fragment_mahasiswa) {

    private var _binding: FragmentMahasiswaBinding? = null
    private val binding get() = _binding!!

    private val menuList = listOf(
        MenuAkademik("Profil Mahasiswa", "Identitas dan data akademik dasar mahasiswa.", android.R.drawable.ic_menu_myplaces),
        MenuAkademik("Jadwal Kuliah", "Daftar jadwal perkuliahan yang sedang aktif.", android.R.drawable.ic_menu_agenda),
        MenuAkademik("Nilai Akademik", "Hasil studi dan nilai setiap mata kuliah.", android.R.drawable.ic_menu_info_details),
        MenuAkademik("KRS", "Kelola mata kuliah yang diambil semester ini.", android.R.drawable.ic_menu_edit),
        MenuAkademik("Presensi", "Riwayat kehadiran kegiatan perkuliahan.", android.R.drawable.ic_menu_recent_history),
        MenuAkademik("Tagihan", "Rincian pembayaran dan status tagihan akademik.", android.R.drawable.ic_menu_view)
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentMahasiswaBinding.bind(view)
        setupLayoutModeSelector()
        applyLayoutMode(MenuLayoutMode.LIST)
        setupActions()
    }

    private fun setupLayoutModeSelector() {
        binding.rgLayoutMode.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbList -> applyLayoutMode(MenuLayoutMode.LIST)
                R.id.rbGrid -> applyLayoutMode(MenuLayoutMode.GRID)
                R.id.rbCard -> applyLayoutMode(MenuLayoutMode.CARD)
            }
        }
    }

    private fun applyLayoutMode(mode: MenuLayoutMode) {
        when (mode) {
            MenuLayoutMode.LIST -> {
                binding.rvMenuAkademik.layoutManager = LinearLayoutManager(requireContext())
                binding.rvMenuAkademik.adapter = MenuAkademikListAdapter(menuList) { showToast(it.title) }
            }
            MenuLayoutMode.GRID -> {
                binding.rvMenuAkademik.layoutManager = GridLayoutManager(requireContext(), 2)
                binding.rvMenuAkademik.adapter = MenuAkademikGridAdapter(menuList) { showToast(it.title) }
            }
            MenuLayoutMode.CARD -> {
                binding.rvMenuAkademik.layoutManager = LinearLayoutManager(requireContext())
                binding.rvMenuAkademik.adapter = MenuAkademikCardAdapter(menuList) { showToast(it.title) }
            }
        }
        binding.rvMenuAkademik.setHasFixedSize(true)
    }

    private fun showToast(title: String) {
        Toast.makeText(requireContext(), "Anda memilih menu: $title", Toast.LENGTH_SHORT).show()
    }

    private fun setupActions() {
        binding.btnKembaliHomeMahasiswa.setOnClickListener {
            (activity as? MainActivity)?.supportFragmentManager?.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.rvMenuAkademik.adapter = null
        _binding = null
    }
}