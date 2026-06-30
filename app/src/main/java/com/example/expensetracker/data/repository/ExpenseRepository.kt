package com.example.expensetracker.data.repository

import android.net.Uri
import com.example.expensetracker.data.local.AppDatabase
import com.example.expensetracker.data.model.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.UUID

class ExpenseRepository(private val db: AppDatabase) {
    private val auth = FirebaseAuth.getInstance(); private val firestore = FirebaseFirestore.getInstance(); private val storage = FirebaseStorage.getInstance()
    val uid get() = auth.currentUser?.uid.orEmpty()
    fun observeTransactions() = db.transactionDao().observeAll(uid)
    fun searchTransactions(query: String) = db.transactionDao().search(uid, query)
    suspend fun login(email: String, password: String) = auth.signInWithEmailAndPassword(email, password).await()
    suspend fun signup(name: String, email: String, password: String) { val result = auth.createUserWithEmailAndPassword(email, password).await(); result.user?.sendEmailVerification()?.await(); firestore.collection("users").document(result.user!!.uid).set(UserProfile(result.user!!.uid, name, email)).await() }
    suspend fun resetPassword(email: String) = auth.sendPasswordResetEmail(email).await()
    fun logout() = auth.signOut()
    suspend fun saveTransaction(tx: Transaction, receipt: Uri? = null) { val id = tx.id.ifBlank { UUID.randomUUID().toString() }; val uploaded = receipt?.let { uploadReceipt(id, it) }; val finalTx = tx.copy(id = id, userId = uid, receiptUrl = uploaded ?: tx.receiptUrl); db.transactionDao().upsert(finalTx); firestore.collection("users").document(uid).collection("transactions").document(id).set(finalTx).await() }
    suspend fun deleteTransaction(tx: Transaction) { db.transactionDao().delete(tx); firestore.collection("users").document(uid).collection("transactions").document(tx.id).delete().await() }
    suspend fun setBudget(monthKey: String, limit: Double) { val budget = Budget(monthKey, uid, limit); db.budgetDao().upsert(budget); firestore.collection("users").document(uid).collection("budgets").document(monthKey).set(budget).await() }
    fun observeBudget(monthKey: String) = db.budgetDao().observe(uid, monthKey)
    fun startRealtimeSync() { firestore.collection("users").document(uid).collection("transactions").addSnapshotListener { snap, _ -> snap?.toObjects(Transaction::class.java)?.let { items -> GlobalScope.launch(Dispatchers.IO) { db.transactionDao().upsertAll(items) } } } }
    private suspend fun uploadReceipt(id: String, uri: Uri): String { val ref = storage.reference.child("receipts/$uid/$id.jpg"); ref.putFile(uri).await(); return ref.downloadUrl.await().toString() }
}
