package com.example.latihan2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.latihan2.data.LaporanApi
import com.example.latihan2.data.pesanUntuk
import com.example.latihan2.data.keLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val api: LaporanApi) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun muatDetail(id: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val laporanDto = api.getSatu(id)
                _uiState.value = DetailUiState.Sukses(laporanDto.keLaporan())
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}