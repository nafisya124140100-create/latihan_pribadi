package com.example.latihan2.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {

    val judulState = rememberSaveable { mutableStateOf("") }

    Column {
        TextField(
            value = judulState.value,
            onValueChange = { judulState.value = it },
            label = { Text("Judul") }
        )
        Text("${judulState.value.length} dari 40 karakter")
    }
}