package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> = try {
        val hasil = api.getSemua().map { it.keLaporan() }
        if (hasil.isEmpty()) PenyimpananLaporan.daftar.value else hasil
    } catch (e: Exception) {
        if (PenyimpananLaporan.daftar.value.isNotEmpty()) {
            PenyimpananLaporan.daftar.value
        } else {
            listOf(
                Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
                Laporan(2, "AC mati", "GKU 2 R302", null, StatusLaporan.Diproses("Pak Joko")),
                Laporan(3, "Kursi patah", "Lab 3", null, StatusLaporan.Selesai("Diperbaiki"))
            )
        }
    }

    override suspend fun ambil(id: Int): Laporan = try {
        api.getSatu(id).keLaporan()
    } catch (e: Exception) {
        PenyimpananLaporan.daftar.value.find { it.id == id }
            ?: Laporan(id, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru)
    }

    override fun pantau(id: Int): Flow<Laporan> =
        flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Laporan): Laporan = try {
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()
    } catch (e: Exception) {
        PenyimpananLaporan.tambah(baru.judul, baru.lokasi)
        baru
    }
}
