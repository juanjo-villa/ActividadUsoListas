package com.villa.actividadusolistas.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.villa.actividadusolistas.data.model.Producto
import com.villa.actividadusolistas.data.repository.ProductoRepository

class ProductoViewModel : ViewModel() {

    var listaProductos by mutableStateOf(
        ProductoRepository.listaProductos.toList()
    )
        private set

    fun agregarProducto(producto: Producto) {
        ProductoRepository.listaProductos.add(producto)
        listaProductos = ProductoRepository.listaProductos.toList()
    }
}