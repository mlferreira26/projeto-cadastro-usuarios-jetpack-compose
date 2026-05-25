package com.ddm.projeto1.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ddm.projeto1.ui.screens.TelaCadastro
import com.ddm.projeto1.ui.screens.TelaInicial
import com.ddm.projeto1.viewmodel.UsuarioViewModel

object Rotas {

   const val TELA_INICIAL = "inicial"

   const val TELA_CADASTRO = "cadastro"
}

@Composable
fun NavegacaoApp() {

   val controleNavegacao =
       rememberNavController()

   val usuarioViewModel: UsuarioViewModel =
       viewModel()

   NavHost(
       navController = controleNavegacao,

       startDestination = Rotas.TELA_INICIAL
   ) {

       composable(Rotas.TELA_INICIAL) {

           TelaInicial(

               usuarioViewModel = usuarioViewModel,

               onNavegarParaCadastro = {

                   controleNavegacao.navigate(
                       Rotas.TELA_CADASTRO
                   )
               }
           )
       }

       composable(Rotas.TELA_CADASTRO) {

           TelaCadastro(

               usuarioViewModel = usuarioViewModel,

               onVoltarTela = {

                   controleNavegacao.popBackStack()
               }
           )
       }
   }
}
