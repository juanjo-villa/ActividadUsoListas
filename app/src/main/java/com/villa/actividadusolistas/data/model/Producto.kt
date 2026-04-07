package com.villa.actividadusolistas.data.model
import java.io.Serializable

data class Producto(
    val nombre: String,
    val precio: String,
    val tipo: String
) : Serializable