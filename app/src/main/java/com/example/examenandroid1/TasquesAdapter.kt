package com.example.examenandroid1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenandroid1.databinding.ItemTascaBinding

class TasquesAdapter : RecyclerView.Adapter<TascaViewHolder>() {

    private var tasques = listOf<Tasca>()

    fun setTasques(novesTasques: List<Tasca>) {
        tasques = novesTasques
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TascaViewHolder {
        val binding = ItemTascaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TascaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TascaViewHolder, position: Int) {
        holder.bind(tasques[position])
    }

    override fun getItemCount(): Int {
        return tasques.size
    }

}