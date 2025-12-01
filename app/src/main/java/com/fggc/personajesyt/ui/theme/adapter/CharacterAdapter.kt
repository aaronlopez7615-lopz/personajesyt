package com.example.rickmortyretrofit.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rickmortyretrofit.data.model.Character
import com.fggc.personajesyt.databinding.ItemCharacterBinding

class CharacterAdapter(private val list: List<Character>) :
    RecyclerView.Adapter<CharacterAdapter.Holder>() {

    inner class Holder(val binding: ItemCharacterBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemCharacterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = list[position]
        holder.binding.tvName.text = item.name
        holder.binding.tvSpecies.text = "${item.species ?: "Unknown"} • ${item.status ?: ""}"

        Glide.with(holder.binding.imgAvatar.context)
            .load(item.image)
            .centerCrop()
            .into(holder.binding.imgAvatar)
    }

    override fun getItemCount(): Int = list.size
}
