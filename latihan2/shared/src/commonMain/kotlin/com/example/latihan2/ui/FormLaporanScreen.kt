package com.example.latihan2.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel(),
    selesai: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            selesai()
            vm.resetPesan()
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = { vm.ubahJudul(it) }
        )
        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = { vm.ubahLokasi(it) }
        )
        //pesan galat ,judul minimal tiga huruf
        if (state.judul.isNotEmpty() && state.judul.length < 3) {
            Text("Judul minimal 3 huruf", color = androidx.compose.ui.graphics.Color.Red)
        }
        Button(
            onClick = { vm.kirim() },
            enabled = state.bisaKirim
        ) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }

        state.pesan?.let {
            Text(it)
        }
    }
}