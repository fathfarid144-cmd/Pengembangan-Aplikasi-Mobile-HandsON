package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

// Hands-on 2 + Tantangan Modul 5: Passing Data dengan Rute Bertipe & toRoute()
@Serializable
private object HomeListRoute

@Serializable
private data class DetailItemRoute(val itemId: Int)

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HomeListRoute) {
        composable<HomeListRoute> {
            HomeListScreen(onPilihItem = { id ->
                navController.navigate(DetailItemRoute(id))
            })
        }
        composable<DetailItemRoute> { backStackEntry ->
            val rute = backStackEntry.toRoute<DetailItemRoute>()
            DetailItemScreen(
                itemId = rute.itemId,
                onKembali = { navController.popBackStack() }
            )
        }
    }
}

@Composable
private fun HomeListScreen(onPilihItem: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Daftar Item (Type-Safe Route)")
        daftarItem.forEach { item ->
            Button(onClick = { onPilihItem(item.id) }) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemScreen(itemId: Int, onKembali: () -> Unit) {
    val item = daftarItem.find { it.id == itemId }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")
        Button(onClick = onKembali) {
            Text("< Kembali")
        }
    }
}
