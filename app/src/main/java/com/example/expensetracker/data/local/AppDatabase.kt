package com.example.expensetracker.data.local

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.expensetracker.data.model.*

@Dao interface TransactionDao {
    @Query("SELECT * FROM transactions WHERE userId=:userId ORDER BY date DESC") fun observeAll(userId: String): LiveData<List<Transaction>>
    @Query("SELECT * FROM transactions WHERE userId=:userId AND (note LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%') ORDER BY date DESC") fun search(userId: String, query: String): LiveData<List<Transaction>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(transaction: Transaction)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertAll(items: List<Transaction>)
    @Delete suspend fun delete(transaction: Transaction)
}

@Dao interface BudgetDao { @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(budget: Budget); @Query("SELECT * FROM budgets WHERE userId=:userId AND monthKey=:monthKey") fun observe(userId: String, monthKey: String): LiveData<Budget?> }

@Database(entities = [Transaction::class, Budget::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao; abstract fun budgetDao(): BudgetDao
    companion object { @Volatile private var instance: AppDatabase? = null
        fun get(context: Context) = instance ?: synchronized(this) { instance ?: Room.databaseBuilder(context, AppDatabase::class.java, "expense_tracker.db").fallbackToDestructiveMigration().build().also { instance = it } }
    }
}

class Converters {
    @TypeConverter fun txType(value: TransactionType) = value.name; @TypeConverter fun txType(value: String) = TransactionType.valueOf(value)
    @TypeConverter fun payment(value: PaymentMethod) = value.name; @TypeConverter fun payment(value: String) = PaymentMethod.valueOf(value)
}
