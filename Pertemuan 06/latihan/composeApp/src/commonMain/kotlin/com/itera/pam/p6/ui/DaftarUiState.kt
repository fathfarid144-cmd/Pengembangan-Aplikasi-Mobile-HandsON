package com.itera.pam.p6.ui

import com.itera.pam.p6.data.Laporan

// Mencakup 3 keadaan utama (Memuat, Berhasil, Gagal) + tantangan keadaan keempat (Kosong)
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data object Kosong : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
