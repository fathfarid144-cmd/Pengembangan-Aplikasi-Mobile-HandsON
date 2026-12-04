package com.itera.pam.p10.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val lokasi: String,
    val urgensi: String,
)
