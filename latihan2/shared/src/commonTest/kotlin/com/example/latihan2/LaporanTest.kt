package com.example.latihan2

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import com.example.latihan2.model.label
import com.example.latihan2.model.ringkas
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanTest {

    @Test
    fun testLaporanRingkasDanLabel() {
        // Uji 1
        val laporanBaru = Laporan(7, "Proyektor mati", "GKU 1 R201", null)

        assertEquals("#7 Proyektor mati, GKU 1 R201", laporanBaru.ringkas())
        assertEquals("Menunggu petugas", laporanBaru.status.label())

        // Uji 2
        val laporanDiproses = laporanBaru.copy(status = StatusLaporan.Diproses("Pak Joko"))
        assertEquals("Ditangani Pak Joko", laporanDiproses.status.label())
    }
}