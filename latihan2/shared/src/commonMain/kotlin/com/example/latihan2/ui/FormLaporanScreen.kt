package com.example.latihan2.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel,
    selesai: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            selesai()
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

        if (state.judul.isNotEmpty() && state.judul.length < 3) {
            Text("Judul minimal 3 huruf", color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = { vm.kirim() },
            enabled = state.bisaKirim
        ) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }

        state.pesan?.let { pesan ->
            if (pesan != "Laporan terkirim") {
                Text(pesan, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
