package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.nav.RuteAsisten
import com.itera.pam.p5.nav.RuteBeranda
import com.itera.pam.p5.nav.RuteDetail
import com.itera.pam.p5.nav.RuteForm
import com.itera.pam.p5.nav.RuteProfil
import com.itera.pam.p5.nav.TAB
import com.itera.pam.p5.nav.pindahTab

@Composable
fun LaporKampusNavApp() {
    val nav = rememberNavController()
    val backStackEntry by nav.currentBackStackEntryAsState()

    val tampilkanBottomBar = TAB.any { tab ->
        backStackEntry?.destination?.hasRoute(tab.rute::class) == true
    }

    Scaffold(
        containerColor = LaporKampusColors.WarmBg,
        bottomBar = {
            if (tampilkanBottomBar) {
                NavigationBar(containerColor = LaporKampusColors.CardWhite) {
                    TAB.forEach { tab ->
                        NavigationBarItem(
                            selected = backStackEntry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = { pindahTab(nav, tab.rute) },
                            icon = { Icon(tab.ikon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val rute: RuteDetail = entry.toRoute()
                val vm = viewModel(key = "detail_${rute.id}") { DetailViewModel(rute.id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state = state,
                    onUbahStatus = vm::ubahStatus,
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { idBaru ->
                        nav.navigate(RuteDetail(idBaru)) {
                            popUpTo<RuteBeranda>()
                            launchSingleTop = true
                        }
                    },
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RuteAsisten> {
                var catatanAsisten by rememberSaveable { mutableStateOf("") }
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Text("Asisten AI LaporKampus", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Ketik pertanyaan untuk menguji saveState & restoreState antar tab.", color = LaporKampusColors.TextMuted)
                    OutlinedTextField(
                        value = catatanAsisten,
                        onValueChange = { catatanAsisten = it },
                        label = { Text("Tanya Asisten...") },
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                    )
                }
            }
            composable<RuteProfil> {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    Text("Profil Pelapor", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Nama: Muhammad Fatahillah Farid")
                    Text("NIM: 123140203")
                    Text("Prodi: Teknik Informatika ITERA")
                }
            }
        }
    }
}
