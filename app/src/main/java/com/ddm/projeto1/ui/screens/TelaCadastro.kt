package com.ddm.projeto1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ddm.projeto1.ui.components.CampoTextoCustomizado
import com.ddm.projeto1.viewmodel.UsuarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastro(
   usuarioViewModel: UsuarioViewModel,
   onVoltarTela: () -> Unit
) {

   // Estados locais
   var nomeDigitado by remember {
       mutableStateOf("")
   }

   var emailDigitado by remember {
       mutableStateOf("")
   }

   var idadeDigitada by remember {
       mutableStateOf("")
   }

   // Validação
   val formularioValido =
       nomeDigitado.isNotBlank() &&
       emailDigitado.isNotBlank() &&
       idadeDigitada.isNotBlank()

   Scaffold(

       topBar = {
           TopAppBar(
               title = {
                   Text("Cadastrar Usuário")
               }
           )
       }

   ) { espacamentoInterno ->

       Column(
           modifier = Modifier
               .fillMaxSize()
               .padding(espacamentoInterno)
               .padding(16.dp),

           verticalArrangement = Arrangement.spacedBy(16.dp)
       ) {

           CampoTextoCustomizado(
               valor = nomeDigitado,
               onValorAlterado = {
                   nomeDigitado = it
               },
               etiqueta = "Nome Completo"
           )

           CampoTextoCustomizado(
               valor = emailDigitado,
               onValorAlterado = {
                   emailDigitado = it
               },
               etiqueta = "E-mail"
           )

           CampoTextoCustomizado(
               valor = idadeDigitada,
               onValorAlterado = {
                   idadeDigitada = it
               },
               etiqueta = "Idade"
           )

           Spacer(
               modifier = Modifier.weight(1f)
           )

           Button(

               onClick = {

                   if (formularioValido) {

                       usuarioViewModel.adicionarUsuario(
                           nomeDigitado,
                           emailDigitado,
                           idadeDigitada
                       )

                       onVoltarTela()
                   }
               },

               modifier = Modifier.fillMaxWidth(),

               enabled = formularioValido

           ) {

               Text("Salvar Usuário")
           }
       }
   }
}
