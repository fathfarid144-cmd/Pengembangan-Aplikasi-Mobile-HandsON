package com.itera.pam.p9.platform

import androidx.compose.runtime.Composable

@Composable
expect fun TombolFotoLapor(onFoto: (ByteArray?) -> Unit)
