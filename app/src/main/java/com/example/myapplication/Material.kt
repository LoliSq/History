package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "materials")
data class Material(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val quantity: Int,

    var isSelected: Boolean = false
)