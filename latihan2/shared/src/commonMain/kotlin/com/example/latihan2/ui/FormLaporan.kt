package com.example.latihan2.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.fillMaxWidth


@Composable
fun FormLaporan() {
    // Satu pemilik state
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        KolomTeks(
            label = "Judul",
            value = judul,
            onValueChange = { judul = it }
        )
        KolomTeks(
            label = "Lokasi",
            value = lokasi,
            onValueChange = { lokasi = it }
        )
        KolomTeks(
            label = "Deskripsi",
            value = deskripsi,
            onValueChange = { deskripsi = it },
            singleLine = false
        )
        Text("Pratinjau: $judul di $lokasi")

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                judul = ""
                lokasi = ""
                deskripsi = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kosongkan")
        }
    }
}