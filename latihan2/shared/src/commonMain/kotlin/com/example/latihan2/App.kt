package com.example.latihan2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.latihan2.data.PenyimpananLaporan
import com.example.latihan2.ui.FormLaporanScreen
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan2.ui.DaftarLaporan
import androidx.compose.material3.Text

@Composable
fun App() {
    MaterialTheme {
        Surface {

            var diForm by remember { mutableStateOf(false) }

            val daftar by PenyimpananLaporan.daftar.collectAsState()

            Column(modifier = Modifier.padding(16.dp)) {
                Button(onClick = { diForm = !diForm }) {
                    Text (if (diForm) "Lihat Daftar Laporan" else "Buat Laporan")
                }
                if (diForm) {
                    FormLaporanScreen()
                } else {
                    DaftarLaporan(semua = daftar) { laporan ->
                        println("Diklik: ${laporan.judul}")
                    }
                }
            }
        }
    }
}