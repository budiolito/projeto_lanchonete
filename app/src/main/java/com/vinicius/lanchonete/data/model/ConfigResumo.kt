package com.vinicius.lanchonete.data.model

import android.content.Context
import android.widget.ArrayAdapter
import android.widget.Spinner

class Config {

    fun ConfigResumo(context: Context, spinner: Spinner) {
        val formasDePagamento = listOf(
            "Cartão de crédito",
            "Cartão de débito",
            "PIX",
            "Moeda Saquá"
        )
        val adapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, formasDePagamento)
        spinner.adapter = adapter
    }
}