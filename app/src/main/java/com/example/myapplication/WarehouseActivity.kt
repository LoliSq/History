package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.app.AlertDialog
import android.widget.Toast
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText


class WarehouseActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var adapter: MaterialAdapter
    private lateinit var materials: MutableList<Material>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_warehouse)

        db = AppDatabase.getDatabase(this)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val deleteButton = findViewById<Button>(R.id.deleteButton)

        val searchEditText = findViewById<EditText>(R.id.searchEditText)



        materials = db.materialDao().getAll().toMutableList()

        adapter = MaterialAdapter(materials) { material ->

            db.materialDao().delete(material)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        searchEditText.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    val filteredList = db.materialDao()
                        .getAll()
                        .filter {

                            it.name.contains(
                                s.toString(),
                                ignoreCase = true
                            )
                        }

                    materials.clear()
                    materials.addAll(filteredList)

                    adapter.notifyDataSetChanged()
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )

        deleteButton.setOnClickListener {

            val selectedMaterials =
                materials.filter { it.isSelected }

            if (selectedMaterials.isEmpty()) {

                Toast.makeText(
                    this,
                    "Выберите материалы",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Удаление")
                .setMessage(
                    "Удалить ${selectedMaterials.size} материалов?"
                )
                .setPositiveButton("Да") { _, _ ->

                    for (material in selectedMaterials) {

                        db.operationDao().insert(
                            Operation(
                                operationType = "Удаление",
                                materialName = material.name,
                                quantity = material.quantity,
                                date = java.text.SimpleDateFormat(
                                    "dd.MM.yyyy HH:mm",
                                    java.util.Locale.getDefault()
                                ).format(java.util.Date())
                            )
                        )
                    }

                    db.materialDao().deleteMaterials(selectedMaterials)

                    materials.removeAll(selectedMaterials)

                    adapter.notifyDataSetChanged()
                }
                .setNegativeButton("Нет", null)
                .show()
        }
    }

    override fun onResume() {
        super.onResume()

        materials.clear()
        materials.addAll(db.materialDao().getAll())

        adapter.notifyDataSetChanged()
    }
}