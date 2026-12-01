package com.example.projek_alini.bantuan

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.projek_alini.databinding.ItemLayananBinding

class LayananAdapter(context: Context, private val data: List<Layanan>) :
    ArrayAdapter<Layanan>(context, 0, data) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val b = if (convertView == null) {
            ItemLayananBinding.inflate(LayoutInflater.from(context), parent, false)
        } else {
            ItemLayananBinding.bind(convertView)
        }
        val item = data[position]
        b.imgIcon.setImageResource(item.ikon)
        b.imgIcon.backgroundTintList = ColorStateList.valueOf(Color.parseColor(item.warna))
        b.tvNama.text = item.nama
        b.tvKeterangan.text = item.keterangan
        b.tvNomor.text = item.nomor
        return b.root
    }
}
