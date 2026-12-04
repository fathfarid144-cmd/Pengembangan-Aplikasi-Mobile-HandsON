package com.itera.pam.p10.ai

/** Pilihan baku untuk LaporKampus (sesuai Modul 09). */
val KATEGORI = listOf("Listrik", "AC", "Air", "Jaringan", "Kebersihan", "Keamanan", "Lainnya")
val GEDUNG = listOf("GK1", "GK2", "GKU", "Labtek 1", "Labtek 2", "Labtek 3", "Perpustakaan", "Kantin", "Lapangan", "Lainnya")
val URGENSI = listOf("Rendah", "Sedang", "Tinggi")

/** Pilihan baku untuk entitas utama Tema 9 kelompok: Agenda Kegiatan UKM. */
val KATEGORI_AGENDA_UKM = listOf("Rapat", "Pelatihan", "Lomba", "Bakti Sosial", "Pentas Seni", "Lainnya")
val LOKASI_UKM = listOf("Aula GKU", "Student Center", "GSG", "Lapangan Utama", "Ruang Rapat", "Daring", "Lainnya")
val PRIORITAS_AGENDA = listOf("Rendah", "Sedang", "Tinggi")

/** Daftar data sensitif Tema 9 yang DILARANG dikirim ke AI (Bagian 3 no. 4). */
val DATA_TERLARANG_KE_AI = listOf(
    "NIM, nama lengkap, dan nomor HP/WhatsApp pengurus atau peserta UKM",
    "Email institusi dan kredensial akun (token/password/API key)",
    "Nomor rekening kas UKM dan detail transaksi keuangan internal",
    "Dokumen surat pribadi atau berkas pengesahan berstempel/bermaterai",
    "Lokasi spesifik real-time individu di luar lokasi kegiatan umum kampus",
)
