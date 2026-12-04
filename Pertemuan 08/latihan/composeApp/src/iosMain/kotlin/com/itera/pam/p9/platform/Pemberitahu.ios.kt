package com.itera.pam.p9.platform

class PemberitahuIos : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        println("[Notifikasi iOS] $judul: $isi")
    }
}

actual fun buatPemberitahu(): Pemberitahu = PemberitahuIos()
