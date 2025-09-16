package com.salvadortechsistemas.controleestoque.ui

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.salvadortechsistemas.controleestoque.data.AppDatabase
import com.salvadortechsistemas.controleestoque.data.Material
import com.salvadortechsistemas.controleestoque.databinding.ActivityMaterialBinding
import com.salvadortechsistemas.controleestoque.databinding.DialogAddMaterialBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MaterialActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMaterialBinding
    private lateinit var db: AppDatabase
    private val materiaisAdapter = MaterialAdapter(mutableListOf())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMaterialBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura RecyclerView
        binding.recyclerMateriais.layoutManager = LinearLayoutManager(this)
        binding.recyclerMateriais.adapter = materiaisAdapter

        // Inicializa o banco
        db = AppDatabase.getDatabase(this)

        // Carrega materiais do banco ao abrir
        loadMateriais()

        // Botão "+ Material" abre o diálogo
        binding.btnAddMaterial.text = "+ Material"
        binding.btnAddMaterial.setOnClickListener {
            showAddMaterialDialog()
        }
    }

    private fun loadMateriais() {
        CoroutineScope(Dispatchers.IO).launch {
            val materiais = db.materialDao().getAll() // suspending function
            withContext(Dispatchers.Main) {
                materiaisAdapter.setMateriais(materiais)
            }
        }
    }

    private fun showAddMaterialDialog() {
        val dialogBinding = DialogAddMaterialBinding.inflate(LayoutInflater.from(this))

        val dialog = AlertDialog.Builder(this)
            .setTitle("Adicionar Material")
            .setView(dialogBinding.root)
            .setPositiveButton("Salvar") { _, _ ->
                val codigo = dialogBinding.etCodigo.text.toString()
                val descricao = dialogBinding.etNome.text.toString()
                val unidade = dialogBinding.etQuantidade.text.toString()

                if (codigo.isNotEmpty() && descricao.isNotEmpty() && unidade.isNotEmpty()) {
                    val novoMaterial = Material(codigo, descricao, unidade, 0)
                    addMaterialToDatabase(novoMaterial)
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.show()
    }

    private fun addMaterialToDatabase(material: Material) {
        CoroutineScope(Dispatchers.IO).launch {
            db.materialDao().insert(material)
            val materiais = db.materialDao().getAll()
            withContext(Dispatchers.Main) {
                materiaisAdapter.setMateriais(materiais)
            }
        }
    }
}
