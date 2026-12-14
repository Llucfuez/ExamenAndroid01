package com.example.examenandroid1

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.examenandroid1.databinding.ItemTascaBinding

class TascaViewHolder(val binding: ItemTascaBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(tasca: Tasca){
        binding.tvTascaNom.text = tasca.nom
        binding.tvTipusTasca.text = tasca.categoria.nom
        binding.tvDataTasca.text = tasca.data
        binding.tvEstatTasca.text = tasca.estat.nom

        if (tasca.estat.nom == "No començada"){
            binding.tvEstatTasca.setTextColor(binding.root.context.getColor(R.color.NoComençada))
        } else if (tasca.estat.nom == "En curs"){
            binding.tvEstatTasca.setTextColor(binding.root.context.getColor(R.color.EnCurs))
        } else if(tasca.estat.nom == "Finalitzada"){
            binding.tvEstatTasca.setTextColor(binding.root.context.getColor(R.color.Finalitzada))
        }

    }
}