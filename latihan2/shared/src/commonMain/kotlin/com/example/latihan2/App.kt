package com.example.latihan2

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihan2.data.LaporanApi
import com.example.latihan2.data.SumberLaporanJaringan
import com.example.latihan2.ui.*

@Composable
fun App() {
    LaporKampusApp()
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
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
                    Column {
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
                                selected = backStackEntry?.destination.isRoute("RuteForm"),
                                onClick = { nav.pindahTab(RuteForm) },
                                icon = { Text("F") },
                                label = { Text("Form") }
                            )
                            NavigationBarItem(
                                selected = backStackEntry?.destination.isRoute("RuteProfil"),
                                onClick = { nav.pindahTab(RuteProfil) },
                                icon = { Text("P") },
                                label = { Text("Profil") }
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
                    val vm: DaftarViewModel = viewModel {
                        DaftarViewModel(SumberLaporanJaringan(LaporanApi()))
                    }
                    DaftarScreen(
                        vm = vm,
                        bukaForm = { nav.navigate(RuteForm) },
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) }
                    )
                }

                composable<RuteForm> {
                    val vmForm: FormLaporanViewModel = viewModel {
                        FormLaporanViewModel(SumberLaporanJaringan(LaporanApi()))
                    }
                    FormLaporanScreen(
                        vm = vmForm,
                        selesai = {
                            if (nav.previousBackStackEntry != null) {
                                nav.popBackStack()
                            } else {
                                nav.pindahTab(RuteBeranda)
                            }
                        }
                    )
                }

                composable<RuteDetail> { entry ->
                    val rute: RuteDetail = entry.toRoute()
                    val vmDetail: DetailViewModel = viewModel {
                        DetailViewModel(LaporanApi())
                    }
                    LayarDetail(
                        id = rute.id,
                        vm = vmDetail,
                        kembali = {
                            kembaliCount++
                            nav.popBackStack()
                        }
                    )
                }

                composable<RuteProfil> {
                    TabPlaceholder("Profil Pelapor")
                }
            }
        }
    }
}

@Composable
private fun TabPlaceholder(nama: String) {
    Box(
        modifier = Modifier.padding(24.dp)
    ) {
        Text("Halaman $nama")
    }
}

private fun NavDestination?.isTabRoute(): Boolean =
    isRoute("RuteBeranda") || isRoute("RuteForm") || isRoute("RuteProfil")

private fun NavDestination?.isRoute(routeName: String): Boolean =
    this?.route?.substringBefore('/')?.substringAfterLast('.') == routeName
