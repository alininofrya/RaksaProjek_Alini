package com.example.projek_alini.kontak

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projek_alini.data.entity.EmergencyContact
import com.example.projek_alini.databinding.ItemKontakBinding

class KontakAdapter(
    private val onCall: (EmergencyContact) -> Unit,
    private val onEdit: (EmergencyContact) -> Unit,
    private val onDelete: (EmergencyContact) -> Unit
) : RecyclerView.Adapter<KontakAdapter.KontakViewHolder>() {

    private val contacts = mutableListOf<EmergencyContact>()

    class KontakViewHolder(val binding: ItemKontakBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KontakViewHolder {
        val binding = ItemKontakBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return KontakViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KontakViewHolder, position: Int) {
        val contact = contacts[position]
        holder.binding.tvName.text = contact.name
        holder.binding.tvRelationship.text = contact.relationship
        holder.binding.tvPhone.text = contact.phone
        holder.binding.btnCall.setOnClickListener { onCall(contact) }
        holder.binding.btnEdit.setOnClickListener { onEdit(contact) }
        holder.binding.btnDelete.setOnClickListener { onDelete(contact) }
    }

    override fun getItemCount(): Int = contacts.size

    fun updateContacts(newContacts: List<EmergencyContact>) {
        contacts.clear()
        contacts.addAll(newContacts)
        notifyDataSetChanged()
    }
}
