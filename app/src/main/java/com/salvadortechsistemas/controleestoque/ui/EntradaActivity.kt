package com.salvadortechsistemas.controleestoque.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.salvadortechsistemas.controleestoque.data.AppDatabase
import com.salvadortechsistemas.controleestoque.data.Material
import com.salvadortechsistemas.controleestoque.databinding.ActivityEntradaBinding
import com.salvadortechsistemas.controleestoque.databinding.DialogAddEntradaBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.appcompat.app.AlertDialog

class EntradaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEntradaBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: EntradaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEntradaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        // Carrega materiais e inicializa Adapter
        CoroutineScope(Dispatchers.IO).launch {
            val materiais = db.materialDao().getAll()
            withContext(Dispatchers.Main) {
                adapter = EntradaAdapter(materiais)
                binding.recyclerEntradaItens.layoutManager = LinearLayoutManager(this@EntradaActivity)
                binding.recyclerEntradaItens.adapter = adapter

                binding.btnAddItemEntrada.setOnClickListener {
                    adapter.addItem()
                }

                binding.btnSalvarEntrada.setOnClickListener {
                    salvarEntradas()
                }
            }
        }
    }

    private fun salvarEntradas() {
        CoroutineScope(Dispatchers.IO).launch {
            adapter.itens.forEach { item ->
                val material = item.material
                val quantidadeAdicionar = item.quantidade

                if (material != null && quantidadeAdicionar != null) {
                    // Atualiza apenas a quantidade usando o código do material
                    val novaQtd = material.quantidade + quantidadeAdicionar
                    db.materialDao().updateQuantidade(material.codigo, novaQtd)
                }
            }
            withContext(Dispatchers.Main) {
                finish() // fecha activity após salvar
            }
        }
    }
}
