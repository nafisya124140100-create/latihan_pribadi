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

    val contohLaporan = listOf(
        Laporan(1, "Proyektor mati", "GKU 1", null, StatusLaporan.Baru),
        Laporan(2, "AC mati", "GKU 2", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Kursi patah", "labb 3", null, StatusLaporan.Selesai("Diperbaiki")) ,
        Laporan(4, "AC bocor", "GKU 4", null, StatusLaporan.Selesai("Sudah diperbaiki")) // Harus disembunyikan
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize().safeDrawingPadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center, // Bikin turun ke tengah layar
                horizontalAlignment = Alignment.CenterHorizontally // Bikin rata tengah
            ) {
                //LayarDaftar(semua = contohLaporan)
                //SapaanPelapor(nama = "Budi")
                //BarisLokasi(lokasi = "Gedung Kuliah Umum 1 ", waktu = "08.10")
                //FotoLaporan(laporan = contohLaporan[2])
                //KartuLaporan(laporan = contohLaporan[2])
                DaftarLaporan(semua = contohLaporan) { laporan ->
                    println("Laporan dipilih: ${laporan.judul}")
                }
                }
            }
        }
    }

