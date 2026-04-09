package com.qz.listaspersonasapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ProductoViewModel : ViewModel() {
    private val _productos = mutableStateListOf<Producto>()
    val productos: List<Producto> get() = _productos

    fun agregarProducto(producto: Producto) {
        _productos.add(producto)
    }
}