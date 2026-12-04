package com.itera.pam.p9.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.domain.Koordinat
import com.itera.pam.p9.domain.daftarGedungKampus
import com.itera.pam.p9.domain.gedungTerdekat
import com.itera.pam.p9.platform.PemberitahuPalsu
import com.itera.pam.p9.platform.PengingatAgendaPalsu
import com.itera.pam.p9.platform.TombolFotoLapor
import com.itera.pam.p9.platform.buatPemberitahu

@Composable
fun LaporKampusP8Screen() {
    var fotoBytes by remember { mutableStateOf<ByteArray?>(null) }
    val pemberitahu = remember { buatPemberitahu() }
    val pemberitahuPalsu = remember { PemberitahuPalsu() }
    val pengingatPalsu = remember { PengingatAgendaPalsu() }
    var logNotifikasi by remember { mutableStateOf<List<String>>(emptyList()) }

    val posisiContoh = remember { Koordinat(1.2, 2.4) }
    val terdekat = remember { gedungTerdekat(posisiContoh, daftarGedungKampus) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("1. Kamera & Izin (expect/actual + Pengaturan)", fontWeight = FontWeight.Bold, color = LaporKampusColors.Maroon)
                    TombolFotoLapor(onFoto = { fotoBytes = it })
                    Surface(color = LaporKampusColors.CreamSurface, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = fotoBytes?.let { "Foto terlampir (${it.size / 1024} KB / ${it.size} byte)" }
                                ?: "Belum ada foto (laporan tetap dapat dikirim)",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("2. Lokasi Gedung Terdekat (4 Gedung)", fontWeight = FontWeight.Bold, color = LaporKampusColors.Maroon)
                    Text("Posisi uji: (${posisiContoh.lat}, ${posisiContoh.lon})", style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = "Gedung terdekat: ${terdekat ?: "-"}",
                        fontWeight = FontWeight.Bold,
                        color = LaporKampusColors.MaroonDark
                    )
                    Text(
                        text = "Daftar: ${daftarGedungKampus.keys.joinToString()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = LaporKampusColors.TextMuted
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("3. Pemberitahu & Pengingat Agenda UKM (Interface)", fontWeight = FontWeight.Bold, color = LaporKampusColors.Maroon)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                val judul = "Laporan #7"
                                val isi = "Status berubah: Diproses"
                                pemberitahu.tampilkan(judul, isi)
                                pemberitahuPalsu.tampilkan(judul, isi)
                                logNotifikasi = pemberitahuPalsu.pesanTercatat + pengingatPalsu.riwayatPengingat
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Notif Laporan")
                        }
                        OutlinedButton(
                            onClick = {
                                pengingatPalsu.kirimPengingat("Workshop KMP HMIF", "Besok 09:00")
                                logNotifikasi = pemberitahuPalsu.pesanTercatat + pengingatPalsu.riwayatPengingat
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Pengingat UKM")
                        }
                    }
                    if (logNotifikasi.isNotEmpty()) {
                        logNotifikasi.forEach { msg ->
                            Text("• $msg", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
