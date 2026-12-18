package com.example.projek_alini.informasi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_alini.databinding.ItemChecklistBinding

class ChecklistAdapter(
    private val data: List<PerlengkapanModel>,
    private val tercentang: MutableSet<String>,
    private val onChanged: () -> Unit
) : RecyclerView.Adapter<ChecklistAdapter.VH>() {

    inner class VH(val binding: ItemChecklistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemChecklistBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = data[position]
        with(holder.binding) {
            tvNamaChecklist.text = item.name
            imgChecklist.setImageResource(item.imageRes)
            // Listener dilepas dulu agar tidak terpicu saat status diatur ulang oleh RecyclerView
            cbChecklist.setOnCheckedChangeListener(null)
            cbChecklist.isChecked = item.name in tercentang
            cbChecklist.setOnCheckedChangeListener { _, dicentang ->
                if (dicentang) tercentang.add(item.name) else tercentang.remove(item.name)
                onChanged()
            }
            root.setOnClickListener { cbChecklist.toggle() }
        }
    }

    override fun getItemCount() = data.size

    @android.annotation.SuppressLint("NotifyDataSetChanged")
    fun segarkan() = notifyDataSetChanged()
}
