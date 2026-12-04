package com.itera.pam.p4.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Stateless reusable input component (Langkah 5 Modul 4)
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = errorMessage != null,
        supportingText = errorMessage?.let { msg -> { Text(msg) } },
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth()
    )
}

// Contoh komponen stateful (kesalahan umum Bagian 2 No. 3: tidak bisa dikosongkan dari luar)
@Composable
fun KolomJudulStateful() {
    var teks by remember { mutableStateOf("") }
    OutlinedTextField(
        value = teks,
        onValueChange = { teks = it },
        label = { Text("Kolom Stateful (terkunci di dalam)") },
        modifier = Modifier.fillMaxWidth()
    )
}

// FormLaporan dengan state hoisting + tombol Kosongkan + 3 gaya penulisan state (Bagian 1 & 2)
@Composable
fun FormLaporanEksperimenScreen() {
    // Gaya 1: property delegation `by` + rememberSaveable (tahan rotasi layar Android)
    var judul by rememberSaveable { mutableStateOf("") }
    // Gaya 2: State<String> dengan .value
    val lokasiState = rememberSaveable { mutableStateOf("") }
    // Gaya 3: destructuring (value, setter) ala React
    val (deskripsi, setDeskripsi) = rememberSaveable { mutableStateOf("") }

    var tampilkanBugStateful by remember { mutableStateOf(false) }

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
                    text = "FormLaporan (State Hoisting & rememberSaveable)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = LaporKampusColors.Maroon
                )
                Text(
                    text = "Putar emulator Android untuk membuktikan isi form tetap tersimpan oleh rememberSaveable.",
                    style = MaterialTheme.typography.bodySmall,
                    color = LaporKampusColors.TextMuted
                )

                KolomTeks(label = "Judul", value = judul, onValueChange = { judul = it })
                Text("${judul.length} dari 40 karakter", style = MaterialTheme.typography.labelSmall, color = LaporKampusColors.TextMuted)

                KolomTeks(label = "Lokasi", value = lokasiState.value, onValueChange = { lokasiState.value = it })
                KolomTeks(label = "Deskripsi", value = deskripsi, onValueChange = setDeskripsi, singleLine = false)

                if (tampilkanBugStateful) {
                    KolomJudulStateful()
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            judul = ""
                            lokasiState.value = ""
                            setDeskripsi("")
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Kosongkan")
                    }
                }

                Text(
                    text = "Pratinjau: ${judul.ifBlank { "-" }} di ${lokasiState.value.ifBlank { "-" }}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CreamSurface)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Demo Kesalahan Umum (Stateful)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                    Text(
                        "Kolom stateful tetap tidak ikut kosong saat tombol Kosongkan ditekan.",
                        style = MaterialTheme.typography.bodySmall,
                        color = LaporKampusColors.TextMuted
                    )
                }
                Switch(checked = tampilkanBugStateful, onCheckedChange = { tampilkanBugStateful = it })
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}
