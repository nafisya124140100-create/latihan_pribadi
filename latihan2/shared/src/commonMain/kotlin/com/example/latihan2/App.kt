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
import com.example.latihan2.ui.SapaanPelapor
import androidx.compose.runtime.Composable

@Composable
fun App() {
    TampilanUtama()
}

@Composable
fun TampilanUtama() {
    SapaanPelapor(nama = "Rian")
}
