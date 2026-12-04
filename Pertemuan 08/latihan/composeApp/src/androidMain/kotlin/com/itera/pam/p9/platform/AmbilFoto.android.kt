package com.itera.pam.p9.platform

import android.Manifest
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.ByteArrayOutputStream

fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}

@Composable
actual fun TombolFotoLapor(onFoto: (ByteArray?) -> Unit) {
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        onFoto(
            bitmap?.let { b ->
                val keluar = ByteArrayOutputStream()
                b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
                keluar.toByteArray()
            }
        )
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        if (boleh) {
            kamera.launch(null)
        } else {
            onFoto(null)
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
            Text("Ambil foto bukti")
        }
        if (ditolak) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Izin kamera ditolak. Foto membantu petugas melihat kerusakan, tetapi laporan tetap dapat dikirim tanpa foto.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = { bukaPengaturan(context) }) {
                    Text("Buka Pengaturan")
                }
            }
        }
    }
}
