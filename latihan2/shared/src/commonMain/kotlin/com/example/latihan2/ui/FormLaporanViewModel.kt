package com.example.latihan2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update
import com.example.latihan2.data.PenyimpananLaporan
class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks) }
    }

    fun resetPesan() {
        _uiState.update { it.copy(pesan = null) }
    }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }

            delay(800)

            PenyimpananLaporan.tambah(
                _uiState.value.judul,
                _uiState.value.lokasi
            )

            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
