package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditMaterialActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit_material)

        db = AppDatabase.getDatabase(this)

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val quantityEditText = findViewById<EditText>(R.id.quantityEditText)
        val saveButton = findViewById<Button>(R.id.saveButton)

        val id = intent.getIntExtra("id", 0)
        val name = intent.getStringExtra("name") ?: ""
        val quantity = intent.getIntExtra("quantity", 0)

        nameEditText.setText(name)
        quantityEditText.setText(quantity.toString())

        saveButton.setOnClickListener {

            val updatedMaterial = Material(
                id = id,
                name = nameEditText.text.toString(),
                quantity = quantityEditText.text.toString().toIntOrNull() ?: 0
            )

            db.materialDao().update(updatedMaterial)

            db.operationDao().insert(
                Operation(
                    operationType = "Изменение",
                    materialName = updatedMaterial.name,
                    quantity = updatedMaterial.quantity,
                    date = java.text.SimpleDateFormat(
                        "dd.MM.yyyy HH:mm",
                        java.util.Locale.getDefault()
                    ).format(java.util.Date())
                )
            )

            Toast.makeText(
                this,
                "Материал обновлён",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}