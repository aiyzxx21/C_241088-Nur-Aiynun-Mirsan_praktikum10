package com.veltix.praktikum10

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.HttpException
import java.io.IOException

// Data kesalahan validasi
data class ValidationItem(
    val path: String,
    val message: String
)

// Jenis kesalahan API
sealed class ApiError(val message: String) {

    class Unauthorized :
        ApiError("Sesi berakhir. Silakan masuk kembali.")

    class NotFound :
        ApiError("Data tidak ditemukan.")

    class Conflict :
        ApiError("Data mengalami konflik.")

    class Validation(detail: String) :
        ApiError(detail)

    class Message(detail: String) :
        ApiError(detail)

    class TooManyRequests(seconds: Int?) :
        ApiError(
            if (seconds != null)
                "Terlalu banyak permintaan. Coba lagi dalam $seconds detik."
            else
                "Terlalu banyak permintaan. Coba lagi nanti."
        )

    class Server(code: Int) :
        ApiError("Terjadi kesalahan server ($code).")

    object Network :
        ApiError("Tidak dapat terhubung ke server.")

    class Unknown :
        ApiError("Terjadi kesalahan yang tidak diketahui.")
}

// Mengubah exception menjadi ApiError
fun Throwable.toApiError(): ApiError {
    return when (this) {
        is HttpException -> {
            when (code()) {
                401 -> ApiError.Unauthorized()
                404 -> ApiError.NotFound()
                409 -> ApiError.Conflict()
                422 -> ApiError.Validation(validationMessage())
                429 -> ApiError.TooManyRequests(retryAfterSeconds())
                else -> ApiError.Server(code())
            }
        }

        is IOException -> ApiError.Network

        else -> ApiError.Unknown()
    }
}

// Membaca header Retry-After
private fun HttpException.retryAfterSeconds(): Int? {
    return response()
        ?.headers()
        ?.get("Retry-After")
        ?.toIntOrNull()
}

// Membaca pesan validasi 422
private fun HttpException.validationMessage(): String {
    val body = response()?.errorBody()?.string()
        ?: return "Periksa kembali data yang dimasukkan."

    return try {
        val type = object :
            TypeToken<ApiResponse<List<ValidationItem>>>() {}.type

        val result: ApiResponse<List<ValidationItem>> =
            Gson().fromJson(body, type)

        result.data.firstOrNull()?.message
            ?: result.message

    } catch (_: Exception) {
        "Periksa kembali data yang dimasukkan."
    }
}
