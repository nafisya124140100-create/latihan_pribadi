package com.example.latihan2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.ui.LayarDaftar

@Composable
fun App() {
    val contohLaporan = listOf(
        Laporan(1, "Proyektor mati", "GKU 1", null, StatusLaporan.Baru),
        Laporan(2, "AC mati", "GKU 2", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Kursi patah", "labb 3", null, StatusLaporan.Selesai("Diperbaiki"))
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize().safeDrawingPadding(),
            color = MaterialTheme.colorScheme.background
        ) {
            LayarDaftar(semua = contohLaporan)
        }
    }
}

