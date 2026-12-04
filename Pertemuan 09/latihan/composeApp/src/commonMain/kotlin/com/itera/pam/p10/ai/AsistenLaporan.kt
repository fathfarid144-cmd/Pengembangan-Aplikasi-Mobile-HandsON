package com.itera.pam.p10.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

interface AsistenLaporan {
    suspend fun sarankan(deskripsi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> {
        val t = deskripsi.lowercase()
        val kategori = when {
            "ac" in t || "panas" in t -> "AC"
            "lampu" in t || "listrik" in t || "mati" in t -> "Listrik"
            "air" in t || "bocor" in t || "keran" in t -> "Air"
            "wifi" in t || "jaringan" in t || "internet" in t -> "Jaringan"
            "sampah" in t || "kotor" in t -> "Kebersihan"
            else -> "Lainnya"
        }
        val lokasi = GEDUNG.firstOrNull { it.lowercase() in t }
            ?: if ("kuliah" in t || "gk 2" in t) "GK2" else "Lainnya"
        val urgensi = when {
            "bahaya" in t || "konslet" in t || "gelap" in t || "banjir" in t || "tidak bisa kuliah" in t -> "Tinggi"
            "panas" in t || "mati" in t || "lambat" in t -> "Sedang"
            else -> "Rendah"
        }
        return Result.success(SaranLaporan(kategori = kategori, lokasi = lokasi, urgensi = urgensi))
    }
}

/**
 * Implementasi gagal terprediksi (Bagian 3 no. 3, juga dipakai pada unit test Pertemuan 10).
 */
class AsistenGagal(
    private val alasan: String = "Koneksi Gemini terputus atau API key belum diisi",
) : AsistenLaporan {
    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException(alasan))
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String,
) : AsistenLaporan {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> = try {
        if (kunci.isBlank() || kunci == "YOUR_API_KEY_HERE") {
            Result.failure(IllegalStateException("GEMINI_API_KEY belum dikonfigurasi di local.properties / env"))
        } else {
            val res = client.post(URL_GEMINI_SARAN) {
                parameter("key", kunci)
                contentType(ContentType.Application.Json)
                setBody(permintaan(susunPrompt(deskripsi)))
            }
            val teks = res.body<GeminiResponse>()
                .candidates.firstOrNull()
                ?.content?.parts?.firstOrNull()
                ?.text
                ?: return Result.failure(IllegalStateException("Respon Gemini kosong"))
            Result.success(json.decodeFromString<SaranLaporan>(teks))
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
