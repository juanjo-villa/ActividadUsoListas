package com.villa.actividadusolistas.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.villa.actividadusolistas.data.model.Producto
import com.villa.actividadusolistas.viewmodel.ProductoViewModel

class RegistroActivity : ComponentActivity() {

    private val viewModel = ProductoViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaRegistro(viewModel)
        }
    }
}

@Composable
fun PantallaRegistro(viewModel: ProductoViewModel) {

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") }
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") }
        )

        OutlinedTextField(
            value = tipo,
            onValueChange = { tipo = it },
            label = { Text("Tipo") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {

            viewModel.agregarProducto(
                Producto(nombre, precio, tipo)
            )

            nombre = ""
            precio = ""
            tipo = ""

        }) {
            Text("Registrar")
        }
    }
}