package com.itera.pam.p9.platform

class PemberitahuDesktop : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        println("[Notifikasi Desktop] $judul: $isi")
    }
}

actual fun buatPemberitahu(): Pemberitahu = PemberitahuDesktop()
