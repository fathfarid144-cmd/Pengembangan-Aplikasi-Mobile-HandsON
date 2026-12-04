package com.itera.pam.p11.laporan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(
    private val sumber: Sumber<Laporan>,
) : ViewModel() {

    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())
    val daftar = _daftar.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _daftar.value = sumber.semua()
        }
    }
}
