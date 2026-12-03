package com.itera.pam.p3

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.ui.LabEksperimenScreen
import com.itera.pam.p3.ui.LaporKampusMenuList
import com.itera.pam.p3.ui.LaporKampusScreenShell
import com.itera.pam.p3.ui.LayarUtamaScreen
import com.itera.pam.p3.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P3", "Dasar Compose Multiplatform"),
    LayarUtama("LaporKampus", "Daftar Laporan Kampus (Modul 3)"),
    LabEksperimen("Lab Eksperimen P3", "Arrangement, Weight, Box & Koleksi"),
    Latihan1("Latihan 1 • ProfileCard", "Avatar bulat, nama & bio"),
    Latihan2("Latihan 2 • Login Form", "Form autentikasi pelapor"),
    Latihan3("Latihan 3 • Product List", "Daftar item dengan LazyColumn"),
}

@Composable
fun App() {
    var screen by remember { mutableStateOf(Screen.Menu) }

    LaporKampusScreenShell(
        title = screen.title,
        subtitle = screen.subtitle,
        canNavigateBack = screen != Screen.Menu,
        onBack = {
            screen = if (screen == Screen.LabEksperimen) Screen.LayarUtama else Screen.Menu
        }
    ) {
        when (screen) {
            Screen.Menu -> LaporKampusMenuList(
                moduleTitle = "Pertemuan 3: LaporKampus UI",
                moduleSubtitle = "Susun layar daftar laporan dengan Composable, Column, Row, Box, Modifier, dan LazyColumn.",
                items = listOf(
                    MenuItemData(
                        badge = "APLIKASI UTAMA",
                        title = "LaporKampus — Layar Utama",
                        subtitle = "KartuLaporan, LabelStatus, Filter, LazyColumn & FAB",
                        icon = Icons.Default.Home,
                        onClick = { screen = Screen.LayarUtama }
                    ),
                    MenuItemData(
                        badge = "TUGAS MODUL 3",
                        title = "Lab Eksperimen Modul 3",
                        subtitle = "Demo Arrangement, Weight 2:1, Urutan Box & Padding",
                        icon = Icons.Default.Build,
                        onClick = { screen = Screen.LabEksperimen }
                    ),
                    MenuItemData(
                        badge = "HANDS-ON 1",
                        title = "ProfileCard Pelapor",
                        subtitle = "Card, Row, Avatar CircleShape & Column",
                        icon = Icons.Default.Person,
                        onClick = { screen = Screen.Latihan1 }
                    ),
                    MenuItemData(
                        badge = "HANDS-ON 2",
                        title = "Form Login Pelapor",
                        subtitle = "OutlinedTextField, PasswordTransformation & Button",
                        icon = Icons.Default.Lock,
                        onClick = { screen = Screen.Latihan2 }
                    ),
                    MenuItemData(
                        badge = "HANDS-ON 3",
                        title = "Daftar Produk / Katalog",
                        subtitle = "LazyColumn dengan Card, Row & Column",
                        icon = Icons.AutoMirrored.Filled.List,
                        onClick = { screen = Screen.Latihan3 }
                    ),
                )
            )

            Screen.LayarUtama -> LayarUtamaScreen(onBukaLab = { screen = Screen.LabEksperimen })
            Screen.LabEksperimen -> LabEksperimenScreen()
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
