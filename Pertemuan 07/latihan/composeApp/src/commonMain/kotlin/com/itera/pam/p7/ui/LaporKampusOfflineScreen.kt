package com.itera.pam.p7.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p7.data.Laporan
import com.itera.pam.p7.data.SumberLaporanOffline
import com.itera.pam.p7.data.ambilContohServer
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.DrafQueries
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DaftarOfflineViewModel(
    private val sumber: SumberLaporanOffline
) : ViewModel() {
    val laporan: StateFlow<List<Laporan>> = sumber.pantauSemua()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan.asStateFlow()

    private val _simulasiOffline = MutableStateFlow(false)
    val simulasiOffline: StateFlow<Boolean> = _simulasiOffline.asStateFlow()

    init {
        segarkan()
    }

    fun setSimulasiOffline(offline: Boolean) {
        _simulasiOffline.value = offline
        segarkan()
    }

    fun segarkan() {
        viewModelScope.launch {
            _pesan.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "Offline. Menampilkan data terakhir."
            }
        }
    }

    fun simpanDuaContoh() {
        sumber.simpanDuaContoh()
    }
}

data class FormDrafUiState(
    val judul: String = "",
    val lokasi: String = "",
    val info: String? = null
) {
    val bisaKirim: Boolean get() = judul.trim().length >= 3 && lokasi.isNotBlank()
}

@OptIn(FlowPreview::class)
class FormDrafViewModel(
    private val sumber: SumberLaporanOffline,
    private val q: DrafQueries
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormDrafUiState())
    val uiState: StateFlow<FormDrafUiState> = _uiState.asStateFlow()

    init {
        q.ambilDraf().executeAsOneOrNull()?.let { d ->
            if (d.judul.isNotBlank() || d.lokasi.isNotBlank()) {
                _uiState.update {
                    it.copy(
                        judul = d.judul,
                        lokasi = d.lokasi,
                        info = "Draf terakhir dipulihkan otomatis"
                    )
                }
            }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect { state ->
                if (state.judul.isNotBlank() || state.lokasi.isNotBlank()) {
                    q.simpanDraf(state.judul, state.lokasi)
                }
            }
        }
    }

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, info = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, info = null) }

    fun kirim(onSelesai: () -> Unit) {
        val s = _uiState.value
        if (!s.bisaKirim) return
        sumber.tambahLokal(s.judul, s.lokasi)
        q.hapusDraf()
        _uiState.value = FormDrafUiState()
        onSelesai()
    }
}

@Composable
fun LaporKampusP7Screen(database: AppDatabase) {
    var offlineMode by remember { mutableStateOf(false) }
    val sumber = remember(database) {
        SumberLaporanOffline(database) { ambilContohServer(offlineMode) }
    }
    val daftarVm = remember(sumber) { DaftarOfflineViewModel(sumber) }
    val formVm = remember(sumber) { FormDrafViewModel(sumber, database.drafQueries) }
    var diForm by remember { mutableStateOf(false) }

    if (diForm) {
        val fState by formVm.uiState.collectAsState()
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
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
                        text = "Form Laporan (Draf Otomatis)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = LaporKampusColors.Maroon
                    )
                    Text(
                        text = "Ketik judul/lokasi, tutup aplikasi lalu buka lagi — draf tersimpan di tabel Draf SQLDelight.",
                        style = MaterialTheme.typography.bodySmall,
                        color = LaporKampusColors.TextMuted
                    )
                    fState.info?.let {
                        Surface(color = LaporKampusColors.GoldSoft, shape = RoundedCornerShape(8.dp)) {
                            Text(it, color = LaporKampusColors.MaroonDark, modifier = Modifier.padding(8.dp))
                        }
                    }
                    OutlinedTextField(
                        value = fState.judul,
                        onValueChange = formVm::ubahJudul,
                        label = { Text("Judul (min. 3 huruf)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = fState.lokasi,
                        onValueChange = formVm::ubahLokasi,
                        label = { Text("Lokasi") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { diForm = false }, modifier = Modifier.weight(1f)) {
                            Text("Kembali")
                        }
                        Button(
                            onClick = { formVm.kirim { diForm = false } },
                            enabled = fState.bisaKirim,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Simpan Laporan")
                        }
                    }
                }
            }
        }
    } else {
        val laporanList by daftarVm.laporan.collectAsState()
        val pesan by daftarVm.pesan.collectAsState()

        Scaffold(
            containerColor = LaporKampusColors.WarmBg,
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { diForm = true },
                    containerColor = LaporKampusColors.Maroon,
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Buat laporan")
                }
            }
        ) { padding ->
            Column(modifier = Modifier.fillMaxSize().padding(padding)) {
                pesan?.let { teks ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(LaporKampusColors.GoldSoft)
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(teks, modifier = Modifier.weight(1f), color = LaporKampusColors.MaroonDark)
                        TextButton(onClick = daftarVm::segarkan) {
                            Text("Coba lagi")
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = LaporKampusColors.CreamSurface)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Simulasi Mode Offline", fontWeight = FontWeight.SemiBold)
                                    Switch(
                                        checked = offlineMode,
                                        onCheckedChange = {
                                            offlineMode = it
                                            daftarVm.setSimulasiOffline(it)
                                        }
                                    )
                                }
                                OutlinedButton(onClick = daftarVm::simpanDuaContoh) {
                                    Text("Simpan 2 Contoh (id 7 & 8)")
                                }
                            }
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
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("#${item.id} • ${item.judul}", fontWeight = FontWeight.Bold)
                                    Text(item.lokasi, style = MaterialTheme.typography.bodySmall, color = LaporKampusColors.TextMuted)
                                }
                                Surface(color = LaporKampusColors.CreamSurface, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = item.status.label(),
                                        style = MaterialTheme.typography.labelSmall,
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
    }
}
