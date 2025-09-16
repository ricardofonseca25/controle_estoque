package com.salvadortechsistemas.controleestoque.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.salvadortechsistemas.controleestoque.data.AppDatabase
import com.salvadortechsistemas.controleestoque.databinding.ActivitySaidaBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SaidaActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySaidaBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: EntradaAdapter // podemos reutilizar o mesmo adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySaidaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        CoroutineScope(Dispatchers.IO).launch {
            val materiais = db.materialDao().getAll()
            withContext(Dispatchers.Main) {
                adapter = EntradaAdapter(materiais) // usa o mesmo adapter
                binding.recyclerSaidaItens.layoutManager = LinearLayoutManager(this@SaidaActivity)
                binding.recyclerSaidaItens.adapter = adapter

                binding.btnAddItemSaida.setOnClickListener {
                    adapter.addItem()
                }

                binding.btnSalvarSaida.setOnClickListener {
                    salvarSaidas()
                }
            }
        }
    }

    private fun salvarSaidas() {
        CoroutineScope(Dispatchers.IO).launch {
            adapter.itens.forEach { item ->
                val material = item.material
                val quantidadeRemover = item.quantidade

                if (material != null && quantidadeRemover != null) {
                    val novaQtd = material.quantidade - quantidadeRemover
                    if (novaQtd >= 0) {
                        db.materialDao().updateQuantidade(material.codigo, novaQtd)
                    }
                    // se quiser, pode exibir um aviso se tentar remover mais do que existe
                }
            }
            withContext(Dispatchers.Main) {
                finish() // fecha activity após salvar
            }
        }
    }
}
