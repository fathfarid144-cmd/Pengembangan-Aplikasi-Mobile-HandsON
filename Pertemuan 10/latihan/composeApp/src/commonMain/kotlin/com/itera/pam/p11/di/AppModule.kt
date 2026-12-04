package com.itera.pam.p11.di

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.Counter
import com.itera.pam.p11.RealClockProvider
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.ai.AsistenAgendaUkm
import com.itera.pam.p11.ai.AsistenAgendaUkmPalsu
import com.itera.pam.p11.laporan.AsistenLaporan
import com.itera.pam.p11.laporan.AsistenPalsu
import com.itera.pam.p11.laporan.DaftarViewModel
import com.itera.pam.p11.laporan.DrafMemori
import com.itera.pam.p11.laporan.FormLaporanViewModel
import com.itera.pam.p11.laporan.Laporan
import com.itera.pam.p11.laporan.PenyimpanDraf
import com.itera.pam.p11.laporan.Sumber
import com.itera.pam.p11.laporan.SumberLaporanPalsu
import com.itera.pam.p11.laporan.AsistenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single<Sumber<Laporan>> { SumberLaporanPalsu() }
    single<PenyimpanDraf> { DrafMemori() }
    single<AsistenLaporan> { AsistenPalsu() }
    single<AsistenAgendaUkm> { AsistenAgendaUkmPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { DaftarViewModel(get()) }
}

val appModule = module {
    includes(dataModule, uiModule)
    single { Counter() }
    single<ClockProvider> { RealClockProvider() }
    single { SessionLogger(get()) }
}
