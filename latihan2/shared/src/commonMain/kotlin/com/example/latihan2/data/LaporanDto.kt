package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String
) {
    companion object {
        fun serializer() = kotlinx.serialization.serializer<LaporanDto>()
    }
}

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String,
    val status: String = "Baru"
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses("Pak Joko")
        "Selesai" -> StatusLaporan.Selesai("Sudah diperbaiki")
        else -> StatusLaporan.Baru
    }
)