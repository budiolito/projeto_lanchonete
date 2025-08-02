import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.vinicius.lanchonete.data.model.Usuario

/**
 * ViewModel responsável por toda a lógica de autenticação e gerenciamento de sessão.
 *
 * Esta classe se comunica com a camada de dados (simulada com SharedPreferences)
 * e expõe o estado atual para as Activities (UI) através de LiveData,
 * garantindo que a UI reaja a mudanças como login, cadastro e logout.
 *
 * @param application O contexto da aplicação, necessário para acessar SharedPreferences.
 */
class AuthViewModel(application: Application) : AndroidViewModel(application) {

    // --- Constantes e Configuração ---

    // Nomes usados como chaves para salvar dados no SharedPreferences.
    private val PREFS_NAME = "user_prefs"
    private val USERS_KEY = "user_list"
    private val SESSION_KEY = "is_logged_in"
    private val LOGGED_IN_EMAIL_KEY = "logged_in_user_email"

    private val sharedPreferences = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson() // Ferramenta para converter objetos em texto (JSON) e vice-versa.

    // --- LiveData para Comunicação com a UI ---

    // LiveData que notifica a UI sobre o sucesso ou falha do cadastro.
    private val _resultadoCadastro = MutableLiveData<Boolean>()
    val resultadoCadastro: LiveData<Boolean> = _resultadoCadastro

    // LiveData que notifica a UI sobre o sucesso ou falha do login.
    private val _resultadoLogin = MutableLiveData<Boolean>()
    val resultadoLogin: LiveData<Boolean> = _resultadoLogin

    // LiveData que guarda os dados do usuário atualmente logado.
    private val _usuarioLogado = MutableLiveData<Usuario?>()
    val usuarioLogado: LiveData<Usuario?> = _usuarioLogado

    // --- Funções Públicas (Lógica de Negócio) ---

    /**
     * Cadastra um novo usuário, verificando se o e-mail já existe.
     * @param novoUsuario O objeto [Usuario] com os dados a serem cadastrados.
     */
    fun cadastrarUsuario(novoUsuario: Usuario) {
        val usuarios = getListaDeUsuarios().toMutableList()

        if (usuarios.any { it.email == novoUsuario.email }) {
            _resultadoCadastro.value = false // Falha: e-mail já em uso
            return
        }

        usuarios.add(novoUsuario)
        salvarListaDeUsuarios(usuarios)
        _resultadoCadastro.value = true // Sucesso
    }

    /**
     * Realiza o login, verificando e-mail e senha. Se bem-sucedido,
     * salva a sessão e o e-mail do usuário.
     */
    fun fazerLogin(email: String, senha: String) {
        val usuarios = getListaDeUsuarios()
        val usuarioEncontrado = usuarios.find { it.email == email && it.senha == senha }

        if (usuarioEncontrado != null) {
            sharedPreferences.edit()
                .putBoolean(SESSION_KEY, true)
                .putString(LOGGED_IN_EMAIL_KEY, email)
                .apply()
            _resultadoLogin.value = true
        } else {
            _resultadoLogin.value = false
        }
    }

    /**
     * Encerra a sessão do usuário, limpando os dados de sessão do SharedPreferences.
     */
    fun fazerLogout() {
        sharedPreferences.edit()
            .putBoolean(SESSION_KEY, false)
            .remove(LOGGED_IN_EMAIL_KEY)
            .apply()
    }

    /**
     * Carrega os dados do usuário logado e os publica no LiveData [usuarioLogado].
     */
    fun carregarDadosUsuarioLogado() {
        val emailLogado = sharedPreferences.getString(LOGGED_IN_EMAIL_KEY, null)
        if (emailLogado != null) {
            val usuarios = getListaDeUsuarios()
            val usuarioEncontrado = usuarios.find { it.email == emailLogado }
            _usuarioLogado.value = usuarioEncontrado
        } else {
            _usuarioLogado.value = null
        }
    }

    /**
     * Verifica de forma síncrona se há um usuário logado.
     * Ideal para verificações rápidas na inicialização da Activity.
     * @return `true` se houver uma sessão ativa, `false` caso contrário.
     */
    fun isUsuarioLogado(): Boolean {
        return sharedPreferences.getBoolean(SESSION_KEY, false)
    }

    // --- Funções Privadas (Acesso aos Dados) ---

    /**
     * Busca a lista de usuários salva como JSON no SharedPreferences
     * e a converte de volta para uma lista de objetos [Usuario].
     */
    private fun getListaDeUsuarios(): List<Usuario> {
        val json = sharedPreferences.getString(USERS_KEY, null)
        return if (json != null) {
            val type = object : TypeToken<List<Usuario>>() {}.type
            gson.fromJson(json, type)
        } else {
            emptyList()
        }
    }

    /**
     * Converte a lista de objetos [Usuario] para o formato JSON (texto)
     * e a salva no SharedPreferences.
     */
    private fun salvarListaDeUsuarios(usuarios: List<Usuario>) {
        val json = gson.toJson(usuarios)
        sharedPreferences.edit().putString(USERS_KEY, json).apply()
    }
}