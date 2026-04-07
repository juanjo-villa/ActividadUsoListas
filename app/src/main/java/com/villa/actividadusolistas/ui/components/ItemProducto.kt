package com.villa.actividadusolistas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.villa.actividadusolistas.data.model.Producto


@Composable
fun ItemProducto(producto: Producto) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Nombre: ${producto.nombre}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Precio: ${producto.precio}"
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tipo: ${producto.tipo}"
            )
        }
    }
}