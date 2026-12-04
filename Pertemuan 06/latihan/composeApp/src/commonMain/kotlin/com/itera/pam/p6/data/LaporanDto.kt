package com.itera.pam.p6.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int = 0,
    @SerialName("title") val judul: String,
    @SerialName("body") val catatan: String? = null,
    val userId: Int = 1,
    val lokasi: String = "Kampus ITERA",
    val status: String = "Baru",
    val petugas: String? = null
)

@Serializable
data class LaporanBaruDto(
    @SerialName("title") val judul: String,
    @SerialName("body") val lokasi: String,
    val userId: Int = 1
)

// DTO untuk entitas utama proyek kelompok (Tema 9: Agenda Kegiatan UKM)
@Serializable
data class AgendaUkmDto(
    val id: Int,
    val userId: Int,
    @SerialName("title") val namaKegiatan: String,
    @SerialName("body") val deskripsi: String
)

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    }
)
