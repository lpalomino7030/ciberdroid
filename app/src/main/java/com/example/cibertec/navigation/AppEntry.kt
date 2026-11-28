package com.example.cibertec.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun AppEntry (){
    var isLoggin by remember { mutableStateOf(false) }
    var loggedUser by remember { mutableStateOf("")}

    if (isLoggin){
        print("bienvenido")
    } else
    {
        print("debe logearse")
    }




}