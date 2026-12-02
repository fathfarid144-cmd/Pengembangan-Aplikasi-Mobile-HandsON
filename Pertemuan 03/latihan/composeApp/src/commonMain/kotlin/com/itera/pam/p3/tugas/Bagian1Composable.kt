package com.itera.pam.p3.tugas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama! Siap melaporkan kondisi kampus?",
        color = Color(0xFF1565C0),
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

@Composable
fun TombolAksi(
    onKirim: () -> Unit,
    onBatal: () -> Unit,
    onInfo: () -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKirim) {
            Text("Kirim")
        }
        OutlinedButton(onClick = onBatal) {
            Text("Batal")
        }
        TextButton(onClick = onInfo) {
            Text("Info")
        }
    }
}

@Composable
fun IkonAgendaUkm() {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Notifications, contentDescription = "Notifikasi pengingat agenda UKM")
            Text("Notifikasi pengingat agenda UKM")
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.DateRange, contentDescription = "Tanggal pelaksanaan kegiatan UKM")
            Text("Tanggal pelaksanaan kegiatan UKM")
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Place, contentDescription = "Lokasi kegiatan UKM")
            Text("Lokasi kegiatan UKM")
        }
    }
}
