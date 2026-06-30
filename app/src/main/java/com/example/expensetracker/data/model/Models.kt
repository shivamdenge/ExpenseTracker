package com.example.expensetracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TransactionType { EXPENSE, INCOME }
enum class ExpenseCategory { FOOD, TRAVEL, SHOPPING, BILLS, EDUCATION, HEALTH, ENTERTAINMENT, OTHERS }
enum class PaymentMethod { CASH, CARD, UPI, BANK, WALLET }

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey val id: String = "",
    val userId: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val amount: Double = 0.0,
    val note: String = "",
    val category: String = ExpenseCategory.OTHERS.name,
    val paymentMethod: PaymentMethod = PaymentMethod.UPI,
    val date: Long = System.currentTimeMillis(),
    val receiptUrl: String? = null,
    val recurringMonthly: Boolean = false,
    val groupId: String? = null
)

@Entity(tableName = "budgets")
data class Budget(@PrimaryKey val monthKey: String = "", val userId: String = "", val limit: Double = 0.0)

data class UserProfile(val uid: String = "", val name: String = "", val email: String = "", val currency: String = "USD", val photoUrl: String? = null)

data class SharedGroup(val id: String = "", val name: String = "", val memberIds: List<String> = emptyList())
