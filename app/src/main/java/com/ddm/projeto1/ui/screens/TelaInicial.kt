package com.ddm.projeto1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ddm.projeto1.viewmodel.UsuarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaInicial(
   usuarioViewModel: UsuarioViewModel,
   onNavegarParaCadastro: () -> Unit
) {

   val listaUsuarios by usuarioViewModel
       .usuarios
       .collectAsState()

   Scaffold(

       topBar = {
           TopAppBar(
               title = {
                   Text("Lista de Usuários")
               }
           )
       },

       floatingActionButton = {
           FloatingActionButton(
               onClick = onNavegarParaCadastro
           ) {
               Icon(
                   Icons.Default.Add,
                   contentDescription = "Adicionar Usuário"
               )
           }
       }

   ) { espacamentoInterno ->

       if (listaUsuarios.isEmpty()) {

           Box(
               modifier = Modifier
                   .fillMaxSize()
                   .padding(espacamentoInterno),

               contentAlignment = Alignment.Center
           ) {

               Text(
                   text = "Nenhum usuário cadastrado ainda."
               )
           }

       } else {

           LazyColumn(
               modifier = Modifier
                   .fillMaxSize()
                   .padding(espacamentoInterno)
                   .padding(16.dp),

               verticalArrangement = Arrangement.spacedBy(8.dp)
           ) {

               items(listaUsuarios) { usuario ->

                   Card(
                       modifier = Modifier.fillMaxWidth()
                   ) {

                       Column(
                           modifier = Modifier.padding(16.dp)
                       ) {

                           Text(
                               text = "Nome: ${usuario.nome}"
                           )

                           Text(
                               text = "Email: ${usuario.email}"
                           )

                           Text(
                               text = "Idade: ${usuario.idade} anos"
                           )
                       }
                   }
               }
           }
       }
   }
}
