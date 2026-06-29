package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_history)

        val db = AppDatabase.getDatabase(this)

        val recyclerView =
            findViewById<RecyclerView>(
                R.id.historyRecyclerView
            )

        val operations =
            db.operationDao().getAll()

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter =
            OperationAdapter(operations)
    }
}