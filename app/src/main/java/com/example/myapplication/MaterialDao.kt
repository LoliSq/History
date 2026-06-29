package com.example.myapplication

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface MaterialDao {

    @Insert
    fun insert(material: Material)

    @Query("SELECT * FROM materials")
    fun getAll(): List<Material>

    @Delete
    fun delete(material: Material)

    @Delete
    fun deleteMaterials(materials: List<Material>)

    @Update
    fun update(material: Material)
}