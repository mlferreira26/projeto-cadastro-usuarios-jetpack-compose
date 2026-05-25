package com.ddm.projeto1.viewmodel

import androidx.lifecycle.ViewModel
import com.ddm.projeto1.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
* Responsável por gerenciar a lista de usuários.
*/
class UsuarioViewModel : ViewModel() {

   // Lista observável privada
   private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())

   // Lista pública somente leitura
   val usuarios: StateFlow<List<Usuario>> = _usuarios.asStateFlow()

   /**
    * Adiciona um novo usuário.
    */
   fun adicionarUsuario(
       nome: String,
       email: String,
       idadeTexto: String
   ) {

       // Converte idade
       val idadeInteiro = idadeTexto.toIntOrNull() ?: 0

       // Cria usuário
       val novoUsuario = Usuario(
           id = _usuarios.value.size + 1,
           nome = nome,
           email = email,
           idade = idadeInteiro
       )

       // Atualiza lista
       _usuarios.value = _usuarios.value + novoUsuario
   }
}
