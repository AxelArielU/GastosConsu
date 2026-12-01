package com.example.gastosconsu.data

object GastoRepository {
    private val gastos = mutableListOf<Gasto>()
    private var nextId = 1L

    fun agregar(monto: Double, categoria: String, descripcion: String, fecha: String) {
        gastos.add(Gasto(nextId++, monto, categoria, descripcion, fecha))
    }

    fun obtenerTodos(): List<Gasto> = gastos.toList()

    fun total(): Double = gastos.sumOf { it.monto }

    fun totalPorCategoria(): Map<String, Double> =
        gastos.groupBy { it.categoria }
            .mapValues { entry -> entry.value.sumOf { it.monto } }
}
