package com.example.latihan2.ui

import com.example.latihan2.model.Laporan

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Sukses(val laporan: Laporan) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}