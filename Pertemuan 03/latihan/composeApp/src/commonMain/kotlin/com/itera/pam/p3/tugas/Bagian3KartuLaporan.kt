package com.itera.pam.p3.tugas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class LaporanItem(
    val id: String,
    val judul: String,
    val lokasi: String,
    val waktu: Long,
    val selesai: Boolean
)

@Composable
fun KartuLaporan(ringkas: String, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onKlik() }
    ) {
        Text(text = ringkas, modifier = Modifier.padding(12.dp))
    }
}

fun filterLaporanBelumSelesai(daftar: List<LaporanItem>): List<LaporanItem> =
    daftar.filter { !it.selesai }.sortedByDescending { it.waktu }

val daftar200Laporan: List<LaporanItem> = List(200) { idx ->
    LaporanItem(
        id = "LAP-${idx + 1}",
        judul = "Laporan #${idx + 1}",
        lokasi = "Gedung ${(idx % 5) + 1}",
        waktu = (idx + 1).toLong(),
        selesai = idx % 4 == 0
    )
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 0 until kali) {
        aksi(i)
    }
}

@Composable
fun DemoKartuDanList(onPesan: (String) -> Unit) {
    val aksiVariabel: () -> Unit = { onPesan("Cara 3: variabel lambda") }

    Column {
        // 3 cara pemanggilan KartuLaporan:
        KartuLaporan("Cara 1: Trailing lambda") { onPesan("Cara 1: trailing lambda") }
        KartuLaporan(ringkas = "Cara 2: Named argument", onKlik = { onPesan("Cara 2: named argument") })
        KartuLaporan("Cara 3: Variabel lambda", aksiVariabel)

        val belumSelesai = filterLaporanBelumSelesai(daftar200Laporan)
        Text("Laporan belum selesai (${belumSelesai.size} dari 200):", modifier = Modifier.padding(top = 8.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth().height(200.dp)) {
            items(belumSelesai, key = { it.id }) { item ->
                KartuLaporan("${item.id} - ${item.judul} (${item.lokasi})") {
                    onPesan("Klik ${item.id}")
                }
            }
        }
    }
}
