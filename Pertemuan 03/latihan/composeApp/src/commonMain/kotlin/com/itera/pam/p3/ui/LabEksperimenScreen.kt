package com.itera.pam.p3.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.ProdukKoleksi
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.contohLaporanKampus
import com.itera.pam.p3.model.namaProdukDiAtasHarga

enum class ModeArrangement(val label: String) {
    SpacedBy("spacedBy(12.dp)"),
    SpaceBetween("SpaceBetween"),
    Center("Center")
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

@Composable
fun LabEksperimenScreen() {
    var mode by remember { mutableStateOf(ModeArrangement.SpacedBy) }
    var tukarBox by remember { mutableStateOf(false) }
    var pesanAksi by remember { mutableStateOf("Ketuk tombol atau kartu di bawah") }

    val daftar200 = remember {
        List(200) { i ->
            Laporan(
                id = i + 1,
                judul = "Laporan Kampus #${i + 1}",
                lokasi = "GKU ${(i % 3) + 1} R${101 + (i % 9)}",
                fotoUrl = if (i % 2 == 0) "foto.jpg" else null,
                status = when (i % 3) {
                    0 -> StatusLaporan.Baru
                    1 -> StatusLaporan.Diproses("Petugas")
                    else -> StatusLaporan.Selesai("Selesai")
                },
                waktu = "${i + 1}m lalu"
            )
        }
    }

    val produk = remember {
        listOf(
            ProdukKoleksi("Mouse Wireless", 150_000),
            ProdukKoleksi("Keyboard Mechanical", 350_000),
            ProdukKoleksi("Kabel Type-C", 45_000),
            ProdukKoleksi("Stand Laptop", 185_000)
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Bagian 1: TombolAksi", fontWeight = FontWeight.Bold)
                    TombolAksi(
                        onKirim = { pesanAksi = "Tombol Kirim (Button) diklik" },
                        onSimpanDraf = { pesanAksi = "Tombol Simpan Draf (OutlinedButton) diklik" },
                        onBatal = { pesanAksi = "Tombol Batal (TextButton) diklik" }
                    )
                    Text(pesanAksi, style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.Maroon)
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Bagian 2.1: LayarDaftar verticalArrangement", fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ModeArrangement.entries.forEach { m ->
                            FilterChip(
                                selected = mode == m,
                                onClick = { mode = m },
                                label = { Text(m.label) }
                            )
                        }
                    }
                    val arr = when (mode) {
                        ModeArrangement.SpacedBy -> Arrangement.spacedBy(12.dp)
                        ModeArrangement.SpaceBetween -> Arrangement.SpaceBetween
                        ModeArrangement.Center -> Arrangement.Center
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(LaporKampusColors.CreamSurface)
                            .padding(12.dp),
                        verticalArrangement = arr
                    ) {
                        contohLaporanKampus.take(3).forEach {
                            Text("• ${it.judul}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Bagian 2.2–2.4: Weight (2f vs 1f), Box & Modifier", fontWeight = FontWeight.Bold)
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            "GKU 1 Ruang 201 (weight 2f)",
                            modifier = Modifier.weight(2f).background(LaporKampusColors.MaroonSoft).padding(8.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            "10:30 (1f)",
                            modifier = Modifier.weight(1f).background(LaporKampusColors.GoldSoft).padding(8.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Button(onClick = { tukarBox = !tukarBox }) {
                        Text(if (tukarBox) "Box: Label dulu -> Foto (Tertutup)" else "Box: Foto dulu -> Label (Tampil)")
                    }
                    Box(
                        modifier = Modifier.fillMaxWidth().height(90.dp).clip(RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.TopEnd
                    ) {
                        if (!tukarBox) {
                            FotoAtauKosong(null)
                            Box(Modifier.padding(8.dp)) { LabelStatus(StatusLaporan.Diproses("Pak Joko")) }
                        } else {
                            Box(Modifier.padding(8.dp)) { LabelStatus(StatusLaporan.Diproses("Pak Joko")) }
                            FotoAtauKosong(null)
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LaporKampusColors.BorderSand)
                            .padding(16.dp)
                            .background(LaporKampusColors.GoldSoft)
                            .padding(8.dp)
                    ) {
                        Text(
                            "padding(16.dp) luar -> background -> padding(8.dp) dalam",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        item {
            val hasilKoleksi = namaProdukDiAtasHarga(produk, 100_000)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Bagian 3 & 4: KartuLaporan 3 Cara + 200 Laporan (LazyColumn)", fontWeight = FontWeight.Bold)
                Text(
                    "Produk > 100rb (termurah dulu): ${hasilKoleksi.joinToString()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = LaporKampusColors.TextMuted
                )
                KartuLaporan(contohLaporanKampus[0])
                KartuLaporan(contohLaporanKampus[1], ringkas = true)
                KartuLaporan(contohLaporanKampus[2], onKlik = { pesanAksi = "Kartu #3 diklik" })
            }
        }

        items(daftar200.take(20), key = { it.id }) { item ->
            KartuLaporan(laporan = item, ringkas = true, onKlik = { pesanAksi = "Dipilih #${item.id}" })
        }
    }
}
