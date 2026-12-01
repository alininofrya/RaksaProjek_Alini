package com.example.projek_alini.riwayat

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_alini.data.api.RetrofitClient
import com.example.projek_alini.data.model.Riwayat
import com.example.projek_alini.databinding.FragmentRiwayatBinding
import kotlinx.coroutines.launch

class RiwayatFragment : Fragment() {
    private var _binding: FragmentRiwayatBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: RiwayatAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRiwayatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Riwayat Pertolongan"

        adapter = RiwayatAdapter(
            onEdit = { item -> openForm(item) },
            onDelete = { item -> confirmDelete(item) }
        )
        binding.rvRiwayat.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRiwayat.adapter = adapter
        binding.fabAddRiwayat.setOnClickListener { openForm() }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadRiwayat()
    }

    private fun openForm(item: Riwayat? = null) {
        val intent = Intent(requireContext(), RiwayatFormActivity::class.java)
        if (item != null) {
            intent.putExtra("id", item.id)
            intent.putExtra("kondisi", item.kondisi)
            intent.putExtra("tindakan", item.tindakan)
            intent.putExtra("keterangan", item.keterangan)
        }
        startActivity(intent)
    }

    private fun loadRiwayat() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val list = RetrofitClient.riwayatService.getRiwayatList(RetrofitClient.API_KEY)
                if (_binding == null) return@launch
                adapter.updateItems(list)
                binding.tvEmpty.isVisible = list.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) {
                    Toast.makeText(requireContext(), "Gagal memuat riwayat", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun confirmDelete(item: Riwayat) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus riwayat")
            .setMessage("Hapus riwayat '${item.kondisi}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.riwayatService.deleteRiwayat(
                            RetrofitClient.API_KEY, "eq.${item.id}"
                        )
                        if (response.isSuccessful) loadRiwayat()
                        else Toast.makeText(requireContext(), "Gagal: ${response.code()}", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "Koneksi gagal", Toast.LENGTH_SHORT).show()
                    }
                }
            }.show()
    }

    override fun onDestroyView() {
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "RAKSA"
        binding.rvRiwayat.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
