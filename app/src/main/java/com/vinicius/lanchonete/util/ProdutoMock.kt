package com.vinicius.lanchonete.util

import com.vinicius.lanchonete.R
import com.vinicius.lanchonete.data.model.Bebida
import com.vinicius.lanchonete.data.model.Lanche
import com.vinicius.lanchonete.data.model.Produto

class ProdutoMock {
    val listaLanches = ArrayList<Produto>()
    val listaBebidas = ArrayList<Produto>()
    init {
        listaLanches.add(Lanche(1,"Mac Senai","Pão, salada, carne artesanal e molho especial",15.90,
            R.drawable.lanche1
        ))
        listaLanches.add(Lanche(2,"Mac Senai Bacon","Pão, salada, carne artesanal, bacon e molho especial",17.90,
            R.drawable.lanche2
        ))
        listaLanches.add(Lanche(3,"Mac Senai Triplo","Pão, salada, 3 carnes artesanais e molho especial",23.90,
            R.drawable.lanche_3
        ))
        listaBebidas.add(Bebida(4,"Guaraná","Lata de 390ml",5.0, R.drawable.guaran_))
        listaBebidas.add(Bebida(5,"Guaravita","Copo de 290 ml",3.0, R.drawable.guaravita))
        listaBebidas.add(Bebida(6,"Coca-Cola","Lata de 390ml",5.0, R.drawable.coca_cola))

    }
}