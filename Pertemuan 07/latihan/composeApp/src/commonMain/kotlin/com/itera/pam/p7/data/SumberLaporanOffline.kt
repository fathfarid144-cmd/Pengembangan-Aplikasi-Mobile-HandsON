package com.itera.pam.p7.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.LaporanEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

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
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

fun LaporanEntity.keLaporan(): Laporan = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    }
)

fun pantauSemua(db: AppDatabase): Flow<List<Laporan>> =
    db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { daftar -> daftar.map { it.keLaporan() } }

class SumberLaporanOffline(
    private val db: AppDatabase,
    private val fetchDariServer: suspend () -> List<LaporanEntity>
) {
    fun pantauSemua(): Flow<List<Laporan>> = pantauSemua(db)

    suspend fun segarkan() {
        // Urutan wajib: ambil dari server dulu baru sentuh database di dalam transaction
        val dariServer = fetchDariServer()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach { item ->
                db.laporanQueries.simpan(
                    id = item.id,
                    judul = item.judul,
                    lokasi = item.lokasi,
                    status = item.status,
                    petugas = item.petugas
                )
            }
        }
    }

    fun simpanDuaContoh(): List<LaporanEntity> {
        val q = db.laporanQueries
        q.simpan(7L, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8L, "Kursi patah", "GKU 2 R305", "Baru", null)
        return q.semua().executeAsList()
    }

    fun tambahLokal(judul: String, lokasi: String) {
        val q = db.laporanQueries
        val nextId = (q.semua().executeAsList().maxOfOrNull { it.id } ?: 10L) + 1L
        q.simpan(nextId, judul.trim(), lokasi.trim(), "Baru", null)
    }
}

suspend fun ambilContohServer(simulasiOffline: Boolean): List<LaporanEntity> {
    delay(400)
    if (simulasiOffline) {
        throw IllegalStateException("Tidak bisa terhubung. Mode offline aktif.")
    }
    return listOf(
        LaporanEntity(1L, "Proyektor Mati", "GKU 1 R201", "Baru", null),
        LaporanEntity(2L, "AC Tidak Dingin", "GKU 2 R305", "Diproses", "Pak Joko"),
        LaporanEntity(3L, "Keran Wastafel Bocor", "Perpustakaan", "Selesai", null),
        LaporanEntity(7L, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
    )
}
