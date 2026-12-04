package com.itera.pam.p10.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.ai.SaranLaporan

@Composable
fun KartuSaran(
    saran: SaranLaporan,
    onPakai: () -> Unit,
    onAbaikan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.GoldSoft),
        border = BorderStroke(1.dp, LaporKampusColors.Gold),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "SARAN ASISTEN AI",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = LaporKampusColors.MaroonDark,
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SaranChip("Kategori", saran.kategori)
                SaranChip("Lokasi", saran.lokasi)
                SaranChip("Urgensi", saran.urgensi)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = "AI hanya menyarankan. Tekan Pakai untuk mengisi form, lalu periksa sebelum dikirim.",
                style = MaterialTheme.typography.bodySmall,
                color = LaporKampusColors.TextMuted,
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onPakai,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LaporKampusColors.Maroon,
                        contentColor = Color.White,
                    ),
                ) {
                    Text("Pakai")
                }
                OutlinedButton(onClick = onAbaikan) {
                    Text("Abaikan")
                }
            }
        }
    }
}

@Composable
private fun SaranChip(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = LaporKampusColors.CardWhite,
        border = BorderStroke(1.dp, LaporKampusColors.BorderSand),
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = LaporKampusColors.TextMuted)
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = LaporKampusColors.TextPrimary)
        }
    }
}
