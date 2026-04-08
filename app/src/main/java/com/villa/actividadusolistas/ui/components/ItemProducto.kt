package com.villa.actividadusolistas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.villa.actividadusolistas.data.model.Producto
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.villa.actividadusolistas.R



@Composable
fun ItemProducto(producto: Producto) {

    val imagen = when (producto.tipo.lowercase()) {
        "tecnologia" -> R.drawable.tecnologia
        "ropa" -> R.drawable.ropa
        "alimentos" -> R.drawable.alimentos
        else -> R.drawable.hogar
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = imagen),
                contentDescription = "Imagen producto",
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {

                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )

                Text("💲 ${producto.precio}")
                Text("📦 ${producto.tipo}")
            }
        }
    }
}