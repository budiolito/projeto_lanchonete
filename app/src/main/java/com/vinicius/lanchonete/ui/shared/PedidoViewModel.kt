package com.vinicius.lanchonete

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.vinicius.lanchonete.data.model.ItemPedido
import com.vinicius.lanchonete.data.model.Produto

/**
 * ViewModel que atua como a fonte central da verdade para o estado do pedido.
 *
 * Ele gerencia a lista de itens do pedido, calcula o valor total e expõe
 * esses dados para as camadas de UI (Fragments) através de LiveData,
 * garantindo que a tela sempre reflita o estado atual de forma reativa.
 */
class PedidoViewModel : ViewModel() {

    // --- LiveData para o Estado do Pedido ---

    // LiveData interno e mutável para a lista de itens. Apenas o ViewModel pode alterá-lo.
    private val _itensDoPedido = MutableLiveData<List<ItemPedido>>(emptyList())
    // LiveData público e imutável. A UI (Fragment) apenas "observa" os dados por aqui.
    val itensDoPedido: LiveData<List<ItemPedido>> = _itensDoPedido

    // LiveData interno e mutável para o valor total do pedido.
    private val _valorTotal = MutableLiveData<Double>(0.0)
    // LiveData público e imutável que a UI observa para exibir o total atualizado.
    val valorTotal: LiveData<Double> = _valorTotal

    // --- Funções Públicas (Lógica de Negócio) ---

    /**
     * Adiciona um produto ao pedido.
     * Se o produto já existe na lista, sua quantidade é incrementada.
     * Se não existe, é adicionado com quantidade 1. Após a modificação,
     * o valor total do pedido é recalculado.
     *
     * @param produto O [Produto] a ser adicionado.
     */
    fun adicionarItem(produto: Produto) {
        val listaAtual = _itensDoPedido.value?.toMutableList() ?: mutableListOf()
        val itemExistente = listaAtual.find { it.produto.id == produto.id }

        if (itemExistente != null) {
            itemExistente.quantidade++
        } else {
            val novoItemPedido = ItemPedido(produto = produto)
            listaAtual.add(novoItemPedido)
        }

        _itensDoPedido.value = listaAtual
        recalcularTotal()
    }

    /**
     * Remove uma unidade de um produto do pedido.
     * Se a quantidade do produto for maior que 1, ela é apenas decrementada.
     * Se a quantidade for 1, o item é removido da lista. O valor total
     * é recalculado se a lista for modificada.
     *
     * @param produto O [Produto] a ser removido.
     */
    fun removerItem(produto: Produto) {
        val listaAtual = _itensDoPedido.value?.toMutableList() ?: mutableListOf()
        val itemExistente = listaAtual.find { it.produto.id == produto.id }

        if (itemExistente != null) {
            if (itemExistente.quantidade > 1) {
                itemExistente.quantidade--
            } else {
                listaAtual.remove(itemExistente)
            }
            _itensDoPedido.value = listaAtual
            recalcularTotal()
        }
    }

    fun limparLista() {
        _itensDoPedido.value = mutableListOf()
        recalcularTotal()
    }

    // --- Funções Privadas (Lógica Interna) ---

    /**
     * Calcula o valor total com base na lista atual de itens (_itensDoPedido)
     * e atualiza o LiveData [_valorTotal], notificando qualquer observer.
     */
    private fun recalcularTotal() {
        val lista = _itensDoPedido.value
        val total = lista?.sumOf { item ->
            item.produto.preco * item.quantidade
        } ?: 0.0
        _valorTotal.value = total
    }
}