package com.example.latihan2.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.latihan2.model.Laporan

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    bukaDetail: (Int) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {

        items(semua) { laporan ->
            KartuLaporan(
                laporan = laporan,
                onKlik = { bukaDetail(laporan.id) }
            )
        }
    }
}