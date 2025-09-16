package com.salvadortechsistemas.controleestoque.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.RecyclerView
import com.salvadortechsistemas.controleestoque.data.Material
import com.salvadortechsistemas.controleestoque.databinding.ItemEntradaBinding

class EntradaItem(var material: Material?, var quantidade: Int?)

class EntradaAdapter(
    private val materiais: List<Material>
) : RecyclerView.Adapter<EntradaAdapter.EntradaViewHolder>() {

    val itens = mutableListOf<EntradaItem>()

    inner class EntradaViewHolder(val binding: ItemEntradaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntradaViewHolder {
        val binding = ItemEntradaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EntradaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EntradaViewHolder, position: Int) {
        val item = itens[position]

        // Adapter para o spinner: mostrar "codigo - descricao"
        val spinnerAdapter = ArrayAdapter(
            holder.itemView.context,
            android.R.layout.simple_spinner_item,
            materiais.map { "${it.codigo} - ${it.descricao}" }
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        holder.binding.spinnerMaterial.adapter = spinnerAdapter

        // Seleção atual (se já houver)
        item.material?.let {
            val index = materiais.indexOfFirst { m -> m.codigo == it.codigo }
            if (index >= 0) holder.binding.spinnerMaterial.setSelection(index)
        }

        // Listener de seleção
        holder.binding.spinnerMaterial.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    pos: Int,
                    id: Long
                ) {
                    item.material = materiais[pos]
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    item.material = null
                }
            }

        // Quantidade
        holder.binding.etQuantidadeEntrada.setText(item.quantidade?.toString() ?: "")
        holder.binding.etQuantidadeEntrada.addTextChangedListener {
            item.quantidade = it.toString().toIntOrNull()
        }

        // Botão remover item
        holder.binding.btnRemoverItem.setOnClickListener {
            val posAtual = holder.bindingAdapterPosition
            if (posAtual != RecyclerView.NO_POSITION) {
                itens.removeAt(posAtual)
                notifyItemRemoved(posAtual)
            }
        }
    }

    override fun getItemCount(): Int = itens.size

    fun addItem() {
        itens.add(EntradaItem(null, null))
        notifyItemInserted(itens.size - 1)
    }
}
