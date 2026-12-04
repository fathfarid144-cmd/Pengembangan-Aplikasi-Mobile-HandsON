package com.itera.pam.p11.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p11.laporan.AsistenUiState
import com.itera.pam.p11.laporan.AsistenViewModel
import com.itera.pam.p11.laporan.DaftarViewModel
import com.itera.pam.p11.laporan.FormLaporanViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    vm: FormLaporanViewModel = koinViewModel(),
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Form Laporan LaporKampus",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        OutlinedTextField(
            value = state.judul,
            onValueChange = vm::ubahJudul,
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = state.lokasi,
            onValueChange = vm::ubahLokasi,
            label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            onClick = { vm.kirim(selesai) },
            enabled = state.bisaKirim,
            colors = ButtonDefaults.buttonColors(
                containerColor = LaporKampusColors.Maroon,
                contentColor = Color.White,
            ),
            modifier = Modifier.testTag("tombolKirim"),
        ) {
            Text("Kirim")
        }
        state.pesan?.let { pesan ->
            Text(
                text = pesan,
                style = MaterialTheme.typography.bodyMedium,
                color = LaporKampusColors.MaroonDark,
            )
        }
    }
}

@Composable
fun DaftarLaporanScreen(
    vm: DaftarViewModel = koinViewModel(),
) {
    val daftar by vm.daftar.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Daftar Laporan Kampus",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                OutlinedButton(onClick = vm::muat) {
                    Text("Segarkan")
                }
            }
        }
        items(daftar, key = { it.id }) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                border = BorderStroke(1.dp, LaporKampusColors.BorderSand),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(item.judul, fontWeight = FontWeight.Bold, color = LaporKampusColors.TextPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${item.lokasi} • ${item.kategori} • ${item.urgensi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LaporKampusColors.TextMuted,
                    )
                }
            }
        }
    }
}

@Composable
fun AsistenLaporanScreen(
    vm: AsistenViewModel = koinViewModel(),
) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Asisten AI LaporKampus",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            onClick = { vm.minta(deskripsi) },
            colors = ButtonDefaults.buttonColors(
                containerColor = LaporKampusColors.Maroon,
                contentColor = Color.White,
            ),
        ) {
            Text("Minta saran")
        }

        when (val s = state) {
            is AsistenUiState.Kosong -> Text(
                "Belum ada saran AI.",
                color = LaporKampusColors.TextMuted,
            )

            is AsistenUiState.Memuat -> CircularProgressIndicator(color = LaporKampusColors.Maroon)

            is AsistenUiState.Saran -> Card(
                modifier = Modifier.fillMaxWidth().testTag("kartuSaran"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.GoldSoft),
                border = BorderStroke(1.dp, LaporKampusColors.Gold),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("${s.isi.kategori} • ${s.isi.lokasi} • ${s.isi.urgensi}", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = vm::abaikan) {
                        Text("Abaikan")
                    }
                }
            }

            is AsistenUiState.Gagal -> Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = LaporKampusColors.MaroonSoft),
                border = BorderStroke(1.dp, LaporKampusColors.Maroon),
            ) {
                Text(
                    text = s.pesan,
                    modifier = Modifier.padding(14.dp),
                    color = LaporKampusColors.MaroonDark,
                )
            }
        }
    }
}
