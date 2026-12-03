package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.contohLaporanKampus
import com.itera.pam.p3.model.ringkas

private enum class FilterLaporan(val label: String) {
    BelumSelesai("Belum Selesai"),
    Semua("Semua"),
    Selesai("Selesai")
}

@Composable
fun LayarUtamaScreen(
    onBukaLab: () -> Unit = {}
) {
    var daftar by remember { mutableStateOf(contohLaporanKampus) }
    var filterAktif by remember { mutableStateOf(FilterLaporan.BelumSelesai) }
    var modeRingkas by remember { mutableStateOf(false) }
    var laporanTerpilih by remember { mutableStateOf<Laporan?>(null) }
    var tampilkanDialogTambah by remember { mutableStateOf(false) }

    val daftarTampil = remember(daftar, filterAktif) {
        val tersaring = when (filterAktif) {
            FilterLaporan.BelumSelesai -> daftar.filter { it.status !is StatusLaporan.Selesai }
            FilterLaporan.Semua -> daftar
            FilterLaporan.Selesai -> daftar.filter { it.status is StatusLaporan.Selesai }
        }
        tersaring.sortedByDescending { it.id }
    }

    val jumlahAktif = remember(daftar) {
        daftar.count { it.status !is StatusLaporan.Selesai && it.status !is StatusLaporan.Ditolak }
    }

    Scaffold(
        containerColor = LaporKampusColors.WarmBg,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { tampilkanDialogTambah = true },
                containerColor = LaporKampusColors.Maroon,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                SapaanPelapor(nama = "Muhammad Fatahillah Farid")
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = LaporKampusColors.CreamSurface,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$jumlahAktif laporan aktif • ${daftarTampil.size} tampil",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = LaporKampusColors.Maroon,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    TextButton(onClick = onBukaLab) {
                        Text("Lab Eksperimen >")
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterLaporan.entries.forEach { f ->
                        FilterChip(
                            selected = filterAktif == f,
                            onClick = { filterAktif = f },
                            label = { Text(f.label) }
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    FilterChip(
                        selected = modeRingkas,
                        onClick = { modeRingkas = !modeRingkas },
                        label = { Text("Ringkas") }
                    )
                }
            }

            DaftarLaporan(
                semua = daftarTampil,
                ringkas = modeRingkas,
                onPilih = { laporanTerpilih = it }
            )
        }
    }

    laporanTerpilih?.let { item ->
        AlertDialog(
            onDismissRequest = { laporanTerpilih = null },
            title = { Text(item.judul, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    LabelStatus(item.status)
                    Text("Lokasi: ${item.lokasi}")
                    Text("Waktu: ${item.waktu}")
                    Text("Kategori: ${item.kategori}")
                    Text(item.ringkas(), style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.TextMuted)
                }
            },
            confirmButton = {
                Button(onClick = { laporanTerpilih = null }) {
                    Text("Tutup")
                }
            }
        )
    }

    if (tampilkanDialogTambah) {
        var judulBaru by remember { mutableStateOf("") }
        var lokasiBaru by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { tampilkanDialogTambah = false },
            title = { Text("Buat Laporan Baru", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = judulBaru,
                        onValueChange = { judulBaru = it },
                        label = { Text("Judul Kerusakan") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = lokasiBaru,
                        onValueChange = { lokasiBaru = it },
                        label = { Text("Lokasi (mis. GKU 1 R202)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    enabled = judulBaru.isNotBlank() && lokasiBaru.isNotBlank(),
                    onClick = {
                        val nextId = (daftar.maxOfOrNull { it.id } ?: 0) + 1
                        daftar = daftar + Laporan(
                            id = nextId,
                            judul = judulBaru.trim(),
                            lokasi = lokasiBaru.trim(),
                            fotoUrl = null,
                            status = StatusLaporan.Baru,
                            waktu = "Baru saja"
                        )
                        tampilkanDialogTambah = false
                    }
                ) {
                    Text("Kirim")
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilkanDialogTambah = false }) {
                    Text("Batal")
                }
            }
        )
    }
}
