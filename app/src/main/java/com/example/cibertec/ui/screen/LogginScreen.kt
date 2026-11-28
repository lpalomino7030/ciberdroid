package com.example.cibertec.ui.screen

import android.app.AlertDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LogginScreen(){
    var usuario by remember { mutableStateOf("") }
    var pwd by remember { mutableStateOf("") }

    var modal by remember { mutableStateOf(false) }

    val usuarioCorrecto = "luis"
    val passwordCorrecto = "1234"

    Column(modifier = Modifier.fillMaxSize()
        .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {


        Column(modifier = Modifier.fillMaxWidth()
            .widthIn(max = 400.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
            ) {

            Text(text = "loggin", fontSize = 28.sp, modifier = Modifier.semantics{
                contentDescription = "tituloLoggin"
            })

            OutlinedTextField(value = usuario, onValueChange = { usuario = it }, label = { Text("Usuario") }, modifier = Modifier.fillMaxWidth().semantics{
                contentDescription = "inputUsuario"
            }  )

            OutlinedTextField(value = pwd, onValueChange = { pwd = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth().semantics{
                contentDescription = "inputPassword"
            }  )


            Button(
                onClick = {
                    if (usuario == usuarioCorrecto && pwd == passwordCorrecto){
                        print("contraseña correcta")
                    } else{
                        modal = true
                    }
                },
                modifier = Modifier.fillMaxWidth().semantics{
                    contentDescription = "buttonIngresar"
                }
            ) {
                Text("Inciar Sesion")
            }
        }

        if (modal) {
            AlertDialog( onDismissRequest = { modal = false },
                title = { Text("Error de acceso", modifier = Modifier.semantics{
                    contentDescription = "textoAlerta"
                }) },
                text = { Text("Usuario o contraseña incorrectos" , modifier = Modifier.semantics{
                    contentDescription = "mensajeError"
                }) },
                confirmButton = { TextButton(onClick = { modal = false }) { Text("Aceptar",  modifier = Modifier.semantics{
                    contentDescription = "botonConfirmar"
                }) } } )
        }
    }


}