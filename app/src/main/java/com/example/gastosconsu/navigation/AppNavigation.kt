package com.example.gastosconsu.navigatio

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gastosconsu.ui.GastosViewModel
import com.example.gastosconsu.ui.screens.MainScreen
import com.example.gastosconsu.ui.screens.RegistroScreen
import com.example.gastosconsu.ui.screens.ReportesScreen

object Rutas {
    const val MAIN = "main"
    const val REGISTRO = "registro"
    const val REPORTES = "reportes"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: GastosViewModel = viewModel()

    NavHost(navController = navController, startDestination = Rutas.MAIN) {

        composable(Rutas.MAIN) {
            MainScreen(
                viewModel = viewModel,
                onAgregarClick = { navController.navigate(Rutas.REGISTRO) },
                onReportesClick = { navController.navigate(Rutas.REPORTES) }
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroScreen(
                onGuardar = { monto, categoria, descripcion, fecha ->
                    viewModel.agregarGasto(monto, categoria, descripcion, fecha)
                    navController.popBackStack()
                },
                onCancelar = { navController.popBackStack() }
            )
        }

        composable(Rutas.REPORTES) {
            ReportesScreen(
                viewModel = viewModel,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}