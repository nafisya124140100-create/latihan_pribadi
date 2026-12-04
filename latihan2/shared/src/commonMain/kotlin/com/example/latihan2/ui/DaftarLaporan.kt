package com.example.latihan2.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import com.example.latihan2.ui.KartuLaporan

@Composable
fun DaftarLaporan(semua: List<Laporan>, onPilih: (Laporan) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        semua.forEach { laporan ->
            KartuLaporan(laporan = laporan, onKlik = { onPilih(laporan) })
        }
    }
}