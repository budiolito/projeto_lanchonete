package com.vinicius.lanchonete.data.model

data class Usuario(
    val nome: String,
    val telefone: String,
    val endereco: String,
    val numEndereco: String,
    val complementoEndereco : String,
    val email: String,
    val senha: String,
    val img: String? = null
)

