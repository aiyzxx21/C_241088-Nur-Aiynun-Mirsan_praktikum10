
package com.veltix.praktikum10

import retrofit2.HttpException
import java.io.IOException

class FilmRepository(
    private val api: FilmApi = ApiClient.filmApi
) {

    // Mengambil daftar film sekaligus memeriksa sesi member
    suspend fun getFilms(
        query: String,
        limit: Int = 20,
        offset: Int = 0
    ): ApiResult<FilmListData> = call {
        // Memeriksa token member terlebih dahulu
        api.getCurrentMember()

        // Mengambil daftar film
        api.getFilms(
            limit = limit,
            offset = offset,
            query = query.takeIf { it.isNotBlank() }
        )
    }

    // Mengambil detail film
    suspend fun getFilm(id: Int): ApiResult<Film> = call {
        api.getFilm(id)
    }

    // Mengambil riwayat aktivitas member
    suspend fun getActivities(
        action: String? = null,
        film: String? = null,
        from: String? = null,
        to: String? = null,
        limit: Int = 20,
        offset: Int = 0
    ): ApiResult<AktivitasListData> = call {
        api.getActivities(
            action = action,
            film = film,
            from = from,
            to = to,
            limit = limit,
            offset = offset
        )
    }

    // Satu tempat untuk menangani seluruh hasil API
    private suspend fun <T> call(
        block: suspend () -> ApiResponse<T>
    ): ApiResult<T> {
        return try {
            val response = block()

            if (response.success) {
                ApiResult.Success(response.data)
            } else {
                ApiResult.Failure(
                    ApiError.Message(response.message)
                )
            }

        } catch (e: HttpException) {
            ApiResult.Failure(e.toApiError())

        } catch (e: IOException) {
            ApiResult.Failure(ApiError.Network)

        } catch (e: Exception) {
            ApiResult.Failure(ApiError.Unknown())
        }
    }
}
