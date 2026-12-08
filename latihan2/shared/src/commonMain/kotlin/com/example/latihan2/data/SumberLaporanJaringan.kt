package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> {
        return api.getSemua().map { it.keLaporan() }
    }

    override suspend fun ambil(id: Int): Laporan {
        return api.getSatu(id).keLaporan()
    }

    override fun pantau(id: Int): Flow<Laporan> =
        flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Laporan): Laporan {
        return api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()
    }
}