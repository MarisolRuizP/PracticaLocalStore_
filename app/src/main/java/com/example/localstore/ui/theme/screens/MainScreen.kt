package com.example.localstore.ui.theme.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.localstore.viewModel.AuthViewModel

@Composable
fun MainScreen(viewModel: AuthViewModel) {
    val isLogged by viewModel.is_logged_in.collectAsState()
    if(isLogged) {
      HomeScreen({viewModel.logout()})
    } else {
        LoginScreen(viewModel = viewModel)
    }
}
