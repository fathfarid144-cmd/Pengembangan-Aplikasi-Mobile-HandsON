package com.itera.pam.p1

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p1.latihan.Handson1Screen
import com.itera.pam.p1.latihan.Handson2Screen
import com.itera.pam.p1.latihan.Handson3Screen
import com.itera.pam.p1.solusi.Handson1ScreenSolusi
import com.itera.pam.p1.solusi.Handson2ScreenSolusi
import com.itera.pam.p1.solusi.Handson3ScreenSolusi
import com.itera.pam.p1.ui.LaporKampusMenuList
import com.itera.pam.p1.ui.LaporKampusScreenShell
import com.itera.pam.p1.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P1", "Pengenalan KMP & Setup Environment"),
    Latihan1("Latihan 1 • Expect/Actual", "Info Platform"),
    Solusi1("Solusi 1 • Expect/Actual", "Referensi Solusi"),
    Latihan2("Latihan 2 • Counter", "State & Recomposition"),
    Solusi2("Solusi 2 • Counter", "Referensi Solusi"),
    Latihan3("Latihan 3 • Profile Card", "Kartu Profil Mahasiswa"),
    Solusi3("Solusi 3 • Profile Card", "Referensi Solusi"),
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
                moduleTitle = "Pertemuan 1: Pengenalan KMP",
                moduleSubtitle = "Expect/Actual platform, counter state dasar, dan kartu profil mahasiswa ITERA.",
                items = listOf(
                    MenuItemData("LATIHAN 1", "Expect/Actual — Info Platform", "Sapaan dinamis sesuai OS target", Icons.Default.Info) { screen = Screen.Latihan1 },
                    MenuItemData("SOLUSI 1", "Referensi Solusi 1", "Pembanding implementasi Expect/Actual", Icons.Default.CheckCircle) { screen = Screen.Solusi1 },
                    MenuItemData("LATIHAN 2", "State & Recomposition Counter", "Tombol tambah & kurang dengan remember", Icons.Default.Build) { screen = Screen.Latihan2 },
                    MenuItemData("SOLUSI 2", "Referensi Solusi 2", "Pembanding implementasi Counter", Icons.Default.CheckCircle) { screen = Screen.Solusi2 },
                    MenuItemData("LATIHAN 3", "Kartu Profil Mahasiswa", "Identitas pelapor & info platform", Icons.Default.Person) { screen = Screen.Latihan3 },
                    MenuItemData("SOLUSI 3", "Referensi Solusi 3", "Pembanding implementasi Profile Card", Icons.Default.CheckCircle) { screen = Screen.Solusi3 },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Solusi1 -> Handson1ScreenSolusi()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Solusi2 -> Handson2ScreenSolusi()
            Screen.Latihan3 -> Handson3Screen()
            Screen.Solusi3 -> Handson3ScreenSolusi()
        }
    }
}
