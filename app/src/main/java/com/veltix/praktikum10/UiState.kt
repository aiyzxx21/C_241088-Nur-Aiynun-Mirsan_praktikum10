package com.veltix.praktikum10

sealed interface FilmUiState {

    // Saat data sedang dimuat
    data object Loading : FilmUiState

    // Saat data berhasil diperoleh
    data class Success(
        val films: List<Film>,
        val total: Int
    ) : FilmUiState

    // Saat terjadi kesalahan API
    data class Error(
        val error: ApiError
    ) : FilmUiState
}
