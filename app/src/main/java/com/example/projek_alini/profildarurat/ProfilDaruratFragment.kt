package com.example.projek_alini.profildarurat

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.projek_alini.data.AppDatabase
import com.example.projek_alini.data.entity.EmergencyProfile
import com.example.projek_alini.databinding.FragmentProfilDaruratBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class ProfilDaruratFragment : Fragment() {
    private var _binding: FragmentProfilDaruratBinding? = null
    private val binding get() = _binding!!
    private var profile: EmergencyProfile? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfilDaruratBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Profil Darurat"

        binding.btnUbah.setOnClickListener {
            startActivity(Intent(requireContext(), ProfilDaruratFormActivity::class.java))
        }
        binding.btnHapus.setOnClickListener { confirmDelete() }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadProfile()
    }

    private fun loadProfile() {
        viewLifecycleOwner.lifecycleScope.launch {
            val data = AppDatabase.getInstance(requireContext()).profileDao().get()
            if (_binding == null) return@launch
            profile = data
            binding.tvEmpty.isVisible = data == null
            binding.layoutData.isVisible = data != null
            binding.btnHapus.isVisible = data != null
            binding.btnUbah.text = if (data == null) "Isi Profil" else "Ubah Profil"
            if (data != null) {
                binding.tvNama.text = data.fullName
                binding.tvGolongan.text = data.bloodType.ifBlank { "-" }
                binding.tvAlergi.text = data.allergies.ifBlank { "-" }
                binding.tvInfoMedis.text = data.medicalInfo.ifBlank { "-" }
            }
        }
    }

    private fun confirmDelete() {
        val current = profile ?: return
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus profil")
            .setMessage("Hapus profil darurat Anda?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    AppDatabase.getInstance(requireContext()).profileDao().delete(current)
                    if (_binding != null) {
                        loadProfile()
                        Snackbar.make(binding.root, "Profil dihapus", Snackbar.LENGTH_SHORT).show()
                    }
                }
            }.show()
    }

    override fun onDestroyView() {
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "RAKSA"
        _binding = null
        super.onDestroyView()
    }
}
