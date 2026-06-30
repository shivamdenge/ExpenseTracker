package com.example.expensetracker.ui.expense

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.*
import com.example.expensetracker.R
import com.example.expensetracker.data.model.Transaction

class TransactionAdapter(private val onClick: (Transaction) -> Unit) : ListAdapter<Transaction, TransactionAdapter.VH>(Diff) {
    object Diff : DiffUtil.ItemCallback<Transaction>() { override fun areItemsTheSame(a: Transaction, b: Transaction) = a.id == b.id; override fun areContentsTheSame(a: Transaction, b: Transaction) = a == b }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(LayoutInflater.from(parent.context).inflate(R.layout.item_transaction, parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position), onClick)
    class VH(view: View) : RecyclerView.ViewHolder(view) { fun bind(item: Transaction, onClick: (Transaction) -> Unit) { itemView.findViewById<TextView>(R.id.title).text = item.note.ifBlank { item.category }; itemView.findViewById<TextView>(R.id.amount).text = "${item.type}: ${item.amount}"; itemView.setOnClickListener { onClick(item) } } }
}
