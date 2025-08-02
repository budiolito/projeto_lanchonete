package com.vinicius.lanchonete.ui.fragments.pedido

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vinicius.lanchonete.data.model.ItemPedido
import com.vinicius.lanchonete.databinding.ItemCardPedidoBinding
import java.text.NumberFormat
import java.util.Locale

class PedidoAdapter(val context: Context) :
    RecyclerView.Adapter<PedidoAdapter.PedidoViewHolder>() {

    private var listaDeItens: List<ItemPedido> = emptyList()

    var onAumentarClick: (ItemPedido) -> Unit = {}
    var onRemoverClick: (ItemPedido) -> Unit = {}

    fun submitList(novaLista: List<ItemPedido>) {
        listaDeItens = novaLista
        notifyDataSetChanged()
    }

    class PedidoViewHolder(val binding: ItemCardPedidoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(itemPedido: ItemPedido) {
            binding.itemPedidoNome.text = itemPedido.produto.nome
            binding.itemPedidoDescricao.text= itemPedido.produto.descricao
            binding.itemPedidoImg.setImageResource(itemPedido.produto.img)
            binding.itemPedidoQuantidade.text = itemPedido.quantidade.toString()

            val ptBr = Locale("pt", "BR")
            val formatoMoeda = NumberFormat.getCurrencyInstance(ptBr)
            binding.itemPedidoPreco.text = formatoMoeda.format(itemPedido.produto.preco)

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PedidoViewHolder {
        val binding = ItemCardPedidoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PedidoViewHolder(binding)
    }

    override fun getItemCount(): Int = listaDeItens.size

    override fun onBindViewHolder(holder: PedidoViewHolder, position: Int) {
        val item = listaDeItens[position]
        holder.bind(item)

        holder.binding.itemPedidoBtnAdd.setOnClickListener {
            onAumentarClick(item)
        }
        holder.binding.itemPedidoBtnDel.setOnClickListener {
            onRemoverClick(item)
        }
    }
}