package com.qz.listaspersonasapp

import java.io.Serializable

data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: String,
    val imagenResId: Int
) : Serializable