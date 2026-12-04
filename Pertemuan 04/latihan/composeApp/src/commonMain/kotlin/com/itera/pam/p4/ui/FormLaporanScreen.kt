package com.itera.pam.p4.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p4.data.PenyimpananLaporan
import com.itera.pam.p4.data.StatusLaporan

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
            border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Buat Laporan Baru (MVVM)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = LaporKampusColors.Maroon
                )
                KolomTeks(
                    label = "Judul Laporan",
                    value = state.judul,
                    onValueChange = vm::ubahJudul,
                    errorMessage = state.pesanGalatJudul
                )
                Text(
                    text = "${state.judul.length} dari 40 karakter",
                    style = MaterialTheme.typography.labelSmall,
                    color = LaporKampusColors.TextMuted
                )
                KolomTeks(
                    label = "Lokasi",
                    value = state.lokasi,
                    onValueChange = vm::ubahLokasi
                )
                KolomTeks(
                    label = "Deskripsi (opsional)",
                    value = state.deskripsi,
                    onValueChange = vm::ubahDeskripsi,
                    singleLine = false
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = vm::kosongkan,
                        enabled = !state.sedangMengirim,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Kosongkan")
                    }
                    Button(
                        onClick = vm::kirim,
                        enabled = state.bisaKirim,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
                    }
                }

                state.pesan?.let { info ->
                    Surface(
                        color = LaporKampusColors.GoldSoft,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = info,
                            color = LaporKampusColors.MaroonDark,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DaftarDanFormLaporKampusScreen() {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (diForm) "Form Laporan" else "Daftar Laporan (${daftar.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Button(onClick = { diForm = !diForm }) {
                Text(if (diForm) "Lihat Daftar" else "+ Lapor")
            }
        }

        if (diForm) {
            FormLaporanScreen()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(daftar.sortedByDescending { it.id }, key = { it.id }) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                        border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.judul, fontWeight = FontWeight.Bold)
                                Text(item.lokasi, style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.TextMuted)
                                if (item.deskripsi.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(item.deskripsi, style = MaterialTheme.typography.labelSmall, color = LaporKampusColors.TextMuted)
                                }
                            }
                            Surface(
                                color = when (item.status) {
                                    is StatusLaporan.Baru -> LaporKampusColors.BorderSand
                                    is StatusLaporan.Diproses -> LaporKampusColors.GoldSoft
                                    is StatusLaporan.Selesai -> LaporKampusColors.CreamSurface
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = item.status.label(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
