package model

sealed class StatusLaporan {
    data object Menunggu : StatusLaporan()
    data object Diproses : StatusLaporan()
    data object Selesai : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()

    fun label(): String = when (this) {
        is Menunggu -> "Menunggu"
        is Diproses -> "Diproses"
        is Selesai -> "Selesai"
        is Ditolak -> "Ditolak: $alasan"
    }
}

data class Laporan(
    val id: String,
    val judul: String,
    val deskripsi: String,
    val lokasi: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Menunggu
)

fun Laporan.ringkas(): String =
    "[$id] $judul (${status.label()}) - Lokasi: $lokasi"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()

/**
 * Entitas utama tema kelompok (Tema 9: Agenda Kegiatan UKM).
 * Kolom nullable:
 * - lokasi: boleh kosong jika kegiatan daring / tempat belum ditentukan
 * - posterUrl: boleh kosong jika pamflet/poster belum tersedia
 * - catatan: boleh kosong jika tidak ada catatan tambahan
 */
data class AgendaUkm(
    val id: String,
    val namaKegiatan: String,
    val namaUkm: String,
    val tanggal: String,
    val lokasi: String? = null,
    val posterUrl: String? = null,
    val catatan: String? = null
)
