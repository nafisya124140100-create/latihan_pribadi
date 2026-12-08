package com.example.latihan2.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        Spacer(modifier = Modifier.height(12.dp))

        semua.forEach { laporan ->
            Button(
                onClick = { bukaDetail(laporan.id) },
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Text(laporan.judul)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = bukaForm) {
            Text("Buat Laporan")
        }
    }
}