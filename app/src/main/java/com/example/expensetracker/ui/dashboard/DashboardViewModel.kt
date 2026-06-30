package com.example.expensetracker.ui.dashboard

import androidx.lifecycle.*
import com.example.expensetracker.data.model.TransactionType
import com.example.expensetracker.data.repository.ExpenseRepository
import kotlinx.coroutines.launch

class DashboardViewModel(private val repo: ExpenseRepository) : ViewModel() {
    val transactions = repo.observeTransactions()
    val summary = transactions.map { list ->
        val income = list.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val expenses = list.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        DashboardSummary(balance = income - expenses, income = income, expenses = expenses, savings = (income - expenses).coerceAtLeast(0.0))
    }
    fun sync() = repo.startRealtimeSync()
}

data class DashboardSummary(val balance: Double, val income: Double, val expenses: Double, val savings: Double)
