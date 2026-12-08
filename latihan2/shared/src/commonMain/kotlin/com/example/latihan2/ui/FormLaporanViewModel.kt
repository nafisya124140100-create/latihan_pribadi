package com.example.latihan2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.latihan2.data.Sumber
import com.example.latihan2.data.pesanUntuk
import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {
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
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            try {
                val laporanBaru = Laporan(
                    id = 0,
                    judul = _uiState.value.judul,
                    lokasi = _uiState.value.lokasi,
                    fotoUrl = null,
                    status = StatusLaporan.Baru
                )

                sumber.kirim(laporanBaru)
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: Exception) {
                _uiState.update { it.copy(sedangMengirim = false, pesan = pesanUntuk(e)) }
            }
        }
    }
}
