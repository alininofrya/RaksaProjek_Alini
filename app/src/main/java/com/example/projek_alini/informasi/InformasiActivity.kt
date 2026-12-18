package com.example.projek_alini.informasi

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.projek_alini.R
import com.example.projek_alini.databinding.ActivityInformasiBinding
import com.google.android.material.tabs.TabLayout

class InformasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInformasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityInformasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.toolbar.updatePadding(top = bars.top)
            v.updatePadding(left = bars.left, right = bars.right, bottom = bars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Pusat Informasi"
            setDisplayHomeAsUpEnabled(true)
        }

        // Tiga tab: isi diganti lewat listener tanpa ViewPager2 (ViewPager2 dipakai di Tutorial)
        val tabPanduan = binding.tabLayout.newTab().apply {
            text = "Panduan"
            icon = ContextCompat.getDrawable(this@InformasiActivity, R.drawable.ic_shield)
            // Badge tanpa angka (hanya titik)
            orCreateBadge.isVisible = true
        }
        val tabPerlengkapan = binding.tabLayout.newTab().apply {
            text = "Perlengkapan"
            icon = ContextCompat.getDrawable(this@InformasiActivity, R.drawable.ic_person)
            // Badge dengan angka: jumlah perlengkapan
            orCreateBadge.apply {
                isVisible = true
                number = 12
            }
        }
        val tabChecklist = binding.tabLayout.newTab().apply {
            text = "Checklist"
            icon = ContextCompat.getDrawable(this@InformasiActivity, R.drawable.ic_plus)
        }
        binding.tabLayout.addTab(tabPanduan)
        binding.tabLayout.addTab(tabPerlengkapan)
        binding.tabLayout.addTab(tabChecklist)

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                tampilkan(tab.position)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        if (savedInstanceState == null) tampilkan(0)
    }

    private fun tampilkan(posisi: Int) {
        val fragment = when (posisi) {
            0 -> TabPanduanFragment()
            1 -> TabPerlengkapanFragment()
            else -> TabChecklistFragment()
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.tab_container, fragment)
            .commit()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}