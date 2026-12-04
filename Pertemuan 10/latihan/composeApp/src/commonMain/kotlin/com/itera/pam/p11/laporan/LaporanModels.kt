package com.itera.pam.p11.laporan

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

data class Laporan(
    val id: Int = 0,
    val judul: String,
    val lokasi: String,
    val kategori: String = "Lainnya",
    val urgensi: String = "Sedang",
)

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T?>
    suspend fun kirim(baru: T): T
}

class SumberLaporanPalsu : Sumber<Laporan> {
    private val daftar = MutableStateFlow(
        listOf(
            Laporan(1, "Lampu koridor GK1 mati", "GK1", "Listrik", "Tinggi"),
            Laporan(2, "AC ruang kelas panas", "GKU R201", "AC", "Sedang"),
        ),
    )

    override suspend fun semua(): List<Laporan> = daftar.value

    override suspend fun ambil(id: Int): Laporan =
        daftar.value.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan?> =
        daftar.asStateFlow().map { list -> list.firstOrNull { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        val hasil = baru.copy(id = (daftar.value.maxOfOrNull { it.id } ?: 0) + 1)
        daftar.value = daftar.value + hasil
        return hasil
    }
}

interface PenyimpanDraf {
    fun ambil(): Pair<String, String>?
    fun simpan(judul: String, lokasi: String)
    fun hapus()
}

class DrafMemori : PenyimpanDraf {
    var isi: Pair<String, String>? = null
    override fun ambil() = isi
    override fun simpan(judul: String, lokasi: String) {
        isi = judul to lokasi
    }
    override fun hapus() {
        isi = null
    }
}
