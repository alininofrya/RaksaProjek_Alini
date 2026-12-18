package com.example.projek_alini.kontak

import android.content.Intent
import android.net.Uri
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
import com.example.projek_alini.data.AppDatabase
import com.example.projek_alini.data.entity.EmergencyContact
import com.example.projek_alini.databinding.FragmentKontakBinding
import kotlinx.coroutines.launch

class KontakFragment : Fragment() {
    private var _binding: FragmentKontakBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: KontakAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKontakBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Kontak Darurat"

        adapter = KontakAdapter(
            onCall = { contact -> call(contact) },
            onEdit = { contact -> openForm(contact) },
            onDelete = { contact -> confirmDelete(contact) }
        )
        binding.rvKontak.layoutManager = LinearLayoutManager(requireContext())
        binding.rvKontak.adapter = adapter
        binding.fabAddKontak.setOnClickListener { openForm() }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadContacts()
    }

    // Membuka dialer dengan nomor kontak. Panggilan baru terjadi setelah pengguna menekan tombol telepon
    private fun call(contact: EmergencyContact) {
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.phone}")))
    }

    private fun openForm(contact: EmergencyContact? = null) {
        val intent = Intent(requireContext(), KontakFormActivity::class.java)
        if (contact != null) {
            intent.putExtra("id", contact.id)
            intent.putExtra("name", contact.name)
            intent.putExtra("phone", contact.phone)
            intent.putExtra("relationship", contact.relationship)
        }
        startActivity(intent)
    }

    private fun loadContacts() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val contacts = AppDatabase.getInstance(requireContext()).contactDao().getAll()
                if (_binding == null) return@launch
                adapter.updateContacts(contacts)
                binding.tvEmpty.isVisible = contacts.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) {
                    Toast.makeText(requireContext(), "Gagal memuat kontak", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun confirmDelete(contact: EmergencyContact) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus kontak")
            .setMessage("Hapus kontak '${contact.name}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    AppDatabase.getInstance(requireContext()).contactDao().delete(contact)
                    if (_binding != null) loadContacts()
                }
            }.show()
    }

    override fun onDestroyView() {
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "RAKSA"
        binding.rvKontak.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
