package com.salvadortechsistemas.controleestoque.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.salvadortechsistemas.controleestoque.data.Material
import com.salvadortechsistemas.controleestoque.databinding.ItemEstoqueBinding

class EstoqueAdapter(
    private var materiais: MutableList<Material>
) : RecyclerView.Adapter<EstoqueAdapter.EstoqueViewHolder>() {

    class EstoqueViewHolder(val binding: ItemEstoqueBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstoqueViewHolder {
        val binding = ItemEstoqueBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return EstoqueViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EstoqueViewHolder, position: Int) {
        val m = materiais[position]
        holder.binding.tvCodigo.text = m.codigo
        holder.binding.tvDescricao.text = m.descricao
        holder.binding.tvQuantidade.text = m.quantidade.toString()
    }

    override fun getItemCount(): Int = materiais.size

    fun setMateriais(novos: List<Material>) {
        materiais.clear()
        materiais.addAll(novos)
        notifyDataSetChanged()
    }
}
