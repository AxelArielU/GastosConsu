package com.example.gastosconsu.data

data class Gasto(
    val id: Long,
    val monto: Double,
    val categoria: String,
    val descripcion: String,
    val fecha: String
)

val CATEGORIAS = listOf(
    "Alimentación",
    "Transporte",
    "Ocio",
    "Servicios",
    "Otros"
)