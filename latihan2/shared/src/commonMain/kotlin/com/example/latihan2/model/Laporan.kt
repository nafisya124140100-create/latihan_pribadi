package com.example.latihan2.model
data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)
fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

fun Laporan.adaFoto(): Boolean {
    return fotoUrl?.isNotBlank() ?: false
}