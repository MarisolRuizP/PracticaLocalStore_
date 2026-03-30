package com.example.localstore.viewModel

import androidx.lifecycle.ViewModel
import com.example.localstore.data.DataStoreManager
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

class AuthViewModel(private val datastore: DataStoreManager): ViewModel() {
    val is_logged_in = datastore.isLoggedInFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )

    fun login(user: String, pass: String) {
        if (user == "admin" && pass == "1234") {
            viewModelScope.launch {
                datastore.saveSession(user)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            datastore.logout()
        }
    }
}