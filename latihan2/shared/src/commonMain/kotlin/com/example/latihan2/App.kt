package com.example.latihan2

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.activity.compose.BackHandler
import androidx.navigation.NavDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihan2.data.PenyimpananLaporan
import com.example.latihan2.ui.*

@Composable
fun App() {
    LaporKampusApp()
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    val backStackEntry by nav.currentBackStackEntryAsState()
    var kembaliCount by remember { mutableIntStateOf(0) }

    MaterialTheme {
        BackHandler(enabled = nav.previousBackStackEntry != null) {
            kembaliCount++
            nav.popBackStack()
        }

        Scaffold(
            bottomBar = {
                if (backStackEntry?.destination.isTabRoute()) {
                    androidx.compose.foundation.layout.Column {
                        Text(
                            text = "Jumlah Kembali: $kembaliCount",
                            modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                        )
                        NavigationBar {
                            NavigationBarItem(
                                selected = backStackEntry?.destination.isRoute("RuteBeranda"),
                                onClick = { nav.pindahTab(RuteBeranda) },
                                icon = { Text("H") },
                                label = { Text("Beranda") }
                            )
                            NavigationBarItem(
                                selected = backStackEntry?.destination.isRoute("RuteAsisten"),
                                onClick = { nav.pindahTab(RuteAsisten) },
                                icon = { Text("L") },
                                label = { Text("Laporkan") }
                            )
                            NavigationBarItem(
                                selected = backStackEntry?.destination.isRoute("RuteProfil"),
                                onClick = { nav.pindahTab(RuteProfil) },
                                icon = { Text("B") },
                                label = { Text("Panduan") }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<RuteBeranda> {
                    LayarDaftar(
                        semua = daftar,
                        bukaForm = { nav.navigate(RuteForm) },
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) }
                    )
                }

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

                composable<RuteAsisten> {
                    FormLaporanScreen(
                        selesai = { nav.pindahTab(RuteBeranda) }
                    )
                }
                composable<RuteProfil> {
                    TabPlaceholder("Panduan Pelaporan Kerusakan")
                }
            }
        }
    }
}

@Composable
private fun TabPlaceholder(nama: String) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.padding(24.dp)
    ) {
        Text("Halaman $nama")
    }
}

private fun NavDestination?.isTabRoute(): Boolean =
    isRoute("RuteBeranda") || isRoute("RuteAsisten") || isRoute("RuteProfil")

private fun NavDestination?.isRoute(routeName: String): Boolean =
    this?.route?.substringBefore('/')?.substringAfterLast('.') == routeName