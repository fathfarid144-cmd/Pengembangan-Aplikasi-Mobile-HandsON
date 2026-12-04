package com.itera.pam.p9.platform

import android.content.Context
import android.widget.Toast
import com.itera.pam.p9.AndroidAppContext

class PemberitahuAndroid(private val context: Context?) : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        println("[Notifikasi Android] $judul: $isi")
        context?.let {
            Toast.makeText(it, "$judul: $isi", Toast.LENGTH_SHORT).show()
        }
    }
}

actual fun buatPemberitahu(): Pemberitahu = PemberitahuAndroid(AndroidAppContext.context)
