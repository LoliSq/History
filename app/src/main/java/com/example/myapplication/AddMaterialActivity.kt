package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class AddMaterialActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_material)

        db = AppDatabase.getDatabase(this)

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val countEditText = findViewById<EditText>(R.id.countEditText)
        val saveButton = findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {

            val name = nameEditText.text.toString()
            val count = countEditText.text.toString()

            if (name.isNotEmpty() && count.isNotEmpty()) {

                val material = Material(
                    name = name,
                    quantity = count.toInt()
                )

                lifecycleScope.launch {

                    withContext(Dispatchers.IO) {
                        db.materialDao().insert(material)
                        db.operationDao().insert(
                            Operation(
                                operationType = "Добавление",
                                materialName = material.name,
                                quantity = material.quantity,
                                date = java.text.SimpleDateFormat(
                                    "dd.MM.yyyy HH:mm",
                                    java.util.Locale.getDefault()
                                ).format(java.util.Date())
                            )
                        )
                    }

                    Toast.makeText(
                        this@AddMaterialActivity,
                        "Материал добавлен",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
            }
        }
    }
}