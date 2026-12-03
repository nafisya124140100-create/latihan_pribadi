package com.example.latihan2

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.model.label
import com.example.latihan2.model.ringkas
import com.example.latihan2.model.adaFoto
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanTest {

    @Test
    fun testStatusDitolak() {
        val laporanDitolak = Laporan(
            id = 8,
            judul = "AC Rusak",
            lokasi = "GKU 2",
            fotoUrl = null,
            status = StatusLaporan.Ditolak("Bukan wewenang sarana")
        )

        assertEquals("Ditolak: Bukan wewenang sarana", laporanDitolak.status.label())
    }

    @Test
    fun testAdaFoto() {
        val laporanTanpaFoto = Laporan(1, "AC Rusak", "GKU 2", null)
        assertEquals(false, laporanTanpaFoto.adaFoto())

        val laporanAdaFoto = Laporan(2, "Proyektor Mati", "GKU 1", "foto_proyektor.jpg")
        assertEquals(true, laporanAdaFoto.adaFoto())

        val laporanFotoKosong = Laporan(3, "Lampu Mati", "GKU 3", "   ")
        assertEquals(false, laporanFotoKosong.adaFoto())
}
}