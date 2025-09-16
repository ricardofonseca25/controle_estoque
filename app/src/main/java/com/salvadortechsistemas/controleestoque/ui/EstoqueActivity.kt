package com.salvadortechsistemas.controleestoque.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.salvadortechsistemas.controleestoque.data.AppDatabase
import com.salvadortechsistemas.controleestoque.databinding.ActivityEstoqueBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EstoqueActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEstoqueBinding
    private lateinit var db: AppDatabase
    private val estoqueAdapter = EstoqueAdapter(mutableListOf())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEstoqueBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura RecyclerView
        binding.recyclerEstoque.layoutManager = LinearLayoutManager(this)
        binding.recyclerEstoque.adapter = estoqueAdapter

        // Inicializa o banco
        db = AppDatabase.getDatabase(this)

        // Carrega materiais do banco ao abrir
        loadEstoque()
    }

    private fun loadEstoque() {
        CoroutineScope(Dispatchers.IO).launch {
            val materiais = db.materialDao().getAll()
            withContext(Dispatchers.Main) {
                estoqueAdapter.setMateriais(materiais)
            }
        }
    }
}
