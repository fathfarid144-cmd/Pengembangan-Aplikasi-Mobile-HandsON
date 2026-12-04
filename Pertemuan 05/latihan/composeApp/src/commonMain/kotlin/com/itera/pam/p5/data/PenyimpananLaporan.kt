package com.itera.pam.p5.data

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
        is Selesai -> "Selesai ($catatan)"
    }
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String = "",
    val status: StatusLaporan = StatusLaporan.Baru
)

private val contohAwal = listOf(
    Laporan(1, "Proyektor Ruang E201 Mati", "GKU 1 R201", "Lampu indikator berkedip merah", StatusLaporan.Baru),
    Laporan(2, "AC Tidak Dingin", "GKU 2 R305", "Suhu tetap panas meski 16°C", StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran Wastafel Bocor", "Perpustakaan Lt. 2", "Air menetes deras dari pipa", StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Wi-Fi Eduroam Terputus", "Labtek 3 Lt. 1", "Sinyal sering hilang di koridor", StatusLaporan.Diproses("UPT TIK")),
    Laporan(5, "Lampu Koridor Mati", "Gedung E Lt. 2", "Gelap di sisi timur saat sore", StatusLaporan.Baru),
    Laporan(6, "Stop Kontak Longgar", "GKU 1 R104", "Colokan meja dosen tidak terhubung", StatusLaporan.Baru),
    Laporan(7, "Pintu Toilet Rusak", "Gedung C Lt. 1", "Engsel pintu lepas sehingga tidak bisa dikunci", StatusLaporan.Baru),
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohAwal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String = ""): Int {
        var newId = 1
        _daftar.update { lama ->
            newId = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Laporan(
                id = newId,
                judul = judul.trim(),
                lokasi = lokasi.trim(),
                deskripsi = deskripsi.trim(),
                status = StatusLaporan.Baru
            )
        }
        return newId
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { item ->
                if (item.id == id) item.copy(status = statusBaru) else item
            }
        }
    }
}
