package com.itera.pam.p9.platform

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTercatat = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesanTercatat.add("$judul: $isi")
    }
}

// Fitur platform proyek kelompok (Tema 9: Agenda Kegiatan UKM — Notifikasi)
interface PengingatAgenda {
    fun kirimPengingat(namaKegiatan: String, waktu: String)
}

class PengingatAgendaPalsu : PengingatAgenda {
    val riwayatPengingat = mutableListOf<String>()

    override fun kirimPengingat(namaKegiatan: String, waktu: String) {
        riwayatPengingat.add("Pengingat [$waktu]: $namaKegiatan")
    }
}

expect fun buatPemberitahu(): Pemberitahu
