package com.itera.pam.p9

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p9.latihan.Handson1Screen
import com.itera.pam.p9.latihan.Handson2Screen
import com.itera.pam.p9.latihan.Handson3Screen
import com.itera.pam.p9.ui.LaporKampusMenuList
import com.itera.pam.p9.ui.LaporKampusP8Screen
import com.itera.pam.p9.ui.LaporKampusScreenShell
import com.itera.pam.p9.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P8", "Fitur Khusus Platform & DI"),
    LaporKampusPlatform("LaporKampus • Platform", "Kamera, Lokasi & Notifikasi"),
    Latihan1("Latihan 1 • Getar Perangkat", "expect/actual Vibrate"),
    Latihan2("Latihan 2 • Cek Izin Kamera", "Platform-Aware Permission"),
    Latihan3("Latihan 3 • Koin DI", "Inject GreetingRepository"),
}

@Composable
fun App() {
    var screen by remember { mutableStateOf(Screen.Menu) }

    LaporKampusScreenShell(
        title = screen.title,
        subtitle = screen.subtitle,
        canNavigateBack = screen != Screen.Menu,
        onBack = { screen = Screen.Menu }
    ) {
        when (screen) {
            Screen.Menu -> LaporKampusMenuList(
                moduleTitle = "Pertemuan 8: Fitur Platform",
                moduleSubtitle = "Kamera + izin + Buka Pengaturan, gedungTerdekat, Pemberitahu & PengingatAgenda (interface + palsu).",
                items = listOf(
                    MenuItemData("APLIKASI UTAMA", "LaporKampus — Fitur Platform", "Kamera (TombolFotoLapor), Lokasi & Notifikasi", Icons.Default.Star) { screen = Screen.LaporKampusPlatform },
                    MenuItemData("HANDS-ON 1", "Getar Perangkat (Vibrate)", "Memanggil expect/actual vibrate() per platform", Icons.Default.Notifications) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Permission Check Kamera", "Cek izin kamera asli di Android & stub di Desktop", Icons.Default.Lock) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Dependency Injection Koin", "Resolve GreetingRepository dengan koinInject", Icons.Default.Build) { screen = Screen.Latihan3 },
                )
            )
            Screen.LaporKampusPlatform -> LaporKampusP8Screen()
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
