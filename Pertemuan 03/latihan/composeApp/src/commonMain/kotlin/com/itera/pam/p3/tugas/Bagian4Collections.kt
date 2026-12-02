package com.itera.pam.p3.tugas

data class ProdukKoleksi(val nama: String, val harga: Int)

fun namaProdukDiAtasHarga(daftar: List<ProdukKoleksi>, minHarga: Int): List<String> =
    daftar
        .filter { it.harga > minHarga }
        .sortedBy { it.harga }
        .map { it.nama }
