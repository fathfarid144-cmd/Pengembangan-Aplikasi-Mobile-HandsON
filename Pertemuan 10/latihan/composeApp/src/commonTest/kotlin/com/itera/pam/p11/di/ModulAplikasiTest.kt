package com.itera.pam.p11.di

import com.itera.pam.p11.laporan.AsistenGagal
import com.itera.pam.p11.laporan.AsistenLaporan
import com.itera.pam.p11.laporan.FormLaporanViewModel
import com.itera.pam.p11.laporan.Laporan
import com.itera.pam.p11.laporan.PenyimpanDraf
import com.itera.pam.p11.laporan.DrafUji
import com.itera.pam.p11.laporan.Sumber
import com.itera.pam.p11.laporan.SumberUji
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<PenyimpanDraf> { DrafUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }
}
