package com.example.expensetracker.ui.auth

import androidx.lifecycle.*
import com.example.expensetracker.data.repository.ExpenseRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: ExpenseRepository) : ViewModel() {
    val error = MutableLiveData<String?>(); val authenticated = MutableLiveData(false)
    fun login(email: String, password: String) = viewModelScope.launch { runCatching { repo.login(email, password) }.onSuccess { authenticated.value = true }.onFailure { error.value = it.message } }
    fun signup(name: String, email: String, password: String) = viewModelScope.launch { runCatching { repo.signup(name, email, password) }.onSuccess { authenticated.value = true }.onFailure { error.value = it.message } }
    fun forgot(email: String) = viewModelScope.launch { runCatching { repo.resetPassword(email) }.onFailure { error.value = it.message } }
    fun logout() = repo.logout()
}
