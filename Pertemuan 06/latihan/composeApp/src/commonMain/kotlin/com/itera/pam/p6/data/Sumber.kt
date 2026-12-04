package com.itera.pam.p6.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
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
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T
}

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun semua(): List<Laporan> =
        api.semua().take(15).map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        api.ambil(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow {
        emit(ambil(id))
    }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan().copy(lokasi = baru.lokasi)
}

class SumberLaporanPalsu : Sumber<Laporan> {
    private val daftar = MutableStateFlow(
        listOf(
            Laporan(1, "Proyektor Mati", "GKU 1 R201", null, StatusLaporan.Baru),
            Laporan(2, "AC Tidak Dingin", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
            Laporan(3, "Keran Bocor", "Perpustakaan", null, StatusLaporan.Selesai("Sudah diganti"))
        )
    )

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }

    override suspend fun ambil(id: Int): Laporan =
        daftar.value.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> =
        daftar.map { semua -> semua.first { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        val tersimpan = baru.copy(id = (daftar.value.maxOfOrNull { it.id } ?: 0) + 1)
        daftar.update { it + tersimpan }
        return tersimpan
    }
}
