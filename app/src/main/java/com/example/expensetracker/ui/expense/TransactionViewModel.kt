package com.example.expensetracker.ui.expense

import android.net.Uri
import androidx.lifecycle.*
import com.example.expensetracker.data.model.Transaction
import com.example.expensetracker.data.repository.ExpenseRepository
import kotlinx.coroutines.launch

class TransactionViewModel(private val repo: ExpenseRepository) : ViewModel() {
    val transactions = repo.observeTransactions()
    fun search(query: String) = repo.searchTransactions(query)
    fun save(transaction: Transaction, receipt: Uri? = null) = viewModelScope.launch { repo.saveTransaction(transaction, receipt) }
    fun delete(transaction: Transaction) = viewModelScope.launch { repo.deleteTransaction(transaction) }
    fun budgetWarning(limit: Double, spent: Double) = spent > limit
    fun spendingInsight(items: List<Transaction>) = "Your biggest category is ${items.groupBy { it.category }.maxByOrNull { it.value.sumOf { tx -> tx.amount } }?.key ?: "N/A"}. Try a 50/30/20 rule and automate savings."
}
