package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanPalsu : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> {
        delay(1000) // Simulasi loading jaringan
        return listOf(
            Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
            Laporan(2, "AC bocor", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
            Laporan(3, "Kursi patah", "Lab 3", null, StatusLaporan.Selesai("Sudah diganti"))
        )
    }

    override suspend fun ambil(id: Int): Laporan {
        delay(500) // Simulasi loading
        return Laporan(
            id = id,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = null,
            status = StatusLaporan.Baru
        )
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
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

    override suspend fun kirim(baru: Laporan): Laporan {
        delay(1000) // Simulasi proses kirim ke server
        // Kembalikan laporan baru tersebut (seolah-olah server mengembalikan data yang sudah disimpan)
        return baru.copy(id = (1..100).random())
    }
}