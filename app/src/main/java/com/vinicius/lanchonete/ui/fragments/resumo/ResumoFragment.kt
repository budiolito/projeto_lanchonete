package com.vinicius.lanchonete.ui.fragments.resumo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.vinicius.lanchonete.PedidoViewModel
import com.vinicius.lanchonete.R
import com.vinicius.lanchonete.data.model.Config
import com.vinicius.lanchonete.databinding.FragmentResumoBinding
import java.text.NumberFormat
import java.util.Locale

class ResumoFragment : Fragment() {

    private var _binding : FragmentResumoBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PedidoViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResumoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Config().ConfigResumo(requireContext(), binding.spinner)

        // Observe o valor total
        viewModel.valorTotal.observe(viewLifecycleOwner) { total ->
            val ptBR = Locale("pt", "BR")
            val formatoMoeda = NumberFormat.getCurrencyInstance(ptBR)
            binding.textViewRcebeTotal.text = formatoMoeda.format(total)
        }

        // Lide com o clique de confirmação aqui no Fragment
        binding.btnConfirmaPedido.setOnClickListener {
            mostrarDialogoConfirmacao()
        }

        binding.btnVoltarCardapio.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun mostrarDialogoConfirmacao() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Confirmar pedido?")
            .setMessage("Ao confirmar o pedido, o pagamento será realizado instantaneamente e não será possível alterar posteriormente")
            .setNegativeButton("Revisar pedido") { dialog, _ ->
                findNavController().popBackStack()
            }
            .setPositiveButton("Confirmar") { dialog, _ ->
                Toast.makeText(requireContext(), "Pedido confirmado com sucesso!", Toast.LENGTH_SHORT).show()
                viewModel.limparLista()
                findNavController().navigate(R.id.action_resumoFragment_to_cardapioFragment)
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}