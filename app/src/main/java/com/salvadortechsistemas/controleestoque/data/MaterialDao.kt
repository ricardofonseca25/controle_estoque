package com.salvadortechsistemas.controleestoque.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface MaterialDao {
    @Insert
    suspend fun insert(material: Material)

    @Query("SELECT * FROM materiais")
    suspend fun getAll(): List<Material>

    @Query("UPDATE materiais SET quantidade = :quantidade WHERE codigo = :codigo")
    suspend fun updateQuantidade(codigo: String, quantidade: Int)

}
