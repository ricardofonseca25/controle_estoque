@file:OptIn(ExperimentalMaterial3Api::class)

package com.salvadortechsistemas.controleestoque

import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.salvadortechsistemas.controleestoque.ui.theme.ControleDeEstoqueTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControleDeEstoqueTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current // pega o contexto atual

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("SalvadorTech Sistemas | Controle de Estoque") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    // abre MaterialActivity
                    context.startActivity(Intent(context, com.salvadortechsistemas.controleestoque.ui.MaterialActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Materiais")
            }

            Button(
                onClick = {
                    context.startActivity(Intent(context, com.salvadortechsistemas.controleestoque.ui.EntradaActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Entradas")
            }

            Button(
                onClick = {context.startActivity(Intent(context, com.salvadortechsistemas.controleestoque.ui.SaidaActivity::class.java))},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Saídas")
            }

            Button(
                onClick = {context.startActivity(Intent(context, com.salvadortechsistemas.controleestoque.ui.EstoqueActivity::class.java))},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Posição de Estoque")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ControleDeEstoqueTheme {
        MainScreen()
    }
}
