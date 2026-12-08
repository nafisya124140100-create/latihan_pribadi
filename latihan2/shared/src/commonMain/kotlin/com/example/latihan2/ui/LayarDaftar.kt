package com.example.latihan2.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihan2.model.Laporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    bukaForm: () -> Unit,
    bukaDetail: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { laporan ->
            Button(onClick = { bukaDetail(laporan.id) }) {
                Text(laporan.judul)
            }
        }
        Button(onClick = bukaForm) {
            Text("Buat Laporan")
        }
    }
}