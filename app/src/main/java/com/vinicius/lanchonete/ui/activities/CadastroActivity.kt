package com.vinicius.lanchonete.ui.activities

import AuthViewModel
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vinicius.lanchonete.data.model.Usuario
import com.vinicius.lanchonete.databinding.ActivityCadastroBinding
import java.io.File
import java.io.FileOutputStream

class CadastroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastroBinding
    private val authViewModel: AuthViewModel by viewModels()
    private var imagemSelecionadaUri: Uri? = null
    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                imagemSelecionadaUri = it
                binding.imagePerfil.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCadastroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarLayoutParaTelaCheia()
        configurarListenersDeClique()
        configurarObserverDoCadastro()
    }

    private fun configurarListenersDeClique() {

        binding.imagePerfil.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        // Listener para o botão principal de cadastro.
        binding.btnSalvar.setOnClickListener {
            processarFormularioDeCadastro()
        }
    }

    private fun processarFormularioDeCadastro() {
        val nome = binding.editNome.text.toString().trim()
        val telefone = binding.editTelefone.text.toString().trim()
        val endereco = binding.editEndereo.text.toString().trim()
        val numEndereco = binding.editEndnumero.text.toString().trim()
        val complementoEndereco = binding.editEndcomplemento.text.toString().trim()
        val email = binding.editEmail.text.toString().trim()
        val confirmaEmail = binding.editConfirmaEmail.text.toString().trim()
        val senha = binding.editPsw.text.toString().trim()
        val confirmaSenha = binding.editConfirmaPsw.text.toString().trim()

        // Garante que os campos essenciais foram preenchidos.
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha nome, e-mail e senha!", Toast.LENGTH_SHORT).show()
            return
        } else if (email != confirmaEmail || senha != confirmaSenha) {
            Toast.makeText(
                this,
                "Os valores em E-mail e Senha precisam ser idênticos aos do campo 'Confirma'",
                Toast.LENGTH_LONG
            ).show()
        } else {
            val caminhoDaImagemSalva = imagemSelecionadaUri?.let { uri ->
                salvarImagemNoArmazenamentoInterno(uri)
            }

            val novoUsuario = Usuario(
                nome,
                telefone,
                endereco,
                numEndereco,
                complementoEndereco,
                email,
                senha,
                caminhoDaImagemSalva
            )
            authViewModel.cadastrarUsuario(novoUsuario)
        }
    }

    private fun configurarObserverDoCadastro() {
        authViewModel.resultadoCadastro.observe(this) { sucesso ->
            if (sucesso) {
                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erro: E-mail já cadastrado.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun salvarImagemNoArmazenamentoInterno(uri: Uri): String? {
        return try {
            val inputStream = contentResolver.openInputStream(uri)
            val nomeArquivo = "perfil_${System.currentTimeMillis()}.jpg"
            val arquivo = File(filesDir, nomeArquivo)
            val outputStream = FileOutputStream(arquivo)

            inputStream?.copyTo(outputStream)
            inputStream?.close()
            outputStream.close()

            arquivo.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun configurarLayoutParaTelaCheia() {

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}