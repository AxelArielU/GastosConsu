package com.example.gastosconsu.ui

import androidx.lifecycle.ViewModel
import com.example.gastosconsu.data.Gasto
import com.example.gastosconsu.data.GastoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GastosViewModel : ViewModel() {

    private val _gastos = MutableStateFlow<List<Gasto>>(emptyList())
    val gastos: StateFlow<List<Gasto>> = _gastos

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total

    init {
        refrescar()
    }

    fun agregarGasto(monto: Double, categoria: String, descripcion: String, fecha: String) {
        GastoRepository.agregar(monto, categoria, descripcion, fecha)
        refrescar()
    }

    fun refrescar() {
        _gastos.value = GastoRepository.obtenerTodos()
        _total.value = GastoRepository.total()
    }

    fun totalPorCategoria(): Map<String, Double> = GastoRepository.totalPorCategoria()
}