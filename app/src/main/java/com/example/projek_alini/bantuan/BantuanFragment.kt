package com.example.projek_alini.bantuan

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_alini.R
import com.example.projek_alini.databinding.FragmentBantuanBinding
import com.google.android.material.snackbar.Snackbar

class BantuanFragment : Fragment() {
    private var _binding: FragmentBantuanBinding? = null
    private val binding get() = _binding!!

    // Meminta izin lokasi, lalu langsung membagikan lokasi bila diizinkan
    private val izinLokasi = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { hasil ->
        if (hasil.values.any { it }) {
            bagikanLokasi()
        } else {
            Snackbar.make(binding.root, "Izin lokasi ditolak", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBantuanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val layanan = listOf(
            Layanan("Darurat Umum", "112", "Layanan darurat terpadu", R.drawable.ic_sos, "#E63946"),
            Layanan("Ambulans / IGD", "119", "Ambulans dan gawat darurat", R.drawable.ic_ambulans, "#1450A0"),
            Layanan("Polisi", "110", "Kepolisian", R.drawable.ic_shield, "#02082E"),
            Layanan("Pemadam Kebakaran", "113", "Kebakaran dan penyelamatan", R.drawable.ic_bakar, "#F4A261"),
            Layanan("Basarnas / SAR", "115", "Pencarian dan pertolongan", R.drawable.ic_sar, "#7DBF22")
        )

        binding.rvLayanan.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLayanan.adapter = LayananAdapter(layanan) { item ->
            Log.d("BantuanFragment", "Hubungi ${item.nomor}")
            Toast.makeText(requireContext(), "Menghubungi ${item.nomor}", Toast.LENGTH_SHORT).show()
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${item.nomor}")))
        }

        binding.btnBagikan.setOnClickListener {
            val diizinkan = ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(
                    requireContext(), Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED

            if (diizinkan) {
                bagikanLokasi()
            } else {
                izinLokasi.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    // Mengambil lokasi terakhir dari semua penyedia lokasi, lalu membagikannya sebagai tautan peta
    @SuppressLint("MissingPermission")
    private fun bagikanLokasi() {
        val manager = requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val lokasi: Location? = manager.getProviders(true)
            .mapNotNull { manager.getLastKnownLocation(it) }
            .maxByOrNull { it.time }

        if (lokasi == null) {
            Snackbar.make(
                binding.root,
                "Lokasi belum tersedia. Aktifkan GPS lalu coba lagi.",
                Snackbar.LENGTH_LONG
            ).show()
            return
        }

        val tautan = "https://maps.google.com/?q=${lokasi.latitude},${lokasi.longitude}"
        Log.d("BantuanFragment", "Lokasi: $tautan")
        val kirim = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Saya butuh bantuan darurat. Ini lokasi saya: $tautan"
            )
        }
        startActivity(Intent.createChooser(kirim, "Bagikan lokasi lewat"))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
