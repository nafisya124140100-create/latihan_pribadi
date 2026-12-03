package com.example.latihan2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.latihan2.data.ambilLaporan
import com.example.latihan2.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlin.system.measureTimeMillis

@Composable
fun App() {
    LaunchedEffect(Unit) {

        val waktuBersamaan = measureTimeMillis {
            val laporan = async { ambilLaporan(7) }
            val riwayat = async { ambilRiwayat(7) }
            laporan.await()
            riwayat.await()
        }

        val waktuBerurutan = measureTimeMillis {
            ambilLaporan(7)
            ambilRiwayat(7)// 1800 ms: karena .await() bikin program nunggu tugas pertama selesai dulu, baru lanjut ke sini. Jadi berurutan, bukan barengan.
        }
        // Kalau async { }.await() ditulis 1 baris: println(async { ambilLaporan(7) }.await().judul)
        // Waktunya juga bakal balik 1800 ms karena langsung ditunggu di tempat.
        println("HASIL UJI COROUTINES")
        println("Bersamaan: $waktuBersamaan ms")
        println("Berurutan: $waktuBerurutan ms")
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Cek logcat untuk melihat hasil Coroutines!")
    }
}