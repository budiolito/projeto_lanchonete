package com.vinicius.lanchonete.data.model

open class Produto(val id : Int, val nome : String , val descricao : String , val preco : Double , val img : Int = 0)

class Lanche(id:Int,nome: String,descricao: String,preco: Double,img: Int = 0) : Produto(id,nome, descricao, preco, img)
class Bebida(id:Int,nome: String,descricao: String,preco: Double,img: Int = 0) : Produto(id,nome, descricao, preco, img)