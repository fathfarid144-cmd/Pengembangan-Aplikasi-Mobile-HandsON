package com.itera.pam.p3.tugas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TugasP3Screen() {
    var pesan by remember { mutableStateOf("-") }
    var mode by remember { mutableStateOf(ModeArrangement.SpacedBy) }
    var tukarBox by remember { mutableStateOf(false) }

    val contohProduk = remember {
        listOf(
            ProdukKoleksi("Mouse", 150_000),
            ProdukKoleksi("Keyboard", 350_000),
            ProdukKoleksi("Kabel USB", 40_000),
            ProdukKoleksi("Headset", 220_000)
        )
    }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Tugas Praktikum Minggu 3")
        SapaanPelapor("Muhammad Fatahillah Farid")
        TombolAksi(
            onKirim = { pesan = "Tombol Kirim diklik" },
            onBatal = { pesan = "Tombol Batal diklik" },
            onInfo = { pesan = "Tombol Info diklik" }
        )
        Text("Aksi terakhir: $pesan")
        IkonAgendaUkm()

        Spacer(modifier = Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            ModeArrangement.entries.forEach { m ->
                Button(onClick = { mode = m }) { Text(m.name) }
            }
        }
        LayarDaftar(mode)
        BarisLokasi("Gedung Kuliah Umum (weight 2f)", "10:30 (1f)")

        Button(onClick = { tukarBox = !tukarBox }) {
            Text(if (tukarBox) "Urutan Box: Label lalu Foto" else "Urutan Box: Foto lalu Label")
        }
        BoxFotoDanStatus(tukarBox)
        DemoUrutanPadding()

        DemoKartuDanList(onPesan = { pesan = it })

        val hasilKoleksi = namaProdukDiAtasHarga(contohProduk, 100_000)
        Text("Produk > 100rb (termurah dulu): ${hasilKoleksi.joinToString()}")
    }
}
