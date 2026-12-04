package com.example.latihan2.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi() {
    Row(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { /* aksi */ }) {
            Text("Kirim")
        }
        OutlinedButton(
            onClick = { /* aksi */ },
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text("Simpan")
        }
        TextButton(
            onClick = { /* aksi */ },
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text("Batal")
        }
    }
}