package com.example.loginonline

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loginonline.data.OfflineUsersRepository
import com.example.loginonline.data.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val userRepository: UserRepository) : ViewModel() {
    var loginSuccess by mutableStateOf(false)
    var errorMessage by mutableStateOf("")

    fun authUser(email: String, pass: String) {
        viewModelScope.launch {
            // Buscamos en la DB (usando la función que añadimos al DAO)
            val user = (userRepository as OfflineUsersRepository).login(email, pass)
            if (user != null) {
                loginSuccess = true
            } else {
                errorMessage = "Credenciales incorrectas"
            }
        }
    }
}