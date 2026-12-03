package com.itera.pam.p3.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.adaFoto

@Composable
fun SapaanPelapor(nama: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
        border = BorderStroke(1.dp, LaporKampusColors.BorderSand)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(LaporKampusColors.MaroonSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Avatar pelapor",
                    tint = LaporKampusColors.Maroon
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Halo, $nama",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = LaporKampusColors.TextPrimary
                )
                Text(
                    text = "Pantau & laporkan kondisi fasilitas kampus ITERA",
                    style = MaterialTheme.typography.bodySmall,
                    color = LaporKampusColors.TextMuted
                )
            }
        }
    }
}

@Composable
fun TombolAksi(
    onKirim: () -> Unit,
    onSimpanDraf: () -> Unit,
    onBatal: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(onClick = onKirim, modifier = Modifier.weight(1f)) {
            Text("Kirim")
        }
        OutlinedButton(onClick = onSimpanDraf, modifier = Modifier.weight(1f)) {
            Text("Simpan Draf")
        }
        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Place,
            contentDescription = "Lokasi kejadian",
            tint = LaporKampusColors.Maroon,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = lokasi,
            style = MaterialTheme.typography.bodySmall,
            color = LaporKampusColors.TextMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = waktu,
            style = MaterialTheme.typography.labelSmall,
            color = LaporKampusColors.TextMuted
        )
    }
}

@Composable
fun FotoAtauKosong(url: String?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (url.isNullOrBlank()) LaporKampusColors.CreamSurface
                else Color(0xFFE7DFCF)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = if (url.isNullOrBlank()) Icons.Default.Info else Icons.Default.CheckCircle,
                contentDescription = null,
                tint = if (url.isNullOrBlank()) LaporKampusColors.TextMuted else LaporKampusColors.Maroon,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (url.isNullOrBlank()) "Belum ada foto lampiran" else "Foto bukti tersedia",
                style = MaterialTheme.typography.bodySmall,
                color = LaporKampusColors.TextMuted
            )
        }
    }
}

@Composable
fun LabelStatus(status: StatusLaporan) {
    val (teks, bgColor, textColor) = when (status) {
        StatusLaporan.Baru -> Triple("Baru", LaporKampusColors.BorderSand, LaporKampusColors.TextPrimary)
        is StatusLaporan.Diproses -> Triple("Diproses", LaporKampusColors.GoldSoft, LaporKampusColors.AmberText)
        is StatusLaporan.Selesai -> Triple("Selesai", LaporKampusColors.GreenSoft, LaporKampusColors.GreenText)
        is StatusLaporan.Ditolak -> Triple("Ditolak", LaporKampusColors.MaroonSoft, LaporKampusColors.Maroon)
    }
    Surface(
        color = bgColor,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = teks,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        Box(modifier = Modifier.padding(10.dp)) {
            LabelStatus(laporan.status)
        }
    }
}

@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
        border = BorderStroke(1.dp, LaporKampusColors.BorderSand),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            if (!ringkas) {
                FotoLaporan(laporan)
                Spacer(modifier = Modifier.height(12.dp))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (laporan.status is StatusLaporan.Baru) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Prioritas baru",
                                tint = LaporKampusColors.Maroon,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Text(
                            text = laporan.judul,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = LaporKampusColors.TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    BarisLokasi(lokasi = laporan.lokasi, waktu = laporan.waktu)
                    val infoTambahan = when (val st = laporan.status) {
                        is StatusLaporan.Diproses -> "Ditangani: ${st.petugas}"
                        is StatusLaporan.Selesai -> "Catatan: ${st.catatan}"
                        is StatusLaporan.Ditolak -> "Alasan: ${st.alasan}"
                        StatusLaporan.Baru -> if (laporan.adaFoto()) "Kategori: ${laporan.kategori} • Ada foto" else "Kategori: ${laporan.kategori}"
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = infoTambahan,
                        style = MaterialTheme.typography.labelSmall,
                        color = LaporKampusColors.TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (ringkas) {
                    Spacer(modifier = Modifier.width(8.dp))
                    LabelStatus(laporan.status)
                }
            }
        }
    }
}

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    ringkas: Boolean = false,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(
                laporan = laporan,
                ringkas = ringkas,
                onKlik = { onPilih(laporan) }
            )
        }
    }
}
