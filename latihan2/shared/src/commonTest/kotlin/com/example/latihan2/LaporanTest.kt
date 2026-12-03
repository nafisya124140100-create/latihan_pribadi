package com.example.latihan2

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.model.label
import com.example.latihan2.model.ringkas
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
}