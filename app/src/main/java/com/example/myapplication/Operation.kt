package com.example.myapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "operations")
data class Operation(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val operationType: String,
    val materialName: String,
    val quantity: Int,
    val date: String
)