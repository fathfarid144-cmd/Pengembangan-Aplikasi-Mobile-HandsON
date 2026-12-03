package com.itera.pam.p3.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()

    fun label(): String = when (this) {
        is Baru -> "Baru"
        is Diproses -> "Diproses ($petugas)"
        is Selesai -> "Selesai"
        is Ditolak -> "Ditolak: $alasan"
    }
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru,
    val waktu: String = "Baru saja",
    val kategori: String = "Fasilitas"
)

fun Laporan.ringkas(): String = "[$id] $judul — $lokasi (${status.label()})"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()

data class ProdukKoleksi(val nama: String, val harga: Int)

fun namaProdukDiAtasHarga(daftar: List<ProdukKoleksi>, minHarga: Int): List<String> =
    daftar
        .filter { it.harga > minHarga }
        .sortedBy { it.harga }
        .map { it.nama }

val contohLaporanKampus: List<Laporan> = listOf(
    Laporan(
        id = 1,
        judul = "Proyektor Ruang E201 Mati Total",
        lokasi = "GKU 1 Ruang 201",
        fotoUrl = "https://laporkampus.itera.ac.id/foto/1.jpg",
        status = StatusLaporan.Baru,
        waktu = "10 menit lalu",
        kategori = "Ruang Kuliah"
    ),
    Laporan(
        id = 2,
        judul = "AC Bocor dan Tidak Dingin Saat Kuliah",
        lokasi = "GKU 2 Ruang 305",
        fotoUrl = null,
        status = StatusLaporan.Diproses("Pak Joko"),
        waktu = "45 menit lalu",
        kategori = "Pendingin"
    ),
    Laporan(
        id = 3,
        judul = "Keran Wastafel Lantai 2 Bocor Deras",
        lokasi = "Perpustakaan ITERA",
        fotoUrl = "https://laporkampus.itera.ac.id/foto/3.jpg",
        status = StatusLaporan.Selesai("Keran sudah diganti baru"),
        waktu = "2 jam lalu",
        kategori = "Sanitasi"
    ),
    Laporan(
        id = 4,
        judul = "Wi-Fi Eduroam Putus di Area Koridor",
        lokasi = "Labtek 3 Lantai 1",
        fotoUrl = null,
        status = StatusLaporan.Diproses("Tim UPT TIK"),
        waktu = "3 jam lalu",
        kategori = "Jaringan"
    ),
    Laporan(
        id = 5,
        judul = "Lampu Lorong Timur Mati Sebagian",
        lokasi = "Gedung E Lantai 2",
        fotoUrl = "https://laporkampus.itera.ac.id/foto/5.jpg",
        status = StatusLaporan.Baru,
        waktu = "5 jam lalu",
        kategori = "Kelistrikan"
    ),
    Laporan(
        id = 6,
        judul = "Pengajuan Perbaikan Meja Dosen",
        lokasi = "Gedung C Ruang 104",
        fotoUrl = null,
        status = StatusLaporan.Ditolak("Ruang sudah masuk jadwal renovasi"),
        waktu = "Kemarin",
        kategori = "Furnitur"
    )
)
