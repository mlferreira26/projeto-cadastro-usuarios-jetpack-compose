package com.ddm.projeto1.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
* Campo de texto reutilizável.
*/
@Composable
fun CampoTextoCustomizado(
   valor: String,
   onValorAlterado: (String) -> Unit,
   etiqueta: String,
   modifier: Modifier = Modifier
) {

   OutlinedTextField(
       value = valor,

       onValueChange = onValorAlterado,

       label = {
           Text(etiqueta)
       },

       modifier = modifier.fillMaxWidth()
   )
}
