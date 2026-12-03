package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanPalsu {
    fun pantau(id: Int): Flow<Laporan> = flow {

        val laporanAwal = Laporan(
            id = id,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = null,
            status = StatusLaporan.Baru
        )

        emit(laporanAwal)
        delay(1500)
        emit(laporanAwal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(2000)
        emit(laporanAwal.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }
}
