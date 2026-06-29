package com.example.myapplication

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface OperationDao {

    @Insert
    fun insert(operation: Operation)

    @Query("SELECT * FROM operations ORDER BY id DESC")
    fun getAll(): List<Operation>
}