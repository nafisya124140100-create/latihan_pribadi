package com.example.latihan2.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {

    val bisaKirim: Boolean
        get() = !sedangMengirim &&
                judul.length >= 3 &&
                judul.isNotBlank() &&
                lokasi.isNotBlank()
}