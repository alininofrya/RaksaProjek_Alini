package com.example.projek_alini.informasi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.projek_alini.R
import com.example.projek_alini.databinding.FragmentTabPanduanBinding
import com.example.projek_alini.databinding.ItemUrutanDasarBinding

// Urutan dasar pertolongan pertama yang berlaku untuk semua kondisi darurat
class TabPanduanFragment : Fragment() {

    private var _binding: FragmentTabPanduanBinding? = null
    private val binding get() = _binding!!

    private data class Urutan(val judul: String, val isi: String, val ikon: Int)

    private val urutan = listOf(
        Urutan("1. Pastikan aman", "Periksa lokasi dari bahaya (lalu lintas, api, listrik) sebelum mendekati korban.", R.drawable.pg_aman),
        Urutan("2. Cek respons", "Tepuk bahu korban dan panggil dengan keras. Minta bantuan orang di sekitar.", R.drawable.pg_cek_sadar),
        Urutan("3. Cek napas", "Lihat naik-turun dada korban, tidak lebih dari 10 detik.", R.drawable.pg_cek_napas),
        Urutan("4. Hubungi 119", "Telepon bila korban tidak sadar, napas tidak normal, atau pendarahan hebat.", R.drawable.pg_telepon),
        Urutan("5. Beri pertolongan", "Ikuti panduan sesuai kondisi, lalu temani korban sampai bantuan datang.", R.drawable.pg_perban)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabPanduanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        urutan.forEach { u ->
            val item = ItemUrutanDasarBinding.inflate(layoutInflater, binding.llUrutan, false)
            item.tvJudulItem.text = u.judul
            item.tvIsiItem.text = u.isi
            item.imgUrutan.setImageResource(u.ikon)
            binding.llUrutan.addView(item.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
