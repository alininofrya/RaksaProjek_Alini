package com.example.projek_alini.beranda

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.projek_alini.DetailActivity
import com.example.projek_alini.KondisiData
import com.example.projek_alini.databinding.FragmentBerandaBinding
import com.example.projek_alini.databinding.ItemKondisiKartuBinding
import com.example.projek_alini.informasi.InformasiActivity
import com.google.android.material.snackbar.Snackbar

class BerandaFragment : Fragment() {
    private var _binding: FragmentBerandaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBerandaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("BerandaFragment", "Fragment Beranda dimuat")

        binding.btnInformasi.setOnClickListener {
            val intent = Intent(requireContext(), InformasiActivity::class.java)
            startActivity(intent)
        }

        // Kartu dibuat dari data, sehingga semua kondisi di KondisiData tampil
        val grid = binding.gridKondisi
        KondisiData.list.forEachIndexed { index, kondisi ->
            val kartu = ItemKondisiKartuBinding.inflate(layoutInflater, grid, false)
            kartu.tvNamaKondisi.text = kondisi.nama
            kartu.imgKondisi.setImageResource(kondisi.ikon)
            kartu.root.setOnClickListener {
                Log.d("BerandaFragment", "Klik ${kondisi.nama}")
                Snackbar.make(binding.root, "Membuka: ${kondisi.nama}", Snackbar.LENGTH_SHORT).show()
                val intent = Intent(requireContext(), DetailActivity::class.java)
                intent.putExtra("EXTRA_TITLE", kondisi.nama)
                startActivity(intent)
            }
            // Disisipkan sebelum kartu Pusat Informasi yang selalu berada di paling bawah
            grid.addView(kartu.root, index)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}