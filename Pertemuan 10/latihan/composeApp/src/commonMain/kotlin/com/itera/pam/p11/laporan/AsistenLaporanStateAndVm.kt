package com.itera.pam.p11.laporan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SaranLaporan(
    val kategori: String,
    val lokasi: String,
    val urgensi: String,
)

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        val t = isi.lowercase()
        val kategori = when {
            "ac" in t || "panas" in t -> "AC"
            "lampu" in t || "listrik" in t -> "Listrik"
            "air" in t || "bocor" in t -> "Air"
            else -> "Lainnya"
        }
        val lokasi = if ("gku" in t) "GKU" else "GK1"
        val urgensi = if ("netes" in t || "mati" in t) "Tinggi" else "Sedang"
        return Result.success(SaranLaporan(kategori, lokasi, urgensi))
    }
}

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(
    private val asisten: AsistenLaporan,
) : ViewModel() {

    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui = _ui.asStateFlow()

    fun minta(isi: String) {
        if (isi.isBlank()) return
        viewModelScope.launch {
            _ui.value = AsistenUiState.Memuat
            _ui.value = asisten.sarankan(isi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal(it.message ?: "Gagal meminta saran") },
            )
        }
    }

    fun abaikan() {
        _ui.value = AsistenUiState.Kosong
    }
}
