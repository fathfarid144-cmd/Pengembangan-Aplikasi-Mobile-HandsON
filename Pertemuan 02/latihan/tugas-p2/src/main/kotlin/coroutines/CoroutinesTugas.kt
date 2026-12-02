package coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

data class DetailLaporan(
    val profil: String,
    val riwayat: List<String>
)

suspend fun ambilProfil(userId: String): String {
    delay(1000)
    return "Profil($userId): Muhammad Fatahillah Farid"
}

// Delay diubah dari 800ms menjadi 1500ms sesuai tugas Bagian 2 No. 1
suspend fun ambilRiwayat(userId: String): List<String> {
    delay(1500)
    return listOf("Laporan #1", "Laporan #2", "Laporan #3")
}

suspend fun ukurBerurutan(userId: String): Long {
    val mulai = System.currentTimeMillis()
    val profil = ambilProfil(userId)
    val riwayat = ambilRiwayat(userId)
    val durasi = System.currentTimeMillis() - mulai
    println("[Berurutan] $profil | ${riwayat.size} item | ${durasi}ms")
    return durasi
}

suspend fun ukurBersamaan(userId: String): Long = coroutineScope {
    val mulai = System.currentTimeMillis()
    val dProfil = async { ambilProfil(userId) }
    val dRiwayat = async { ambilRiwayat(userId) }
    val profil = dProfil.await()
    val riwayat = dRiwayat.await()
    val durasi = System.currentTimeMillis() - mulai
    println("[Bersamaan] $profil | ${riwayat.size} item | ${durasi}ms")
    durasi
}

// Contoh async { }.await() satu baris: kembali lambat (~2500ms / 1000+1500ms)
// karena .await() langsung menunggu selesai sebelum async berikutnya dibuat.
suspend fun ukurAsyncSatuBaris(userId: String): Long = coroutineScope {
    val mulai = System.currentTimeMillis()
    val profil = async { ambilProfil(userId) }.await()
    val riwayat = async { ambilRiwayat(userId) }.await()
    val durasi = System.currentTimeMillis() - mulai
    println("[Async 1 Baris] $profil | ${riwayat.size} item | ${durasi}ms")
    durasi
}

suspend fun muatDetail(userId: String): DetailLaporan = withContext(Dispatchers.IO) {
    val dProfil = async { ambilProfil(userId) }
    val dRiwayat = async { ambilRiwayat(userId) }
    DetailLaporan(
        profil = dProfil.await(),
        riwayat = dRiwayat.await()
    )
}
