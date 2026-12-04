package com.itera.pam.p5.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.data.StatusLaporan

@Composable
fun LayarDetail(
    state: DetailUiState,
    onUbahStatus: (StatusLaporan) -> Unit,
    kembali: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = kembali) {
            Text("< Kembali ke Daftar")
        }

        when (state) {
            DetailUiState.Memuat -> {
                CircularProgressIndicator()
            }

            DetailUiState.TidakDitemukan -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = LaporKampusColors.MaroonSoft)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Laporan tidak ditemukan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = LaporKampusColors.Maroon
                        )
                        Text(
                            text = "ID laporan yang diminta tidak tersedia di PenyimpananLaporan.",
                            style = MaterialTheme.typography.bodySmall,
                            color = LaporKampusColors.TextMuted
                        )
                    }
                }
            }

            is DetailUiState.Ada -> {
                val laporan = state.laporan
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
                    border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = LaporKampusColors.GoldSoft,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = laporan.status.label(),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = LaporKampusColors.MaroonDark,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "Laporan #${laporan.id}: ${laporan.judul}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Lokasi: ${laporan.lokasi}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = LaporKampusColors.TextMuted
                        )
                        if (laporan.deskripsi.isNotBlank()) {
                            Text(
                                text = laporan.deskripsi,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Ubah Status (live update):",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { onUbahStatus(StatusLaporan.Diproses("Tim Sarpras")) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Proses")
                            }
                            Button(
                                onClick = { onUbahStatus(StatusLaporan.Selesai("Tuntas")) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Selesai")
                            }
                        }
                    }
                }
            }
        }
    }
}
