package com.example.latihan2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.latihan2.data.pantauStatus
import com.example.latihan2.model.label
import kotlinx.coroutines.flow.collect
import kotlin.system.measureTimeMillis

@Composable
fun App() {
    LaunchedEffect(Unit) {
        val aliran = pantauStatus(7)

        println("Sebelum collect")
        val waktuPertama = measureTimeMillis {
            aliran.collect { status ->
                println(status.label())
            }
        }
        println("Sesudah collect")
        println("Lama collect pertama: $waktuPertama ms")

        // Collect kedua
        println("Sebelum collect kedua")
        val waktuKedua = measureTimeMillis {
            aliran.collect { status ->
                println(status.label())
            }
        }
        println("Sesudah collect kedua")
        println("Lama collect kedua: $waktuKedua ms")
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Cek logcat!")
    }
}