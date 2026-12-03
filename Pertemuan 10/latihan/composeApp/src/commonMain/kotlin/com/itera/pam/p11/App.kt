package com.itera.pam.p11

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p11.latihan.Handson1Screen
import com.itera.pam.p11.latihan.Handson2Screen
import com.itera.pam.p11.latihan.Handson3Screen
import com.itera.pam.p11.ui.LaporKampusMenuList
import com.itera.pam.p11.ui.LaporKampusScreenShell
import com.itera.pam.p11.ui.MenuItemData

private enum class Screen(val title: String, val subtitle: String) {
    Menu("LaporKampus • P10", "Testing, Dependency Injection & Debugging"),
    Latihan1("Latihan 1 • CounterTest", "Unit Test Arrange-Act-Assert"),
    Latihan2("Latihan 2 • FakeClock", "Test Double SessionLoggerTest"),
    Latihan3("Latihan 3 • KoinModuleTest", "Verifikasi resolusi Koin DI"),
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
                moduleTitle = "Pertemuan 10: Testing & DI",
                moduleSubtitle = "Unit test Counter, test double FakeClockProvider, dan verifikasi Koin module.",
                items = listOf(
                    MenuItemData("HANDS-ON 1", "Unit Test Counter", "CounterTest.kt di commonTest", Icons.Default.CheckCircle) { screen = Screen.Latihan1 },
                    MenuItemData("HANDS-ON 2", "Fake ClockProvider", "SessionLoggerTest.kt dengan TestTimeSource", Icons.Default.Info) { screen = Screen.Latihan2 },
                    MenuItemData("HANDS-ON 3", "Koin DI Module Test", "KoinModuleTest.kt cek dependensi appModule", Icons.Default.Build) { screen = Screen.Latihan3 },
                )
            )
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            Screen.Latihan3 -> Handson3Screen()
        }
    }
}
