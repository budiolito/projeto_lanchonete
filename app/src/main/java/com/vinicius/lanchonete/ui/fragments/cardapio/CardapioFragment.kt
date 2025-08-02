package com.vinicius.lanchonete.ui.fragments.cardapio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vinicius.lanchonete.PedidoViewModel
import com.vinicius.lanchonete.data.model.Produto
import com.vinicius.lanchonete.databinding.FragmentCardapioBinding
import com.vinicius.lanchonete.util.ProdutoMock

class CardapioFragment : Fragment() {

    private var _binding: FragmentCardapioBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PedidoViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCardapioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvLanches.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvBebidas.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val listaLanches = ProdutoMock().listaLanches
        configurarListaProdutos(binding.rvLanches, listaLanches)

        val listaBebidas =  ProdutoMock().listaBebidas
        configurarListaProdutos(binding.rvBebidas, listaBebidas)
    }

    fun configurarListaProdutos(recyclerView: RecyclerView, produtos: ArrayList<Produto>) {
        val adapter = ProdutoAdapter(requireContext(), produtos)
        adapter.onAdd =
            { produto -> viewModel.adicionarItem(produto) }
        recyclerView.adapter = adapter

        viewModel.itensDoPedido.observe(viewLifecycleOwner) { pedidoAtual ->
            adapter.atualizarQuantidade(pedidoAtual)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}