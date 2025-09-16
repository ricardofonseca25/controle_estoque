package com.salvadortechsistemas.controleestoque.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.salvadortechsistemas.controleestoque.data.Material
import com.salvadortechsistemas.controleestoque.databinding.ItemMaterialBinding

class MaterialAdapter(
    private val materiais: MutableList<Material>
) : RecyclerView.Adapter<MaterialAdapter.MaterialViewHolder>() {

    // ViewHolder usando ViewBinding
    class MaterialViewHolder(val binding: ItemMaterialBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaterialViewHolder {
        val binding = ItemMaterialBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MaterialViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MaterialViewHolder, position: Int) {
        val material = materiais[position]

        // Atualiza os campos do item
        holder.binding.tvNome.text = material.descricao
        holder.binding.tvCodigo.text = material.codigo
        holder.binding.tvQuantidade.text = material.unidade
    }

    override fun getItemCount(): Int = materiais.size

    // Adiciona novo material na lista e atualiza RecyclerView
    fun addMaterial(material: Material) {
        materiais.add(material)
        notifyItemInserted(materiais.size - 1)
    }

    // Opcional: atualizar toda a lista (por ex., quando carregar do banco)
    fun setMateriais(lista: List<Material>) {
        materiais.clear()
        materiais.addAll(lista)
        notifyDataSetChanged()
    }
}
