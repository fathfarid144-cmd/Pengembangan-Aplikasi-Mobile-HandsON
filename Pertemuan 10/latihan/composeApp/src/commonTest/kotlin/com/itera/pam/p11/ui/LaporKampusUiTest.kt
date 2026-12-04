package com.itera.pam.p11.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.itera.pam.p11.App
import com.itera.pam.p11.laporan.AsistenGagal
import com.itera.pam.p11.laporan.AsistenPalsu
import com.itera.pam.p11.laporan.AsistenViewModel
import com.itera.pam.p11.laporan.DaftarViewModel
import com.itera.pam.p11.laporan.FormLaporanViewModel
import com.itera.pam.p11.laporan.Laporan
import com.itera.pam.p11.laporan.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class, ExperimentalCoroutinesApi::class)
class LaporKampusUiTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(testDispatcher)

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(selesai = {}, vm = FormLaporanViewModel(SumberUji()))
        }
        onNodeWithTag("tombolKirim").assertIsNotEnabled()
        onNodeWithText("Judul").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1 R201")
        onNodeWithTag("tombolKirim").assertIsEnabled()
    }

    @Test
    fun daftarMenampilkanLaporanDariFake() = runComposeUiTest {
        val sumber = SumberUji().apply {
            terkirim += Laporan(1, "Proyektor Rusak", "GK1 R102")
            terkirim += Laporan(2, "Keran Bocor", "GKU Lt 1")
        }
        setContent {
            DaftarLaporanScreen(vm = DaftarViewModel(sumber))
        }
        onNodeWithText("Proyektor Rusak").assertIsDisplayed()
        onNodeWithText("Keran Bocor").assertIsDisplayed()
    }

    @Test
    fun asistenMenampilkanPesanSaatGagal() = runComposeUiTest {
        setContent {
            AsistenLaporanScreen(vm = AsistenViewModel(AsistenGagal()))
        }
        onNodeWithText("Deskripsi").performTextInput("AC mati di GK2")
        onNodeWithText("Minta saran").performClick()
        onNodeWithText("kuota habis").assertIsDisplayed()
    }

    @Test
    fun asistenMenampilkanKartuSaranLaluHilangSaatAbaikan() = runComposeUiTest {
        setContent {
            AsistenLaporanScreen(vm = AsistenViewModel(AsistenPalsu()))
        }
        onNodeWithText("Deskripsi").performTextInput("AC GKU netes")
        onNodeWithText("Minta saran").performClick()
        testDispatcher.scheduler.advanceUntilIdle()
        waitForIdle()
        onNodeWithTag("kartuSaran").assertIsDisplayed()
        onNodeWithText("Abaikan").performClick()
        waitForIdle()
        onNodeWithText("Belum ada saran AI.").assertIsDisplayed()
    }

    @Test
    fun menuAplikasiKoinMenampilkanDaftarModul() = runComposeUiTest {
        setContent { App() }
        onNodeWithText("Pertemuan 10: Testing & DI").assertIsDisplayed()
        onNodeWithText("Unit Test Counter").assertIsDisplayed()
    }
}
