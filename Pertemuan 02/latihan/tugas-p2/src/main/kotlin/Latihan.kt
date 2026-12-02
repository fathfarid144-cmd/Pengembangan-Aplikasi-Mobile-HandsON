import coroutines.muatDetail
import coroutines.ukurAsyncSatuBaris
import coroutines.ukurBersamaan
import coroutines.ukurBerurutan
import flow.jalankanEksperimenFlow
import kotlinx.coroutines.runBlocking
import model.AgendaUkm
import model.Laporan
import model.StatusLaporan
import model.adaFoto
import model.ringkas
import oop.NetworkResult
import oop.handleNetworkResult

fun main() = runBlocking {
    println("=== BAGIAN 1: Model Laporan & Agenda UKM ===")
    val laporan1 = Laporan(
        id = "LAP-01",
        judul = "Proyektor Ruang E102 Mati",
        deskripsi = "Proyektor tidak menyala saat kuliah pagi",
        lokasi = "Gedung E Ruang 102",
        fotoUrl = null,
        status = StatusLaporan.Ditolak("Foto bukti belum dilampirkan")
    )
    println(laporan1.ringkas())
    println("Ada foto? ${laporan1.adaFoto()}")

    val agenda = AgendaUkm(
        id = "AGD-01",
        namaKegiatan = "Workshop Kotlin Multiplatform",
        namaUkm = "HMIF ITERA",
        tanggal = "2026-12-10",
        lokasi = null,
        posterUrl = null,
        catatan = "Terbuka untuk seluruh mahasiswa"
    )
    println("Agenda UKM: $agenda")

    println("\n=== BAGIAN 2: Coroutines ===")
    ukurBerurutan("123140203")
    ukurBersamaan("123140203")
    ukurAsyncSatuBaris("123140203")
    val detail = muatDetail("123140203")
    println("[muatDetail IO] $detail")

    println("\n=== BAGIAN 3: Flow ===")
    jalankanEksperimenFlow(laporan1.copy(status = StatusLaporan.Menunggu))

    println("\n=== BAGIAN 4 No. 2: NetworkResult ===")
    val results = listOf(
        NetworkResult.Loading,
        NetworkResult.Success("Data Agenda UKM berhasil dimuat"),
        NetworkResult.Error("Timeout saat menghubungi server")
    )
    results.forEach { println(handleNetworkResult(it)) }
}
