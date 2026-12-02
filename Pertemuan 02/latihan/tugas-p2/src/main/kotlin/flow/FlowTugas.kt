package flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import model.Laporan
import model.StatusLaporan

object SumberLaporanPalsu {
    fun pantau(laporanAwal: Laporan): Flow<Laporan> = flow {
        val daftarStatus = listOf(
            StatusLaporan.Menunggu,
            StatusLaporan.Diproses,
            StatusLaporan.Selesai
        )
        for (statusBaru in daftarStatus) {
            delay(300)
            emit(laporanAwal.copy(status = statusBaru))
        }
    }
}

suspend fun jalankanEksperimenFlow(laporanAwal: Laporan) {
    val aliran = SumberLaporanPalsu.pantau(laporanAwal)

    // Bagian 3 No. 1: panggil collect dua kali berturut-turut (Cold Flow)
    val mulai1 = System.currentTimeMillis()
    aliran.collect { item ->
        println("[Collect 1] ${item.id} -> ${item.status.label()}")
    }
    val durasi1 = System.currentTimeMillis() - mulai1
    println("Durasi Collect 1: ${durasi1}ms")

    val mulai2 = System.currentTimeMillis()
    aliran.collect { item ->
        println("[Collect 2] ${item.id} -> ${item.status.label()}")
    }
    val durasi2 = System.currentTimeMillis() - mulai2
    println("Durasi Collect 2: ${durasi2}ms (Total: ${durasi1 + durasi2}ms)")

    // Bagian 3 No. 2: jika map() dijalankan lebih dulu, nilainya berubah menjadi String.
    // Maka filter() setelah map() harus memfilter String (bukan StatusLaporan).
    println("--- Operator map lalu filter (sudah diperbaiki ke String) ---")
    aliran
        .map { it.status.label() }
        .filter { label -> label != "Menunggu" }
        .collect { label ->
            println("[Status Terfilter] $label")
        }
}
