package com.itera.pam.p5.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.data.PenyimpananLaporan

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()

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
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${daftar.size} Laporan Kampus",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(onClick = { bukaDetail(999) }) {
                        Text("Uji ID #999")
                    }
                }
            }
            items(daftar.sortedByDescending { it.id }, key = { it.id }) { laporan ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { bukaDetail(laporan.id) },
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
                            Text("#${laporan.id} • ${laporan.judul}", fontWeight = FontWeight.Bold)
                            Text(laporan.lokasi, style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.TextMuted)
                        }
                        Surface(
                            color = LaporKampusColors.CreamSurface,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = laporan.status.label(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = LaporKampusColors.Maroon,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
