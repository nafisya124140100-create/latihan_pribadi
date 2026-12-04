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
import com.example.latihan2.ui.BarisLokasi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.latihan2.ui.FotoLaporan
import com.example.latihan2.ui.ContohModifier
import com.example.latihan2.ui.SapaanPelapor
import com.example.latihan2.ui.KartuLaporan
import com.example.latihan2.ui.DaftarLaporan

@Composable
fun App() {
    // Membuat 200 laporan palsu
    val banyakLaporan = List(200) { i ->
        Laporan(
            id = i,
            judul = "Laporan ke-$i",
            lokasi = "GKU ${i % 3 + 1}",
            fotoUrl = null,
            status = if (i % 2 == 0) StatusLaporan.Baru else StatusLaporan.Diproses("Petugas")
        )
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            DaftarLaporan(
                semua = banyakLaporan,
                onPilih = { laporan -> println("Dipilih: ${laporan.id}") }
            )
        }
    }
}

