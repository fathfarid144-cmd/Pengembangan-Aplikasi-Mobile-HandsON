package com.itera.pam.p9.domain

import kotlin.math.pow

data class Koordinat(val lat: Double, val lon: Double)

val daftarGedungKampus = mapOf(
    "GKU 1" to Koordinat(1.0, 1.0),
    "GKU 2" to Koordinat(1.0, 3.0),
    "Labtek 1" to Koordinat(4.0, 1.0),
    "Perpustakaan" to Koordinat(1.3, 2.3)
)

fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
