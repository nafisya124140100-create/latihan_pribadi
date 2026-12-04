package com.example.latihan2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.latihan2.data.ambilLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun muatDetail(id: Int) {
        _uiState.value = DetailUiState.Loading
        viewModelScope.launch {
            try {
                // Mengambil dari fungsi yang sudah Anda buat di data/SumberLaporanPalsu.kt
                val laporan = ambilLaporan(id) 
                _uiState.value = DetailUiState.Sukses(laporan)
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Gagal("Gagal memuat: ${e.message}")
            }
        }
    }
}