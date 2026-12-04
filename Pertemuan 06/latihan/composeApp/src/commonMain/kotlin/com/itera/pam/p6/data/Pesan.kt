package com.itera.pam.p6.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "2xx Berhasil ($kode)"
    in 300..399 -> "3xx Pengalihan / Redirect ($kode)"
    in 400..499 -> "4xx Kesalahan Klien ($kode)"
    in 500..599 -> "5xx Kesalahan Server ($kode)"
    else -> "Kode status tidak dikenal ($kode)"
}

fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException ->
        "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException ->
        if (e.response.status.value == 404) "Laporan tidak ditemukan."
        else "Permintaan ditolak server (${e.response.status.value})."
    is ServerResponseException ->
        "Server sedang bermasalah (${e.response.status.value}). Coba lagi nanti."
    else ->
        "Tidak bisa terhubung. Periksa internet."
}
