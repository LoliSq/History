package com.example.myapplication

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MaterialAdapter(
    private val materials: MutableList<Material>,
    private val onDeleteClick: (Material) -> Unit
) : RecyclerView.Adapter<MaterialAdapter.MaterialViewHolder>() {

    class MaterialViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val nameText: TextView = view.findViewById(R.id.nameText)
        val quantityText: TextView = view.findViewById(R.id.quantityText)
        val checkBox: CheckBox = view.findViewById(R.id.selectCheckBox)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaterialViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_material, parent, false)

        return MaterialViewHolder(view)
    }

    override fun onBindViewHolder(holder: MaterialViewHolder, position: Int) {

        val material = materials[position]

        holder.nameText.text = material.name
        holder.quantityText.text = "Количество: ${material.quantity}"

        holder.itemView.setOnClickListener {

            val intent = android.content.Intent(
                holder.itemView.context,
                EditMaterialActivity::class.java
            )

            intent.putExtra("id", material.id)
            intent.putExtra("name", material.name)
            intent.putExtra("quantity", material.quantity)

            holder.itemView.context.startActivity(intent)
        }

        holder.checkBox.isChecked = material.isSelected

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            material.isSelected = isChecked
        }
    }

    override fun getItemCount(): Int {
        return materials.size
    }
}