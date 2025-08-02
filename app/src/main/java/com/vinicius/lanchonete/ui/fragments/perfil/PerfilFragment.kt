package com.vinicius.lanchonete.ui.fragments.perfil

import AuthViewModel
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.bumptech.glide.Glide
import com.vinicius.lanchonete.data.model.Usuario
import com.vinicius.lanchonete.databinding.FragmentPerfilBinding
import com.vinicius.lanchonete.ui.activities.LoginActivity
import java.io.File

class PerfilFragment : Fragment() {

    private var _binding: FragmentPerfilBinding? = null
    private val binding get() = _binding!!
    private val authViewModel: AuthViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPerfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        authViewModel.carregarDadosUsuarioLogado()
        authViewModel.usuarioLogado.observe(viewLifecycleOwner) { usuario ->
            if (usuario != null) {
                preencherCamposDaTela(usuario)
            }
        }

        binding.btnSair.setOnClickListener {
            fazerLogout()
        }
    }

    private fun fazerLogout() {
        authViewModel.fazerLogout()
        val intent = Intent(requireActivity(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
    private fun preencherCamposDaTela(usuario: Usuario) {
        binding.textPerfilNome.text = usuario.nome
        binding.textPerfilEndereco.text = usuario.endereco
        binding.textPerfilEndnumero.text = usuario.numEndereco
        binding.textPerfilEndcomplemento.text = usuario.complementoEndereco
        binding.textPerfilTelefone.text = usuario.telefone
        binding.textPerfilEmail.text = usuario.email
        usuario.img?.let { caminhoDaFoto ->
            val arquivoDaFoto = File(caminhoDaFoto)
            if (arquivoDaFoto.exists()) {
                Glide.with(this)
                    .load(arquivoDaFoto)
                    .circleCrop()
                    .into(binding.imagePerfil2)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}