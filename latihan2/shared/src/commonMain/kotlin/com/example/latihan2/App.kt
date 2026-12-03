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
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

@Composable
fun App() {
    var hasilTeks by remember { mutableStateOf("Memuat data...") }

    LaunchedEffect(Unit) {
        var textSementara = ""

        pantauStatus(7)
            .map { it.label() } // ERROR: Mengubah StatusLaporan menjadi String
            .filter { it is StatusLaporan.Baru } // ERROR: 'it' sekarang String, bukan StatusLaporan
            .collect { statusTeks ->
                textSementara += "Lolos filter: $statusTeks\n"
                hasilTeks = textSementara
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Uji Tukar Filter & Map:")
        Text(text = hasilTeks)
    }
}