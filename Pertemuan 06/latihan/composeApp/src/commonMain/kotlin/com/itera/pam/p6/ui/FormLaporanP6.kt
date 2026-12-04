package com.itera.pam.p6.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p6.data.Laporan
import com.itera.pam.p6.data.Sumber
import com.itera.pam.p6.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank() && !sedangMengirim

    fun keLaporan(): Laporan = Laporan(
        id = 0,
        judul = judul.trim(),
        lokasi = lokasi.trim(),
        fotoUrl = null
    )
}

class FormLaporanViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(sedangMengirim = false, pesan = pesanUntuk(e))
            }
        }
    }
}

@Composable
fun FormLaporanP6Screen(
    vm: FormLaporanViewModel,
    selesai: () -> Unit,
    kembali: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    // Kembali hanya jika pesan == "Laporan terkirim", pesan error tidak memicu kembali
    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            selesai()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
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
                    text = "Kirim Laporan ke Server (POST)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = LaporKampusColors.Maroon
                )
                OutlinedTextField(
                    value = state.judul,
                    onValueChange = vm::ubahJudul,
                    label = { Text("Judul Laporan") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = state.lokasi,
                    onValueChange = vm::ubahLokasi,
                    label = { Text("Lokasi") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = kembali, modifier = Modifier.weight(1f)) {
                        Text("Batal")
                    }
                    Button(
                        onClick = vm::kirim,
                        enabled = state.bisaKirim,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
                    }
                }
                state.pesan?.let { msg ->
                    Surface(
                        color = LaporKampusColors.MaroonSoft,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(msg, color = LaporKampusColors.Maroon, modifier = Modifier.padding(10.dp))
                    }
                }
            }
        }
    }
}
