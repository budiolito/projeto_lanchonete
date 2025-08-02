package com.vinicius.lanchonete.ui.activities

import AuthViewModel
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vinicius.lanchonete.MainActivity
import com.vinicius.lanchonete.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ajustarLayoutParaTelaCheia()
        configurarListeners()
        configurarObservers()
    }

    override fun onStart() {
        super.onStart()

        if (authViewModel.isUsuarioLogado()) {
            navegarParaTelaPrincipal()
        }
    }

    private fun configurarListeners() {
        binding.btnConfirma.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val senha = binding.editSenha.text.toString().trim()

            if (email.isNotEmpty() && senha.isNotEmpty()) {
                authViewModel.fazerLogin(email, senha)
            } else {
                Toast.makeText(this, "Preencha e-mail e senha", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnCadastrar.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }

        binding.btnLimpar.setOnClickListener {
            binding.editEmail.setText("")
            binding.editSenha.setText("")
        }
    }

    private fun configurarObservers() {
        // Observa o resultado da tentativa de login.
        authViewModel.resultadoLogin.observe(this) { sucesso ->
            if (sucesso) {
                navegarParaTelaPrincipal()
            } else {
                Toast.makeText(this, "E-mail ou senha inválidos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun navegarParaTelaPrincipal() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun ajustarLayoutParaTelaCheia() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}