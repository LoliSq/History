package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OperationAdapter(
    private val operations: List<Operation>
) : RecyclerView.Adapter<OperationAdapter.OperationViewHolder>() {

    class OperationViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val typeText: TextView =
            view.findViewById(R.id.typeText)

        val materialText: TextView =
            view.findViewById(R.id.materialText)

        val dateText: TextView =
            view.findViewById(R.id.dateText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OperationViewHolder {

        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_operation,
                parent,
                false
            )

        return OperationViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: OperationViewHolder,
        position: Int
    ) {

        val operation = operations[position]

        holder.typeText.text =
            operation.operationType

        holder.materialText.text =
            "${operation.materialName} (${operation.quantity})"

        holder.dateText.text =
            operation.date
    }

    override fun getItemCount(): Int {
        return operations.size
    }
}