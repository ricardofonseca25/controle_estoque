package com.salvadortechsistemas.controleestoque.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "materiais")
data class Material(
    @PrimaryKey val codigo: String,
    val descricao: String,
    val unidade: String,
    val quantidade: Int
)