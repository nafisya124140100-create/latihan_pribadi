package com.example.latihan2.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.latihan2.model.Laporan
import com.example.latihan2.model.StatusLaporan

@Composable
fun LabelStatus(status: StatusLaporan) {
    val (teks, warna) = when (status) {
        StatusLaporan.Baru -> "Baru" to Color(0xFFFFE082)
        is StatusLaporan.Diproses -> "Diproses" to Color(0xFFFFCC80)
        is StatusLaporan.Selesai -> "Selesai" to Color(0xFFA5D6A7)
        is StatusLaporan.Ditolak -> "Ditolak" to Color(0xFFEF9A9A)
    }

    Text(
        text = teks,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(Color(0xFFEEEEEE)),
        contentAlignment = Alignment.TopEnd
    ) {
        Text(
            "Belum ada foto",
            color = Color.Gray,
            modifier = Modifier.align(Alignment.Center)
        )

        LabelStatus(laporan.status)
    }
}