package com.itera.pam.p4.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val pesanGalatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank() && !sedangMengirim
}
