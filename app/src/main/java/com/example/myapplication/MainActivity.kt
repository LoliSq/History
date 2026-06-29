package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val materialsButton = findViewById<Button>(R.id.materialsButton)
        val addButton = findViewById<Button>(R.id.addButton)
        val historyButton = findViewById<Button>(R.id.historyButton)

        materialsButton.setOnClickListener {

            val intent = Intent(this, WarehouseActivity::class.java)
            startActivity(intent)

        }

        addButton.setOnClickListener {

            val intent = Intent(this, AddMaterialActivity::class.java)
            startActivity(intent)

        }

        historyButton.setOnClickListener {

            val intent = Intent(
                this,
                HistoryActivity::class.java
            )

            startActivity(intent)
        }
    }
}