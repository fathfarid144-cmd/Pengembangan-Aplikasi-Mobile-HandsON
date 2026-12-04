package com.itera.pam.p9.platform

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun TombolFotoLapor(onFoto: (ByteArray?) -> Unit) {
    Button(onClick = {
        val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD)
        dialog.isVisible = true
        val berkas = dialog.file?.let { File(dialog.directory, it) }
        onFoto(berkas?.readBytes())
    }) {
        Text("Pilih foto bukti (Desktop)")
    }
}
