package com.ddm.projeto1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.ddm.projeto1.navigation.NavegacaoApp

class MainActivity : ComponentActivity() {

   override fun onCreate(savedInstanceState: Bundle?) {

       super.onCreate(savedInstanceState)

       setContent {

           MaterialTheme {

               Surface(
                   color = MaterialTheme.colorScheme.background
               ) {

                   NavegacaoApp()
               }
           }
       }
   }
}
