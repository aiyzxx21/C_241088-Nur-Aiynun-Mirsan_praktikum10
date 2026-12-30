package com.veltix.praktikum10

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface FilmApi {

    // Memeriksa sesi member yang sedang login
    @GET("auth/member/me")
    suspend fun getCurrentMember(): ApiResponse<MemberData>

    // Mengambil daftar film
    @GET("films")
    suspend fun getFilms(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
        @Query("q") query: String? = null
    ): ApiResponse<FilmListData>

    // Mengambil detail film
    @GET("films/{id}")
    suspend fun getFilm(
        @Path("id") id: Int
    ): ApiResponse<Film>

    // Registrasi member
    @POST("auth/member/register")
    suspend fun register(
        @Body body: RegisterRequest
    ): ApiResponse<LoginData>

    // Login member
    @POST("auth/member/login")
    suspend fun login(
        @Body body: LoginRequest
    ): ApiResponse<LoginData>

    // Logout member
    @POST("auth/member/logout")
    suspend fun logout(): Response<Unit>


    // Mengambil riwayat aktivitas member
    @GET("member/activities")
    suspend fun getActivities(
        @Query("action") action: String? = null,
        @Query("film") film: String? = null,
        @Query("from") from: String? = null,
        @Query("to") to: String? = null,
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): ApiResponse<AktivitasListData>

}
