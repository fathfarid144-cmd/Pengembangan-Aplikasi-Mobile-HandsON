package com.itera.pam.p11.laporan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
}

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val draf: PenyimpanDraf? = null,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        draf?.ambil()?.let { (j, l) -> FormLaporanUiState(judul = j, lokasi = l) }
            ?: FormLaporanUiState(),
    )
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(nilai: String) {
        val terpotong = nilai.take(40)
        _uiState.update { it.copy(judul = terpotong, pesan = null) }
        draf?.simpan(terpotong, _uiState.value.lokasi)
    }

    fun ubahLokasi(nilai: String) {
        _uiState.update { it.copy(lokasi = nilai, pesan = null) }
        draf?.simpan(_uiState.value.judul, nilai)
    }

    fun kirim(onSelesai: () -> Unit = {}) {
        val saatIni = _uiState.value
        if (!saatIni.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            try {
                sumber.kirim(Laporan(judul = saatIni.judul.trim(), lokasi = saatIni.lokasi.trim()))
                draf?.hapus()
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
                onSelesai()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMengirim = false,
                        pesan = e.message ?: "Gagal mengirim laporan",
                    )
                }
            }
        }
    }
}
