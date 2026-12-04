package com.example.latihan2

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihan2.ui.*

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()

    MaterialTheme {
        Surface {
            NavHost(navController = nav, startDestination = RuteBeranda) {

                composable<RuteBeranda> {
                    LayarDaftar(
                        bukaForm = { nav.navigate(RuteForm) },
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) }
                    )
                }

                // 2. Rute Form
                composable<RuteForm> {
                    FormLaporanScreen(selesai = { nav.popBackStack() })
                }

                composable<RuteDetail> { entry ->
                    val rute: RuteDetail = entry.toRoute() // Mengambil data dari rute
                    LayarDetail(
                        id = rute.id,
                        kembali = { nav.popBackStack() } // Tombol kembali
                    )
                }

                composable<RuteAsisten> { /* LayarAsisten() */ }
                composable<RuteProfil> { /* LayarProfil() */ }
            }
        }
    }
}