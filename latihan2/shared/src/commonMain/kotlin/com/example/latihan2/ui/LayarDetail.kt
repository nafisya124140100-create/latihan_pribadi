package com.example.latihan2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LayarDetail(
    id: Int,
    kembali: () -> Unit,
    vm: DetailViewModel = viewModel()
) {
    // Memicu pemuatan data saat layar dibuka
    LaunchedEffect(id) {
        vm.muatDetail(id)
    }

    val state by vm.uiState.collectAsState()

    // Tampilan berdasarkan 3 keadaan
    when (val s = state) {
        is DetailUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is DetailUiState.Sukses -> {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Detail Laporan #${s.laporan.id}", style = MaterialTheme.typography.titleLarge)
                Text("Judul: ${s.laporan.judul}")
                Text("Lokasi: ${s.laporan.lokasi}")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = kembali) { Text("Kembali") }
            }
        }
        is DetailUiState.Gagal -> {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
                Button(onClick = kembali) { Text("Kembali") }
            }
        }
    }
}