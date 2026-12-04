package com.itera.pam.p6.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itera.pam.p6.data.Laporan
import com.itera.pam.p6.data.LaporanApi
import com.itera.pam.p6.data.Sumber
import com.itera.pam.p6.data.SumberLaporanJaringan
import com.itera.pam.p6.data.buatClient

@Composable
fun LaporKampusP6Screen() {
    val sumber: Sumber<Laporan> = remember {
        SumberLaporanJaringan(LaporanApi(buatClient()))
    }
    val daftarVm = remember { DaftarViewModel(sumber) }
    val formVm = remember { FormLaporanViewModel(sumber) }
    var diForm by remember { mutableStateOf(false) }

    if (diForm) {
        FormLaporanP6Screen(
            vm = formVm,
            selesai = {
                diForm = false
                daftarVm.muat()
            },
            kembali = { diForm = false }
        )
    } else {
        DaftarScreen(
            vm = daftarVm,
            bukaForm = { diForm = true }
        )
    }
}
