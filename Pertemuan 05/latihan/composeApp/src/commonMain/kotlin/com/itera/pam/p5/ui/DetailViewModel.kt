package com.itera.pam.p5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.Laporan
import com.itera.pam.p5.data.PenyimpananLaporan
import com.itera.pam.p5.data.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = PenyimpananLaporan.daftar
        .map { semua ->
            val laporan = semua.find { it.id == id }
            if (laporan == null) DetailUiState.TidakDitemukan
            else DetailUiState.Ada(laporan)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat
        )

    fun ubahStatus(statusBaru: StatusLaporan) {
        PenyimpananLaporan.ubahStatus(id, statusBaru)
    }
}
