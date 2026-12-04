package com.itera.pam.p10.ai

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Skema JSON terstruktur sesuai spesifikasi structured output Gemini (Bagian 2).
 */
@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val items: Skema? = null,
    val required: List<String>? = null,
    @SerialName("enum") val enumValues: List<String>? = null,
)

val SKEMA_SARAN = Skema(
    type = "object",
    properties = mapOf(
        "kategori" to Skema(type = "string", enumValues = KATEGORI),
        "lokasi" to Skema(type = "string", enumValues = GEDUNG),
        "urgensi" to Skema(type = "string", enumValues = URGENSI),
    ),
    required = listOf("kategori", "lokasi", "urgensi"),
)
