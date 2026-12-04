package com.example.latihan2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.ui.DaftarLaporan
import com.example.latihan2.ui.FormLaporan

@Composable
fun App() {
    val contohLaporan = listOf(
        Laporan(1, "Proyektor mati", "GKU 1", null, StatusLaporan.Baru),
        Laporan(2, "AC mati", "GKU 2", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Kursi patah", "labtek 3", null, StatusLaporan.Selesai("Diperbaiki")),
        Laporan(4, "AC bocor", "labtek 1", null, StatusLaporan.Selesai("Sudah diperbaiki"))
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize().safeDrawingPadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                FormLaporan()

                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 16.dp))

                DaftarLaporan(semua = contohLaporan) { laporan ->
                    println("Laporan dipilih: ${laporan.judul}")
                }
            }
        }
    }
}