package com.example.latihan2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan2.data.pantauStatus
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import com.example.latihan2.data.SumberLaporanPalsu

@Composable
fun App() {
    var hasilTeks by remember { mutableStateOf("Memuat data...") }

    LaunchedEffect(Unit) {
        var textSementara = ""
        val sumberPalsu = SumberLaporanPalsu()
        sumberPalsu.pantau(7).collect { laporan ->
            println("Status berubah: ${laporan.status.label()}")
        }

        pantauStatus(7)
            .filter { it is StatusLaporan.Diproses }
            .map { (it as StatusLaporan.Diproses).petugas }
            .collect { petugas ->
                textSementara += "Ditangani oleh: $petugas\n"
                hasilTeks = textSementara
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Uji Tukar Filter & Map:")
        Text(text = hasilTeks)
    }
}
