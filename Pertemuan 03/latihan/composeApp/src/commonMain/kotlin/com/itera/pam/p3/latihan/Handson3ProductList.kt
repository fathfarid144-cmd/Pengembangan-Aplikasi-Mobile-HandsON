package com.itera.pam.p3.latihan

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.ui.LaporKampusColors

// Hands-on 3: Product List dengan LazyColumn (Modul 3 hal. 20)
data class Produk(val nama: String, val harga: String, val warna: Color)

val daftarProdukContoh = listOf(
    Produk("Proyektor Kelas Epson", "Rp 6.500.000", Color(0xFF8C1515)),
    Produk("AC Split 2 PK GKU", "Rp 5.200.000", Color(0xFFB78B20)),
    Produk("Router Wi-Fi Kampus", "Rp 1.450.000", Color(0xFF2E7D32)),
    Produk("Kursi Kuliah Lipat", "Rp 450.000", Color(0xFF1565C0)),
)

@Composable
fun ProdukItem(produk: Produk) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CardWhite),
        border = BorderStroke(1.dp, LaporKampusColors.BorderSand),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(produk.warna)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = produk.nama,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = LaporKampusColors.TextPrimary
                )
                Text(
                    text = produk.harga,
                    style = MaterialTheme.typography.bodyMedium,
                    color = LaporKampusColors.Maroon,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun Handson3Screen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(daftarProdukContoh) { produk ->
            ProdukItem(produk)
        }
    }
}
