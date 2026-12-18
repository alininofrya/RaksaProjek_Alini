package com.example.projek_alini.informasi

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_alini.databinding.FragmentTabChecklistBinding

// Checklist kelengkapan kotak P3K; status centang disimpan di SharedPreferences
class TabChecklistFragment : Fragment() {

    private var _binding: FragmentTabChecklistBinding? = null
    private val binding get() = _binding!!

    private val prefs by lazy {
        requireContext().getSharedPreferences("ChecklistP3K", Context.MODE_PRIVATE)
    }
    private val tercentang = mutableSetOf<String>()
    private lateinit var adapter: ChecklistAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabChecklistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tercentang.clear()
        tercentang.addAll(prefs.getStringSet("tercentang", emptySet()) ?: emptySet())

        adapter = ChecklistAdapter(PerlengkapanData.list, tercentang) {
            // StringSet dari prefs tidak boleh diubah langsung, jadi disimpan sebagai salinan
            prefs.edit().putStringSet("tercentang", tercentang.toSet()).apply()
            perbaruiProgres()
        }
        binding.rvChecklist.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChecklist.adapter = adapter

        binding.btnResetChecklist.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Reset checklist")
                .setMessage("Hapus semua centang?")
                .setNegativeButton("Batal", null)
                .setPositiveButton("Reset") { _, _ ->
                    tercentang.clear()
                    prefs.edit().remove("tercentang").apply()
                    adapter.segarkan()
                    perbaruiProgres()
                }
                .show()
        }
        perbaruiProgres()
    }

    private fun perbaruiProgres() {
        val total = PerlengkapanData.list.size
        val siap = tercentang.size
        binding.tvProgresChecklist.text = "$siap dari $total perlengkapan siap"
        binding.progressChecklist.setProgress(siap * 100 / total, true)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
