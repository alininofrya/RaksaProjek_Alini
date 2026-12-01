package com.example.projek_alini.riwayat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_alini.data.model.Riwayat
import com.example.projek_alini.databinding.ItemRiwayatBinding

class RiwayatAdapter(
    private val onEdit: (Riwayat) -> Unit,
    private val onDelete: (Riwayat) -> Unit
) : RecyclerView.Adapter<RiwayatAdapter.RiwayatViewHolder>() {

    private val items = mutableListOf<Riwayat>()

    class RiwayatViewHolder(val binding: ItemRiwayatBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RiwayatViewHolder {
        val binding = ItemRiwayatBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RiwayatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RiwayatViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvKondisi.text = item.kondisi
        holder.binding.tvTindakan.text = item.tindakan
        holder.binding.tvKeterangan.text = item.keterangan
        holder.binding.btnEdit.setOnClickListener { onEdit(item) }
        holder.binding.btnDelete.setOnClickListener { onDelete(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<Riwayat>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
