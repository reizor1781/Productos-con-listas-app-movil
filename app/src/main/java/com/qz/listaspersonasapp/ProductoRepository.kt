package com.qz.listaspersonasapp

import androidx.compose.runtime.mutableStateListOf

object ProductoRepository {
    val productos = mutableStateListOf<Producto>()

    fun agregarProducto(producto: Producto) {
        productos.add(producto)
    }
}