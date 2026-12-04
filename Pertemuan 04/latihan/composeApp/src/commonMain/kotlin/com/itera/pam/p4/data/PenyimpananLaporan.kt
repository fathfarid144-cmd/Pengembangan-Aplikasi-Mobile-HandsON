package com.itera.pam.p4.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()

    fun label(): String = when (this) {
        is Baru -> "Baru"
        is Diproses -> "Diproses ($petugas)"
        is Selesai -> "Selesai"
    }
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String = "",
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru
)

private val contohAwal = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", "Lampu proyektor berkedip lalu mati", null, StatusLaporan.Baru),
    Laporan(2, "AC tidak dingin", "GKU 2 R305", "Suhu ruangan panas saat siang", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", "Wastafel lantai 2 menetes terus", null, StatusLaporan.Selesai("Sudah diganti"))
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohAwal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String = "") {
        _daftar.update { lama ->
            val nextId = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Laporan(
                id = nextId,
                judul = judul.trim(),
                lokasi = lokasi.trim(),
                deskripsi = deskripsi.trim(),
                fotoUrl = null,
                status = StatusLaporan.Baru
            )
        }
    }
}
