package com.itera.pam.p6.ui

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.itera.pam.p6.data.Laporan
import com.itera.pam.p6.data.artiStatus

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaForm: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        containerColor = LaporKampusColors.WarmBg,
        floatingActionButton = {
            FloatingActionButton(
                onClick = bukaForm,
                containerColor = LaporKampusColors.Maroon,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when (val s = state) {
                DaftarUiState.Memuat -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = LaporKampusColors.Maroon)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("Memuat laporan dari server...", color = LaporKampusColors.TextMuted)
                    }
                }

                DaftarUiState.Kosong -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text("Belum ada laporan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Tekan tombol + untuk mengirim laporan pertama.", color = LaporKampusColors.TextMuted)
                    }
                }

                is DaftarUiState.Berhasil -> {
                    DaftarLaporanJaringanList(s.laporan)
                }

                is DaftarUiState.Gagal -> {
                    PesanGagal(pesan = s.pesan, onCobaLagi = vm::muat)
                }
            }
        }
    }
}

@Composable
private fun DaftarLaporanJaringanList(laporanList: List<Laporan>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Surface(
                color = LaporKampusColors.CreamSurface,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Contoh cek artiStatus(301): ${artiStatus(301)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = LaporKampusColors.Maroon,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        items(laporanList, key = { it.id }) { item ->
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
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Text(
                            text = "#${item.id} • ${item.judul}",
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = item.lokasi,
                            style = MaterialTheme.typography.bodySmall,
                            color = LaporKampusColors.TextMuted
                        )
                    }
                    Surface(
                        color = LaporKampusColors.GoldSoft,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.status.label(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = LaporKampusColors.MaroonDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.MaroonSoft)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Gagal Memuat Data", fontWeight = FontWeight.Bold, color = LaporKampusColors.Maroon)
            Text(pesan, color = LaporKampusColors.TextPrimary)
            Button(onClick = onCobaLagi) {
                Text("Coba lagi")
            }
        }
    }
}
