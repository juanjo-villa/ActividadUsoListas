package com.villa.actividadusolistas.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import com.villa.actividadusolistas.ui.components.ItemProducto
import com.villa.actividadusolistas.viewmodel.ProductoViewModel

class ListaActivity : ComponentActivity() {

    private val viewModel = ProductoViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaLista(viewModel)
        }
    }
}

@Composable
fun PantallaLista(viewModel: ProductoViewModel) {

    LazyColumn(modifier = Modifier.padding(16.dp)) {

        items(viewModel.listaProductos) { producto ->
            ItemProducto(producto)
        }
    }
}