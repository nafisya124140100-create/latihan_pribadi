package com.example.latihan2.data

import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { listLama ->
            listLama + Laporan(
                id = listLama.size + 1,
                judul = judul,
                lokasi = lokasi,
                fotoUrl = null,
                status = com.example.latihan2.model.StatusLaporan.Baru
            )
        }
    }
}