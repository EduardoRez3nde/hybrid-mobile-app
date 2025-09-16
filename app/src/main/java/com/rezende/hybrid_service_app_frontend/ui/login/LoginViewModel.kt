package com.rezende.hybrid_service_app_frontend.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginResponse
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Factory para criar instâncias de [LoginViewModel] com o [UserRepository] necessário.
 *
 * @property repository Repositório de usuários utilizado para login.
 */
class LoginViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {

    /**
     * Cria uma instância de [LoginViewModel] se o [modelClass] for compatível.
     *
     * @param T Tipo genérico de [ViewModel].
     * @param modelClass Classe do ViewModel a ser criada.
     * @return Instância de [LoginViewModel] ou lança [IllegalArgumentException] se a classe for desconhecida.
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

/**
 * Representa o estado do processo de login.
 */
sealed class LoginResult {
    /** Indica que o login está em andamento. */
    object Loading : LoginResult()

    /** Indica que o login foi bem-sucedido.
     *  @param response Dados retornados pelo servidor após o login.
     */
    data class Success(val response: LoginResponse) : LoginResult()

    /** Indica que houve erro durante o login.
     *  @param message Mensagem de erro retornada.
     */
    data class Error(val message: String?) : LoginResult()

    object Idle : LoginResult()
}

/**
 * ViewModel responsável por gerenciar o estado de login do usuário.
 *
 * @property repository Repositório de usuários utilizado para efetuar o login.
 */
class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _loginState = MutableStateFlow<LoginResult>(LoginResult.Idle)
    val loginState = _loginState.asStateFlow()

    /**
     * Atualiza o estado do email conforme o usuário digita.
     *
     * @param newEmail Novo valor do campo email.
     */
    fun onEmailChange(newEmail: String) {
        _email.value = newEmail
    }

    /**
     * Atualiza o estado da senha conforme o usuário digita.
     *
     * @param newPassword Novo valor do campo senha.
     */
    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
    }

    /**
     * Executa o login do usuário utilizando os valores atuais de email e senha.
     * Atualiza [loginState] para Loading, Success ou Error dependendo do resultado.
     */
    fun loginUser() {
        viewModelScope.launch {
            _loginState.value = LoginResult.Loading
            try {
                val request = LoginRequest(username = _email.value, password = _password.value)
                val response = repository.login(request)
                _loginState.value = LoginResult.Success(response)
            } catch (e: Exception) {
                _loginState.value = LoginResult.Error(e.message)
                e.printStackTrace()
            }
        }
    }
}
