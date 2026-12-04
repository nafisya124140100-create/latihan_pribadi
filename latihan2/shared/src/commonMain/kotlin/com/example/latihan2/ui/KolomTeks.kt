package com.example.latihan2.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    pesanGalat: String? = null,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = pesanGalat != null,
        supportingText = {
            pesanGalat?.let { Text(it) }
        },
        singleLine = singleLine,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
    )
}