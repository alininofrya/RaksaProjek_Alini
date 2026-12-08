package com.example.projek_alini.bantuan

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_alini.databinding.ItemLayananBinding

class LayananAdapter(
    private val data: List<Layanan>,
    private val onItemClick: (Layanan) -> Unit
) : RecyclerView.Adapter<LayananAdapter.LayananViewHolder>() {

    inner class LayananViewHolder(val binding: ItemLayananBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LayananViewHolder {
        val binding = ItemLayananBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LayananViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LayananViewHolder, position: Int) {
        val item = data[position]
        with(holder.binding) {
            imgIcon.setImageResource(item.ikon)
            imgIcon.backgroundTintList = ColorStateList.valueOf(Color.parseColor(item.warna))
            tvNama.text = item.nama
            tvKeterangan.text = item.keterangan
            tvNomor.text = item.nomor
            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount(): Int = data.size
}
