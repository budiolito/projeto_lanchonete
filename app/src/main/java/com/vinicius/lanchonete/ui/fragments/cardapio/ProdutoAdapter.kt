package com.vinicius.lanchonete.ui.fragments.cardapio

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vinicius.lanchonete.data.model.ItemPedido
import com.vinicius.lanchonete.data.model.Produto
import com.vinicius.lanchonete.databinding.ItemCardCardapioBinding
import java.text.NumberFormat
import java.util.Locale

class ProdutoAdapter(
    private var context: Context,
    val listaProdutos: ArrayList<Produto>
) : RecyclerView.Adapter<ProdutoAdapter.ViewHolder>() {

    var onAdd: (Produto)-> Unit = {}
    private var quantidadePedido = mapOf<Int, Int>()

    fun atualizarQuantidade(pedido: List<ItemPedido>) {
        quantidadePedido = pedido.associateBy({it.produto.id}, {it.quantidade})
        notifyDataSetChanged()
    }

    class ViewHolder(val binding: ItemCardCardapioBinding)
        : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Produto, quantidade: Int) {
            binding.txtLanche.text      = item.nome
            binding.txtDescrLanche.text = item.descricao

            val ptBr = Locale("pt", "BR")
            val formatoMoeda = NumberFormat.getCurrencyInstance(ptBr)
            val preco = formatoMoeda.format(item.preco)
            binding.precoLanche.text = preco
            binding.imgLanche.setImageResource(item.img)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemCardCardapioBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return listaProdutos.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = listaProdutos[position]
        val quantidade = quantidadePedido[produto.id] ?: 0
        holder.bind(produto, quantidade)
        holder.binding.addLanche.setOnClickListener {
            onAdd(produto)
        }
    }
}