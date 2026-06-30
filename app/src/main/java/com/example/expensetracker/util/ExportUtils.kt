package com.example.expensetracker.util

import android.content.Context
import com.example.expensetracker.data.model.Transaction
import java.io.File

object ExportUtils {
    fun exportCsv(context: Context, items: List<Transaction>): File { val file = File(context.cacheDir, "expenses.csv"); file.writeText("date,type,category,amount,note\n" + items.joinToString("\n") { "${it.date},${it.type},${it.category},${it.amount},${it.note}" }); return file }
    fun suggestCurrencyConversion(amount: Double, rate: Double) = amount * rate
}
