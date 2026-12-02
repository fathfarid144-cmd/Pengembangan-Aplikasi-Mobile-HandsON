package com.itera.pam.p3.tugas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class ModeArrangement(val label: String) {
    SpacedBy("spacedBy(12.dp)"),
    SpaceBetween("SpaceBetween"),
    Center("Center")
}

@Composable
fun LayarDaftar(mode: ModeArrangement) {
    val arrangement = when (mode) {
        ModeArrangement.SpacedBy -> Arrangement.spacedBy(12.dp)
        ModeArrangement.SpaceBetween -> Arrangement.SpaceBetween
        ModeArrangement.Center -> Arrangement.Center
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(Color(0xFFF5F5F5))
            .padding(8.dp),
        verticalArrangement = arrangement
    ) {
        Text("Item 1 (${mode.label})")
        Text("Item 2")
        Text("Item 3")
    }
}

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f).background(Color(0xFFE3F2FD)).padding(6.dp)
        )
        Text(
            text = waktu,
            modifier = Modifier.weight(1f).background(Color(0xFFFFF9C4)).padding(6.dp)
        )
    }
}

@Composable
fun FotoLaporan() {
    Box(
        modifier = Modifier.size(120.dp, 72.dp).background(Color(0xFF90CAF9)),
        contentAlignment = Alignment.Center
    ) {
        Text("Foto Laporan")
    }
}

@Composable
fun LabelStatus() {
    Text(
        text = "Diproses",
        color = Color.White,
        modifier = Modifier.background(Color(0xFFE65100)).padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Composable
fun BoxFotoDanStatus(tukarUrutan: Boolean) {
    Box(modifier = Modifier.size(120.dp, 72.dp)) {
        if (!tukarUrutan) {
            FotoLaporan()
            LabelStatus()
        } else {
            LabelStatus()
            FotoLaporan()
        }
    }
}

@Composable
fun DemoUrutanPadding() {
    Box(
        modifier = Modifier
            .background(Color(0xFFEEEEEE))
            .padding(16.dp)
            .background(Color(0xFF81D4FA))
            .padding(8.dp)
    ) {
        Text("padding(16.dp) -> background -> padding(8.dp)")
    }
}
