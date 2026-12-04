package com.itera.pam.p10

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p10.latihan.Handson1Screen
import com.itera.pam.p10.latihan.Handson2Screen
import com.itera.pam.p10.latihan.Handson3Screen
import com.itera.pam.p10.ui.AsistenScreen
import com.itera.pam.p10.ui.LaporKampusMenuList
import com.itera.pam.p10.ui.LaporKampusScreenShell
import com.itera.pam.p10.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P9", "Integrasi AI dengan Gemini"),
    Latihan1("Latihan 1 • Gemini API", "RealAiRepository POST Request"),
    Latihan2("Latihan 2 • Prompt Eng.", "System Instruction + User Prompt"),
    Latihan3("Latihan 3 • Chat AI UI", "Bubble chat & indikator loading"),
    LaporKampusAsisten("LaporKampus • Asisten AI", "Structured JSON, Kartu Saran & 4 State"),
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
                moduleTitle = "Pertemuan 9: Asisten AI",
                moduleSubtitle = "Integrasi Gemini API via Ktor, prompt engineering, dan antarmuka chat LaporKampus.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Panggil Gemini API Dasar", "POST JSON & parsing GeminiResponse", Icons.Default.Star) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Prompt Engineering", "Gabung systemInstruction & pertanyaan", Icons.Default.Build) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "AI-Powered Chat UI", "Bubble chat interaktif & loading state", Icons.AutoMirrored.Filled.Send) { screen = Screen.Latihan3 },
                    MenuItemData("MODUL 9", "Asisten AI LaporKampus", "Structured JSON Gemini, KartuSaran & 10 Kasus Uji", Icons.Default.Create) { screen = Screen.LaporKampusAsisten },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
            Screen.LaporKampusAsisten -> AsistenScreen()
        }
    }
}
