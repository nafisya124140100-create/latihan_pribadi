package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import kotlinx.coroutines.delay

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}