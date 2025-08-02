package com.vinicius.lanchonete.ui.fragments.pedido
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.vinicius.lanchonete.PedidoViewModel
import com.vinicius.lanchonete.R
import com.vinicius.lanchonete.databinding.FragmentPedidoBinding

class PedidoFragment : Fragment() {

    private var _binding : FragmentPedidoBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PedidoViewModel by activityViewModels()
    private lateinit var pedidoAdapter: PedidoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPedidoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        configurarListaResumo()

        viewModel.itensDoPedido.observe(viewLifecycleOwner) { pedidoAtual ->
            pedidoAdapter.submitList(pedidoAtual)
        }

        binding.btnFinalizarPedido.setOnClickListener {
            findNavController().navigate(R.id.action_menu_pedido_to_menu_resumo)
        }

    }

    private fun configurarListaResumo() {
        pedidoAdapter = PedidoAdapter(requireContext())

        pedidoAdapter.onAumentarClick = { itemPedido ->
            viewModel.adicionarItem(itemPedido.produto)
        }
        pedidoAdapter.onRemoverClick = { itemPedido ->
            viewModel.removerItem(itemPedido.produto)
        }

        binding.rvPedido.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPedido.adapter = pedidoAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}