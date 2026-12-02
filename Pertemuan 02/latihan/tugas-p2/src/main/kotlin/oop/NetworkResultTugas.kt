package oop

sealed class NetworkResult<out T> {
    data object Loading : NetworkResult<Nothing>()
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String) : NetworkResult<Nothing>()
}

fun <T> handleNetworkResult(result: NetworkResult<T>): String = when (result) {
    is NetworkResult.Loading -> "Sedang memuat data..."
    is NetworkResult.Success -> "Berhasil: ${result.data}"
    is NetworkResult.Error -> "Gagal: ${result.message}"
}
